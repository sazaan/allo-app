package com.example.model

import androidx.annotation.Keep
import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.IgnoreExtraProperties

enum class SubscriptionTier(val displayName: String) {
    FREE("Allo Gratuit"),
    PRO("Allo Pro")
}

enum class PaymentProvider(val code: String, val displayName: String) {
    ESEWA("ESEWA", "eSewa"),
    KHALTI("KHALTI", "Khalti"),
    SANDBOX("SANDBOX", "Sandbox")
}

enum class EntitlementStatus(val code: String) {
    FREE("FREE"),
    ACTIVE("ACTIVE"),
    EXPIRED("EXPIRED")
}

enum class DailyAiQuotaFeature(
    val key: String,
    val label: String,
    val freeDailyLimit: Int
) {
    TRANSLATOR("translator", "Live Translations", 5),
    PIP_CHAT("pip_chat", "Pip Chat Turns", 5),
    AI_QUIZ("ai_quiz", "Fresh AI Quizzes", 1)
}

data class DailyAiQuotaStatus(
    val feature: DailyAiQuotaFeature,
    val usedToday: Int,
    val limit: Int,
    val isPro: Boolean
) {
    val remaining: Int get() = if (isPro) Int.MAX_VALUE else (limit - usedToday).coerceAtLeast(0)
    val isAllowed: Boolean get() = isPro || usedToday < limit
}

data class SubscriptionPlan(
    val id: String,
    val title: String,
    val durationLabel: String,
    val durationDays: Int,
    val amountNpr: Int,
    val badgeText: String? = null,
    val savingsText: String? = null,
    val isBestValue: Boolean = false
) {
    val amountPaisa: Long get() = amountNpr.toLong() * 100L
    val formattedPrice: String get() = "NPR %,d".format(amountNpr)
    val monthlyEquivalentNpr: Int get() = (amountNpr * 30) / durationDays.coerceAtLeast(1)
}

object SubscriptionCatalog {
    val MONTHLY = SubscriptionPlan(
        id = "pro_monthly",
        title = "Monthly Pass",
        durationLabel = "30 days",
        durationDays = 30,
        amountNpr = 499
    )

    val QUARTERLY = SubscriptionPlan(
        id = "pro_quarterly",
        title = "Quarterly Pass",
        durationLabel = "90 days",
        durationDays = 90,
        amountNpr = 1299,
        savingsText = "Save 13%"
    )

    val ANNUAL = SubscriptionPlan(
        id = "pro_annual",
        title = "Annual Pass",
        durationLabel = "365 days",
        durationDays = 365,
        amountNpr = 3999,
        badgeText = "Best Value",
        savingsText = "Save 33%",
        isBestValue = true
    )

    val allPlans: List<SubscriptionPlan> = listOf(MONTHLY, QUARTERLY, ANNUAL)

    fun planById(id: String): SubscriptionPlan = allPlans.find { it.id == id } ?: ANNUAL
}

@Keep
@IgnoreExtraProperties
data class UserEntitlement(
    val planId: String = "",
    val status: String = EntitlementStatus.FREE.code,
    val provider: String = PaymentProvider.SANDBOX.code,
    val expiresAt: Timestamp? = null,
    val lastTransactionId: String = "",
    val updatedAt: Timestamp? = null,
    val isSandbox: Boolean = false,
    val expiresAtEpochMsOverride: Long? = null
) {
    val effectiveExpiresAtMs: Long
        get() = expiresAtEpochMsOverride ?: expiresAt?.toDate()?.time ?: 0L

    fun isActive(nowMs: Long = System.currentTimeMillis()): Boolean {
        return status == EntitlementStatus.ACTIVE.code && effectiveExpiresAtMs > nowMs
    }

    fun isExpired(nowMs: Long = System.currentTimeMillis()): Boolean {
        return status == EntitlementStatus.EXPIRED.code ||
            (status == EntitlementStatus.ACTIVE.code && effectiveExpiresAtMs in 1..nowMs)
    }

    fun tier(nowMs: Long = System.currentTimeMillis()): SubscriptionTier {
        return if (isActive(nowMs)) SubscriptionTier.PRO else SubscriptionTier.FREE
    }

    fun daysRemaining(nowMs: Long = System.currentTimeMillis()): Int {
        if (!isActive(nowMs)) return 0
        val diffMs = (effectiveExpiresAtMs - nowMs).coerceAtLeast(0L)
        val dayMs = 24L * 60L * 60L * 1000L
        return ((diffMs + dayMs - 1L) / dayMs).toInt()
    }

    fun isExpiringSoon(nowMs: Long = System.currentTimeMillis()): Boolean {
        val days = daysRemaining(nowMs)
        return isActive(nowMs) && days in 1..7
    }
}

@Keep
@IgnoreExtraProperties
data class PaymentReceipt(
    @DocumentId val id: String = "",
    val planId: String = "",
    val provider: String = PaymentProvider.SANDBOX.code,
    val amountNpr: Long = 0L,
    val status: String = "VERIFIED",
    val externalRef: String = "",
    val durationDays: Long = 0L,
    val createdAt: Timestamp? = null,
    val createdAtEpochMsOverride: Long? = null,
    val isSandbox: Boolean = false
) {
    val effectiveCreatedAtMs: Long
        get() = createdAtEpochMsOverride ?: createdAt?.toDate()?.time ?: 0L
}

data class PaywallContext(
    val headline: String = "Unlock Allo Pro",
    val reasonSubtitle: String = "Master French from A1 to C2 with unlimited AI coaching, TEF/TCF exam studio, and all practice labs.",
    val highlightFeature: String? = null,
    val defaultPlanId: String = SubscriptionCatalog.ANNUAL.id
)

data class CheckoutSession(
    val plan: SubscriptionPlan,
    val provider: PaymentProvider,
    val transactionId: String,
    val gatewayUrl: String,
    val returnUrlPrefix: String,
    val failureUrlPrefix: String,
    val formFields: Map<String, String> = emptyMap(),
    val isSandbox: Boolean = true,
    val pidx: String? = null
)

enum class SandboxPaymentOutcome {
    COMPLETE,
    PENDING,
    FAILED
}

sealed interface CheckoutState {
    data object Idle : CheckoutState
    data class Initiating(val provider: PaymentProvider, val plan: SubscriptionPlan) : CheckoutState
    data class AwaitingGateway(val session: CheckoutSession) : CheckoutState
    data class Verifying(val provider: PaymentProvider, val message: String) : CheckoutState
    data class Success(
        val plan: SubscriptionPlan,
        val provider: PaymentProvider,
        val expiresAtMs: Long,
        val isSandbox: Boolean,
        val receiptRef: String
    ) : CheckoutState
    data class Pending(
        val provider: PaymentProvider,
        val message: String,
        val session: CheckoutSession
    ) : CheckoutState
    data class Failed(
        val provider: PaymentProvider,
        val message: String,
        val session: CheckoutSession? = null
    ) : CheckoutState
}

package com.example.data

import android.content.Context
import com.example.model.DailyAiQuotaFeature
import com.example.model.EntitlementStatus
import com.example.model.PaymentProvider
import com.example.model.PaymentReceipt
import com.example.model.SubscriptionPlan
import com.example.model.UserEntitlement
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.json.JSONArray
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class SubscriptionRepository(
    context: Context,
    private val db: FirebaseFirestore
) {
    private val prefs = context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun todayDateKey(): String = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())

    // --- Production Firestore (Read-Only for Clients) ---
    fun observeServerEntitlement(userId: String): Flow<UserEntitlement?> =
        db.collection("users").document(userId)
            .collection("entitlement").document("current")
            .snapshots()
            .map { snapshot ->
                if (!snapshot.exists()) null
                else snapshot.toObject(UserEntitlement::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
            }

    fun observeServerReceipts(userId: String): Flow<List<PaymentReceipt>> =
        db.collection("users").document(userId)
            .collection("paymentReceipts")
            .orderBy("createdAt", Query.Direction.DESCENDING)
            .limit(30)
            .snapshots()
            .map { snapshot ->
                snapshot.toObjects(PaymentReceipt::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
            }

    // --- Sandbox Local State (Only active when no live backend URL is configured) ---
    fun readSandboxEntitlement(userId: String): UserEntitlement {
        val status = prefs.getString(key(userId, "status"), EntitlementStatus.FREE.code) ?: EntitlementStatus.FREE.code
        val planId = prefs.getString(key(userId, "plan_id"), "") ?: ""
        val provider = prefs.getString(key(userId, "provider"), PaymentProvider.SANDBOX.code) ?: PaymentProvider.SANDBOX.code
        val expiresAtMs = prefs.getLong(key(userId, "expires_at"), 0L)
        val lastTx = prefs.getString(key(userId, "last_tx"), "") ?: ""
        val resolvedStatus = when {
            status == EntitlementStatus.ACTIVE.code && expiresAtMs <= System.currentTimeMillis() -> EntitlementStatus.EXPIRED.code
            else -> status
        }
        return UserEntitlement(
            planId = planId,
            status = resolvedStatus,
            provider = provider,
            lastTransactionId = lastTx,
            isSandbox = true,
            expiresAtEpochMsOverride = expiresAtMs.takeIf { it > 0L }
        )
    }

    fun recordSandboxPass(
        userId: String,
        plan: SubscriptionPlan,
        provider: PaymentProvider,
        externalRef: String,
        status: String = "VERIFIED"
    ): UserEntitlement {
        val now = System.currentTimeMillis()
        val current = readSandboxEntitlement(userId)
        val updatedEntitlement = if (status == "VERIFIED") {
            val nextExpiry = SubscriptionEngine.computeAdditiveExpiry(
                nowMs = now,
                currentExpiresAtMs = current.effectiveExpiresAtMs,
                durationDays = plan.durationDays
            )
            prefs.edit()
                .putString(key(userId, "status"), EntitlementStatus.ACTIVE.code)
                .putString(key(userId, "plan_id"), plan.id)
                .putString(key(userId, "provider"), provider.code)
                .putLong(key(userId, "expires_at"), nextExpiry)
                .putString(key(userId, "last_tx"), externalRef)
                .apply()
            UserEntitlement(
                planId = plan.id,
                status = EntitlementStatus.ACTIVE.code,
                provider = provider.code,
                lastTransactionId = externalRef,
                isSandbox = true,
                expiresAtEpochMsOverride = nextExpiry
            )
        } else {
            current
        }

        appendSandboxReceipt(
            userId = userId,
            receipt = PaymentReceipt(
                id = "sbx_${now}_${externalRef.takeLast(6)}",
                planId = plan.id,
                provider = provider.code,
                amountNpr = plan.amountNpr.toLong(),
                status = status,
                externalRef = externalRef,
                durationDays = plan.durationDays.toLong(),
                createdAtEpochMsOverride = now,
                isSandbox = true
            )
        )
        return updatedEntitlement
    }

    fun readSandboxReceipts(userId: String): List<PaymentReceipt> {
        val raw = prefs.getString(key(userId, "receipts"), null) ?: return emptyList()
        return try {
            val arr = JSONArray(raw)
            buildList {
                for (i in 0 until arr.length()) {
                    val obj = arr.getJSONObject(i)
                    add(
                        PaymentReceipt(
                            id = obj.optString("id"),
                            planId = obj.optString("planId"),
                            provider = obj.optString("provider"),
                            amountNpr = obj.optLong("amountNpr"),
                            status = obj.optString("status"),
                            externalRef = obj.optString("externalRef"),
                            durationDays = obj.optLong("durationDays"),
                            createdAtEpochMsOverride = obj.optLong("createdAt"),
                            isSandbox = true
                        )
                    )
                }
            }
        } catch (_: Exception) {
            emptyList()
        }
    }

    private fun appendSandboxReceipt(userId: String, receipt: PaymentReceipt) {
        val updated = (listOf(receipt) + readSandboxReceipts(userId)).take(20)
        val arr = JSONArray()
        updated.forEach { item ->
            arr.put(
                JSONObject()
                    .put("id", item.id)
                    .put("planId", item.planId)
                    .put("provider", item.provider)
                    .put("amountNpr", item.amountNpr)
                    .put("status", item.status)
                    .put("externalRef", item.externalRef)
                    .put("durationDays", item.durationDays)
                    .put("createdAt", item.effectiveCreatedAtMs)
            )
        }
        prefs.edit().putString(key(userId, "receipts"), arr.toString()).apply()
    }

    fun resetSandboxToFree(userId: String) {
        prefs.edit()
            .remove(key(userId, "status"))
            .remove(key(userId, "plan_id"))
            .remove(key(userId, "provider"))
            .remove(key(userId, "expires_at"))
            .remove(key(userId, "last_tx"))
            .apply()
    }

    // --- Responsive Per-Day Local AI Quota Guard (Pairs with DailyLog counters) ---
    fun readLocalQuotaCounts(userId: String, dateKey: String = todayDateKey()): Map<DailyAiQuotaFeature, Int> {
        return DailyAiQuotaFeature.entries.associateWith { feature ->
            prefs.getInt(quotaKey(userId, dateKey, feature), 0)
        }
    }

    fun incrementLocalQuota(userId: String, feature: DailyAiQuotaFeature, dateKey: String = todayDateKey()): Int {
        val k = quotaKey(userId, dateKey, feature)
        val next = prefs.getInt(k, 0) + 1
        prefs.edit().putInt(k, next).apply()
        return next
    }

    private fun key(userId: String, suffix: String) = "sbx_${userId}_$suffix"
    private fun quotaKey(userId: String, dateKey: String, feature: DailyAiQuotaFeature) =
        "quota_${userId}_${dateKey}_${feature.key}"

    companion object {
        private const val PREFS_NAME = "allo_subscription_prefs"
    }
}

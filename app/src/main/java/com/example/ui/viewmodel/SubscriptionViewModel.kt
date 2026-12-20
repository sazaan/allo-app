package com.example.ui.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.PaymentGatewayClient
import com.example.data.SubscriptionEngine
import com.example.data.SubscriptionRepository
import com.example.model.CefrLevel
import com.example.model.CheckoutSession
import com.example.model.CheckoutState
import com.example.model.DailyAiQuotaFeature
import com.example.model.DailyAiQuotaStatus
import com.example.model.DailyLog
import com.example.model.PaymentProvider
import com.example.model.PaymentReceipt
import com.example.model.PaywallContext
import com.example.model.SandboxPaymentOutcome
import com.example.model.SubscriptionCatalog
import com.example.model.SubscriptionPlan
import com.example.model.UserEntitlement
import com.example.data.FrenchTense
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch

private const val TAG = "SubscriptionVM"

class SubscriptionViewModel(
    private val repository: SubscriptionRepository,
    private val gatewayClient: PaymentGatewayClient,
    private val currentUserId: String
) : ViewModel() {

    val isSandboxMode: Boolean get() = gatewayClient.isSandboxMode

    private val _entitlement = MutableStateFlow(
        if (gatewayClient.isSandboxMode) repository.readSandboxEntitlement(currentUserId)
        else UserEntitlement(isSandbox = false)
    )
    val entitlement: StateFlow<UserEntitlement> = _entitlement.asStateFlow()

    private val _receipts = MutableStateFlow(
        if (gatewayClient.isSandboxMode) repository.readSandboxReceipts(currentUserId)
        else emptyList()
    )
    val receipts: StateFlow<List<PaymentReceipt>> = _receipts.asStateFlow()

    private val _paywallContext = MutableStateFlow<PaywallContext?>(null)
    val paywallContext: StateFlow<PaywallContext?> = _paywallContext.asStateFlow()

    private val _checkoutState = MutableStateFlow<CheckoutState>(CheckoutState.Idle)
    val checkoutState: StateFlow<CheckoutState> = _checkoutState.asStateFlow()

    private val _localQuotaCounts = MutableStateFlow(repository.readLocalQuotaCounts(currentUserId))
    val localQuotaCounts: StateFlow<Map<DailyAiQuotaFeature, Int>> = _localQuotaCounts.asStateFlow()

    init {
        if (!gatewayClient.isSandboxMode) {
            observeServerBillingState()
        }
    }

    private fun observeServerBillingState() {
        viewModelScope.launch {
            repository.observeServerEntitlement(currentUserId)
                .catch { e ->
                    if (e is CancellationException) throw e
                    Log.w(TAG, "Unable to observe server entitlement", e)
                }
                .collect { serverEntitlement ->
                    if (serverEntitlement != null) {
                        _entitlement.value = serverEntitlement.copy(isSandbox = false)
                    } else {
                        _entitlement.value = UserEntitlement(isSandbox = false)
                    }
                }
        }
        viewModelScope.launch {
            repository.observeServerReceipts(currentUserId)
                .catch { e ->
                    if (e is CancellationException) throw e
                    Log.w(TAG, "Unable to observe payment receipts", e)
                }
                .collect { list ->
                    _receipts.value = list
                }
        }
    }

    fun isProNow(): Boolean = _entitlement.value.isActive()

    fun canAccessCefr(level: CefrLevel): Boolean =
        SubscriptionEngine.isCefrLevelUnlockedForTier(level, isProNow())

    fun canAccessVerbTense(tense: FrenchTense): Boolean =
        SubscriptionEngine.isVerbTenseUnlockedForTier(tense, isProNow())

    fun canAccessDictation(level: CefrLevel?): Boolean =
        SubscriptionEngine.isDictationLevelAllowedForTier(level, isProNow())

    fun canAccessCulturalNote(level: CefrLevel): Boolean =
        SubscriptionEngine.isCulturalNoteAllowedForTier(level, isProNow())

    fun canAccessExamStudio(): Boolean = isProNow()

    fun quotaStatusFor(
        feature: DailyAiQuotaFeature,
        todayLog: DailyLog?
    ): DailyAiQuotaStatus {
        val logCount = when (feature) {
            DailyAiQuotaFeature.TRANSLATOR -> (todayLog?.translationsCount ?: 0L).toInt()
            DailyAiQuotaFeature.PIP_CHAT -> (todayLog?.pronunciationsCount ?: 0L).toInt()
            DailyAiQuotaFeature.AI_QUIZ -> (todayLog?.quizzesCompleted ?: 0L).toInt()
        }
        val localCount = _localQuotaCounts.value[feature] ?: 0
        val effectiveUsed = maxOf(logCount, localCount)
        return SubscriptionEngine.computeQuotaStatus(
            feature = feature,
            usedToday = effectiveUsed,
            isPro = isProNow()
        )
    }

    fun recordQuotaUse(feature: DailyAiQuotaFeature) {
        if (isProNow()) return
        val next = repository.incrementLocalQuota(currentUserId, feature)
        _localQuotaCounts.value = _localQuotaCounts.value + (feature to next)
    }

    fun openPaywall(
        headline: String = "Unlock Allo Pro",
        reasonSubtitle: String = "Get full A1–C2 French courses, unlimited AI coaching, TEF/TCF exams, and every practice lab.",
        highlightFeature: String? = null,
        defaultPlanId: String = SubscriptionCatalog.ANNUAL.id
    ) {
        _paywallContext.value = PaywallContext(
            headline = headline,
            reasonSubtitle = reasonSubtitle,
            highlightFeature = highlightFeature,
            defaultPlanId = defaultPlanId
        )
    }

    fun dismissPaywall() {
        _paywallContext.value = null
    }

    fun startCheckout(plan: SubscriptionPlan, provider: PaymentProvider) {
        if (_checkoutState.value is CheckoutState.Initiating ||
            _checkoutState.value is CheckoutState.Verifying
        ) return

        _paywallContext.value = null
        _checkoutState.value = CheckoutState.Initiating(provider, plan)

        viewModelScope.launch {
            val initResult = gatewayClient.initiateCheckout(plan, provider)
            initResult
                .onSuccess { session ->
                    _checkoutState.value = CheckoutState.AwaitingGateway(session)
                }
                .onFailure { err ->
                    _checkoutState.value = CheckoutState.Failed(
                        provider = provider,
                        message = err.localizedMessage ?: "Couldn't start ${provider.displayName} checkout."
                    )
                }
        }
    }

    fun handleGatewayRedirect(url: String) {
        val current = _checkoutState.value as? CheckoutState.AwaitingGateway ?: return
        val session = current.session
        if (session.isSandbox) return

        when {
            url.startsWith(session.failureUrlPrefix) -> {
                _checkoutState.value = CheckoutState.Failed(
                    provider = session.provider,
                    message = "${session.provider.displayName} payment was cancelled or could not be completed.",
                    session = session
                )
            }

            url.startsWith(session.returnUrlPrefix) -> {
                viewModelScope.launch {
                    _checkoutState.value = CheckoutState.Verifying(
                        provider = session.provider,
                        message = "Confirming with ${session.provider.displayName}…"
                    )
                    val verifyResult = if (session.provider == PaymentProvider.ESEWA) {
                        val encodedData = SubscriptionEngine.extractUrlQueryParam(url, "data")
                        if (encodedData.isNullOrBlank()) {
                            Result.failure(IllegalStateException("Missing eSewa verification payload."))
                        } else {
                            gatewayClient.verifyEsewaPayment(encodedData)
                        }
                    } else {
                        val pidx = SubscriptionEngine.extractUrlQueryParam(url, "pidx") ?: session.pidx
                        if (pidx.isNullOrBlank()) {
                            Result.failure(IllegalStateException("Missing Khalti payment reference (pidx)."))
                        } else {
                            gatewayClient.verifyKhaltiPayment(pidx)
                        }
                    }

                    verifyResult
                        .onSuccess { res ->
                            when {
                                res.verified -> {
                                    _checkoutState.value = CheckoutState.Success(
                                        plan = session.plan,
                                        provider = session.provider,
                                        expiresAtMs = res.expiresAtMs,
                                        isSandbox = false,
                                        receiptRef = res.externalRef.ifBlank { session.transactionId }
                                    )
                                }
                                res.pending -> {
                                    _checkoutState.value = CheckoutState.Pending(
                                        provider = session.provider,
                                        message = res.message.ifBlank {
                                            "Payment is still pending confirmation with ${session.provider.displayName}."
                                        },
                                        session = session
                                    )
                                }
                                else -> {
                                    _checkoutState.value = CheckoutState.Failed(
                                        provider = session.provider,
                                        message = res.message.ifBlank { "Payment could not be verified." },
                                        session = session
                                    )
                                }
                            }
                        }
                        .onFailure { err ->
                            _checkoutState.value = CheckoutState.Failed(
                                provider = session.provider,
                                message = err.localizedMessage ?: "Verification failed. Please retry.",
                                session = session
                            )
                        }
                }
            }
        }
    }

    fun simulateSandboxOutcome(outcome: SandboxPaymentOutcome) {
        val session = when (val state = _checkoutState.value) {
            is CheckoutState.AwaitingGateway -> state.session
            is CheckoutState.Pending -> state.session
            is CheckoutState.Failed -> state.session
            else -> null
        } ?: return

        viewModelScope.launch {
            _checkoutState.value = CheckoutState.Verifying(
                provider = session.provider,
                message = "Confirming sandbox payment with ${session.provider.displayName}…"
            )
            delay(700L)
            when (outcome) {
                SandboxPaymentOutcome.COMPLETE -> {
                    val updated = repository.recordSandboxPass(
                        userId = currentUserId,
                        plan = session.plan,
                        provider = session.provider,
                        externalRef = session.transactionId,
                        status = "VERIFIED"
                    )
                    _entitlement.value = updated
                    _receipts.value = repository.readSandboxReceipts(currentUserId)
                    _checkoutState.value = CheckoutState.Success(
                        plan = session.plan,
                        provider = session.provider,
                        expiresAtMs = updated.effectiveExpiresAtMs,
                        isSandbox = true,
                        receiptRef = session.transactionId
                    )
                }

                SandboxPaymentOutcome.PENDING -> {
                    repository.recordSandboxPass(
                        userId = currentUserId,
                        plan = session.plan,
                        provider = session.provider,
                        externalRef = session.transactionId,
                        status = "PENDING"
                    )
                    _receipts.value = repository.readSandboxReceipts(currentUserId)
                    _checkoutState.value = CheckoutState.Pending(
                        provider = session.provider,
                        message = "Sandbox gateway reported PENDING. Tap Confirm Complete once your test wallet approves, or retry.",
                        session = session
                    )
                }

                SandboxPaymentOutcome.FAILED -> {
                    repository.recordSandboxPass(
                        userId = currentUserId,
                        plan = session.plan,
                        provider = session.provider,
                        externalRef = session.transactionId,
                        status = "FAILED"
                    )
                    _receipts.value = repository.readSandboxReceipts(currentUserId)
                    _checkoutState.value = CheckoutState.Failed(
                        provider = session.provider,
                        message = "Sandbox payment cancelled or declined. No pass was activated.",
                        session = session
                    )
                }
            }
        }
    }

    fun retryCheckoutSession(session: CheckoutSession) {
        _checkoutState.value = CheckoutState.AwaitingGateway(session)
    }

    fun cancelCheckout() {
        _checkoutState.value = CheckoutState.Idle
    }

    fun dismissCheckoutState() {
        _checkoutState.value = CheckoutState.Idle
    }

    fun resetSandboxToFree() {
        if (!gatewayClient.isSandboxMode) return
        repository.resetSandboxToFree(currentUserId)
        _entitlement.value = repository.readSandboxEntitlement(currentUserId)
    }
}

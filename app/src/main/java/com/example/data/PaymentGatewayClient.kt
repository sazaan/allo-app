package com.example.data

import com.example.BuildConfig
import com.example.model.CheckoutSession
import com.example.model.PaymentProvider
import com.example.model.SubscriptionPlan
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONObject
import java.util.UUID
import java.util.concurrent.TimeUnit

data class VerificationResult(
    val verified: Boolean,
    val pending: Boolean = false,
    val externalRef: String = "",
    val expiresAtMs: Long = 0L,
    val message: String = ""
)

/**
 * Payment client supporting:
 * 1. Live Server Verification API (when PAYMENT_BACKEND_BASE_URL is configured via BuildConfig)
 * 2. Local Sandbox Test Mode (when no live backend URL is configured)
 *
 * Security rule: Live eSewa and Khalti secret keys MUST NEVER be bundled inside the Android APK.
 */
class PaymentGatewayClient(
    private val backendBaseUrl: String = BuildConfig.PAYMENT_BACKEND_BASE_URL.trim().trim('"').trimEnd('/'),
    private val httpClient: OkHttpClient = OkHttpClient.Builder()
        .connectTimeout(15, TimeUnit.SECONDS)
        .readTimeout(25, TimeUnit.SECONDS)
        .build()
) {
    val isSandboxMode: Boolean
        get() = backendBaseUrl.isBlank() || !backendBaseUrl.startsWith("https://", ignoreCase = true)

    suspend fun initiateCheckout(
        plan: SubscriptionPlan,
        provider: PaymentProvider
    ): Result<CheckoutSession> = withContext(Dispatchers.IO) {
        if (isSandboxMode) {
            return@withContext Result.success(buildSandboxSession(plan, provider))
        }
        try {
            val token = fetchFirebaseIdToken()
            val endpoint = when (provider) {
                PaymentProvider.ESEWA -> "$backendBaseUrl/api/payments/esewa/initiate"
                PaymentProvider.KHALTI -> "$backendBaseUrl/api/payments/khalti/initiate"
                PaymentProvider.SANDBOX -> return@withContext Result.success(buildSandboxSession(plan, provider))
            }
            val bodyJson = JSONObject().put("planId", plan.id)
            val request = Request.Builder()
                .url(endpoint)
                .header("Authorization", "Bearer $token")
                .header("Content-Type", "application/json")
                .post(bodyJson.toString().toRequestBody(JSON_MEDIA_TYPE))
                .build()

            httpClient.newCall(request).execute().use { response ->
                val raw = response.body?.string().orEmpty()
                if (!response.isSuccessful) {
                    return@withContext Result.failure(IllegalStateException("Could not start ${provider.displayName} checkout (${response.code})."))
                }
                val json = JSONObject(raw)
                val returnUrl = json.optString("returnUrl", "$backendBaseUrl/payments/callback")
                val failureUrl = json.optString("failureUrl", "$backendBaseUrl/payments/failure")

                val session = if (provider == PaymentProvider.ESEWA) {
                    val fieldsObj = json.optJSONObject("formFields") ?: JSONObject()
                    val fieldsMap = mutableMapOf<String, String>()
                    fieldsObj.keys().forEach { key ->
                        fieldsMap[key] = fieldsObj.optString(key, "")
                    }
                    val gwUrl = json.optString("gatewayUrl", ESEWA_SANDBOX_URL)
                    require(SubscriptionEngine.isTrustedGatewayUrl(gwUrl)) {
                        "Untrusted eSewa gateway URL."
                    }
                    CheckoutSession(
                        plan = plan,
                        provider = provider,
                        transactionId = json.optString("transactionUuid", fieldsMap["transaction_uuid"].orEmpty()),
                        gatewayUrl = gwUrl,
                        returnUrlPrefix = returnUrl,
                        failureUrlPrefix = failureUrl,
                        formFields = fieldsMap,
                        isSandbox = gwUrl.contains("rc-epay", ignoreCase = true)
                    )
                } else {
                    val paymentUrl = json.optString("paymentUrl", "")
                    require(SubscriptionEngine.isTrustedGatewayUrl(paymentUrl)) {
                        "Untrusted Khalti payment URL."
                    }
                    val pidx = json.optString("pidx", "")
                    CheckoutSession(
                        plan = plan,
                        provider = provider,
                        transactionId = pidx,
                        gatewayUrl = paymentUrl,
                        returnUrlPrefix = returnUrl,
                        failureUrlPrefix = failureUrl,
                        isSandbox = paymentUrl.contains("dev.khalti", ignoreCase = true) ||
                            paymentUrl.contains("test-pay.khalti", ignoreCase = true),
                        pidx = pidx
                    )
                }
                Result.success(session)
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun verifyEsewaPayment(encodedData: String): Result<VerificationResult> = withContext(Dispatchers.IO) {
        if (isSandboxMode) {
            return@withContext Result.failure(IllegalStateException("Live verification requires PAYMENT_BACKEND_BASE_URL."))
        }
        try {
            val token = fetchFirebaseIdToken()
            val body = JSONObject().put("encodedData", encodedData)
            postVerify("$backendBaseUrl/api/payments/esewa/verify", token, body)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun verifyKhaltiPayment(pidx: String): Result<VerificationResult> = withContext(Dispatchers.IO) {
        if (isSandboxMode) {
            return@withContext Result.failure(IllegalStateException("Live verification requires PAYMENT_BACKEND_BASE_URL."))
        }
        try {
            val token = fetchFirebaseIdToken()
            val body = JSONObject().put("pidx", pidx)
            postVerify("$backendBaseUrl/api/payments/khalti/verify", token, body)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    private fun postVerify(url: String, idToken: String, body: JSONObject): Result<VerificationResult> {
        val request = Request.Builder()
            .url(url)
            .header("Authorization", "Bearer $idToken")
            .header("Content-Type", "application/json")
            .post(body.toString().toRequestBody(JSON_MEDIA_TYPE))
            .build()

        httpClient.newCall(request).execute().use { response ->
            val raw = response.body?.string().orEmpty()
            if (!response.isSuccessful) {
                return Result.failure(IllegalStateException("Payment verification failed (${response.code})."))
            }
            val json = JSONObject(raw)
            val status = json.optString("status", "FAILED")
            return Result.success(
                VerificationResult(
                    verified = status.equals("VERIFIED", ignoreCase = true) ||
                        status.equals("COMPLETE", ignoreCase = true) ||
                        status.equals("Completed", ignoreCase = true),
                    pending = status.equals("PENDING", ignoreCase = true),
                    externalRef = json.optString("externalRef", ""),
                    expiresAtMs = json.optLong("expiresAtEpochMs", 0L),
                    message = json.optString("message", "")
                )
            )
        }
    }

    private suspend fun fetchFirebaseIdToken(): String {
        val user = Firebase.auth.currentUser
            ?: throw IllegalStateException("Please sign in before making a payment.")
        val result = user.getIdToken(false).await()
        return result.token ?: throw IllegalStateException("Unable to fetch authentication token.")
    }

    private fun buildSandboxSession(plan: SubscriptionPlan, provider: PaymentProvider): CheckoutSession {
        val shortId = UUID.randomUUID().toString().replace("-", "").take(10).uppercase()
        val txId = when (provider) {
            PaymentProvider.ESEWA -> "ALLO-ESW-$shortId"
            PaymentProvider.KHALTI -> "ALLO-KHL-$shortId"
            PaymentProvider.SANDBOX -> "ALLO-SBX-$shortId"
        }
        val returnUrl = "https://allo.app/payments/sandbox/success"
        val failUrl = "https://allo.app/payments/sandbox/failure"

        return if (provider == PaymentProvider.ESEWA) {
            CheckoutSession(
                plan = plan,
                provider = provider,
                transactionId = txId,
                gatewayUrl = ESEWA_SANDBOX_URL,
                returnUrlPrefix = returnUrl,
                failureUrlPrefix = failUrl,
                formFields = mapOf(
                    "amount" to plan.amountNpr.toString(),
                    "tax_amount" to "0",
                    "total_amount" to plan.amountNpr.toString(),
                    "transaction_uuid" to txId,
                    "product_code" to "EPAYTEST",
                    "product_service_charge" to "0",
                    "product_delivery_charge" to "0",
                    "success_url" to returnUrl,
                    "failure_url" to failUrl,
                    "signed_field_names" to "total_amount,transaction_uuid,product_code"
                ),
                isSandbox = true
            )
        } else {
            CheckoutSession(
                plan = plan,
                provider = provider,
                transactionId = txId,
                gatewayUrl = KHALTI_SANDBOX_URL,
                returnUrlPrefix = returnUrl,
                failureUrlPrefix = failUrl,
                isSandbox = true,
                pidx = "pidx_sbx_$shortId"
            )
        }
    }

    companion object {
        const val ESEWA_SANDBOX_URL = "https://rc-epay.esewa.com.np/api/epay/main/v2/form"
        const val KHALTI_SANDBOX_URL = "https://dev.khalti.com/api/v2/epayment/initiate/"
        private val JSON_MEDIA_TYPE = "application/json; charset=utf-8".toMediaType()
    }
}

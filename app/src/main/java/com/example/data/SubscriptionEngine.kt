package com.example.data

import com.example.model.CefrLevel
import com.example.model.DailyAiQuotaFeature
import com.example.model.DailyAiQuotaStatus
import org.json.JSONObject
import java.net.URI
import java.net.URLDecoder
import java.nio.charset.StandardCharsets

data class EsewaCallbackPayload(
    val transactionCode: String,
    val status: String,
    val totalAmount: String,
    val transactionUuid: String,
    val productCode: String,
    val signature: String
) {
    val isComplete: Boolean get() = status.equals("COMPLETE", ignoreCase = true)
}

object SubscriptionEngine {
    const val DAY_MS = 24L * 60L * 60L * 1000L

    private val TRUSTED_GATEWAY_HOSTS = setOf(
        "rc-epay.esewa.com.np",
        "epay.esewa.com.np",
        "esewa.com.np",
        "dev.khalti.com",
        "test-pay.khalti.com",
        "pay.khalti.com",
        "khalti.com"
    )

    fun isCefrLevelUnlockedForTier(level: CefrLevel, isPro: Boolean): Boolean {
        return isPro || level == CefrLevel.A1
    }

    fun isVerbTenseUnlockedForTier(tense: FrenchTense, isPro: Boolean): Boolean {
        return isPro || tense == FrenchTense.PRESENT
    }

    fun isDictationLevelAllowedForTier(level: CefrLevel?, isPro: Boolean): Boolean {
        return isPro || level == CefrLevel.A1
    }

    fun isCulturalNoteAllowedForTier(level: CefrLevel, isPro: Boolean): Boolean {
        return isPro || level == CefrLevel.A1
    }

    /**
     * Additive pass renewal: extends remaining time if pass is still active,
     * otherwise starts fresh from now.
     */
    fun computeAdditiveExpiry(
        nowMs: Long,
        currentExpiresAtMs: Long,
        durationDays: Int
    ): Long {
        val base = maxOf(nowMs, currentExpiresAtMs)
        return base + (durationDays.coerceAtLeast(1).toLong() * DAY_MS)
    }

    fun computeDaysRemaining(nowMs: Long, expiresAtMs: Long): Int {
        if (expiresAtMs <= nowMs) return 0
        val diff = expiresAtMs - nowMs
        return ((diff + DAY_MS - 1L) / DAY_MS).toInt()
    }

    fun computeQuotaStatus(
        feature: DailyAiQuotaFeature,
        usedToday: Int,
        isPro: Boolean
    ): DailyAiQuotaStatus {
        return DailyAiQuotaStatus(
            feature = feature,
            usedToday = usedToday.coerceAtLeast(0),
            limit = feature.freeDailyLimit,
            isPro = isPro
        )
    }

    /**
     * Strict HTTPS hostname allowlist check for payment checkout WebView navigation.
     * Prevents unsafe redirects, cleartext HTTP, javascript:/file: schemes, or phishing hosts.
     */
    fun isTrustedGatewayUrl(url: String, callbackPrefix: String? = null): Boolean {
        val trimmed = url.trim()
        if (trimmed.isEmpty()) return false
        if (!callbackPrefix.isNullOrBlank() && trimmed.startsWith(callbackPrefix)) {
            return trimmed.startsWith("https://", ignoreCase = true)
        }
        return try {
            val uri = URI(trimmed)
            val scheme = uri.scheme?.lowercase() ?: return false
            if (scheme != "https") return false
            val host = uri.host?.lowercase() ?: return false
            host in TRUSTED_GATEWAY_HOSTS || TRUSTED_GATEWAY_HOSTS.any { host.endsWith(".$it") }
        } catch (_: Exception) {
            false
        }
    }

    fun extractUrlQueryParam(url: String, key: String): String? {
        return try {
            val query = URI(url).rawQuery ?: return null
            query.split("&").forEach { pair ->
                val idx = pair.indexOf('=')
                if (idx > 0) {
                    val paramKey = URLDecoder.decode(pair.substring(0, idx), "UTF-8")
                    if (paramKey == key) {
                        return URLDecoder.decode(pair.substring(idx + 1), "UTF-8")
                    }
                }
            }
            null
        } catch (_: Exception) {
            null
        }
    }

    /**
     * Decodes eSewa ePay v2 Base64 `data` callback payload into a typed model.
     * Uses a pure Kotlin RFC 4648 decoder so it works on all Android API levels (24+) and JVM unit tests.
     */
    fun parseEsewaCallbackPayload(base64Data: String): EsewaCallbackPayload? {
        return try {
            val decodedBytes = decodeBase64Strict(base64Data.trim())
            val json = JSONObject(String(decodedBytes, StandardCharsets.UTF_8))
            val status = json.optString("status", "")
            val txUuid = json.optString("transaction_uuid", "")
            if (status.isBlank() || txUuid.isBlank()) return null
            EsewaCallbackPayload(
                transactionCode = json.optString("transaction_code", ""),
                status = status,
                totalAmount = json.optString("total_amount", ""),
                transactionUuid = txUuid,
                productCode = json.optString("product_code", ""),
                signature = json.optString("signature", "")
            )
        } catch (_: Exception) {
            null
        }
    }

    /**
     * Escapes hidden fields and constructs an auto-submitting HTML POST form for eSewa ePay v2.
     */
    fun buildEsewaPostHtml(gatewayUrl: String, formFields: Map<String, String>): String {
        val safeAction = escapeHtml(gatewayUrl)
        val inputs = formFields.entries.joinToString("\n") { (k, v) ->
            """<input type="hidden" name="${escapeHtml(k)}" value="${escapeHtml(v)}" />"""
        }
        return """
            <!DOCTYPE html>
            <html>
            <head>
              <meta name="viewport" content="width=device-width, initial-scale=1.0" />
              <style>
                body { font-family: sans-serif; background: #FAF8F6; color: #1E1918; display:flex; align-items:center; justify-content:center; min-height:90vh; margin:0; text-align:center; padding:24px; }
                .card { background:#FFFFFF; border:1px solid #EBE4DF; border-radius:20px; padding:24px; max-width:340px; }
                h3 { color:#742638; margin:0 0 8px 0; }
                p { color:#6B615E; font-size:14px; margin:0; }
              </style>
            </head>
            <body onload="document.forms[0].submit();">
              <div class="card">
                <h3>Redirecting to eSewa…</h3>
                <p>Connecting securely to eSewa ePay v2 checkout.</p>
                <form action="$safeAction" method="POST">
                  $inputs
                </form>
              </div>
            </body>
            </html>
        """.trimIndent()
    }

    private fun escapeHtml(raw: String): String = buildString(raw.length) {
        raw.forEach { ch ->
            when (ch) {
                '&' -> append("&amp;")
                '<' -> append("&lt;")
                '>' -> append("&gt;")
                '"' -> append("&quot;")
                '\'' -> append("&#39;")
                else -> append(ch)
            }
        }
    }

    private fun decodeBase64Strict(input: String): ByteArray {
        val alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/"
        val clean = input.replace("\n", "").replace("\r", "").replace(" ", "")
        require(clean.isNotEmpty() && clean.length % 4 == 0) { "Invalid Base64 length" }
        val out = ByteArray((clean.length / 4) * 3)
        var outIdx = 0
        var i = 0
        while (i < clean.length) {
            val c0 = alphabet.indexOf(clean[i])
            val c1 = alphabet.indexOf(clean[i + 1])
            val ch2 = clean[i + 2]
            val ch3 = clean[i + 3]
            require(c0 >= 0 && c1 >= 0) { "Invalid Base64 character" }
            val c2 = if (ch2 == '=') 0 else alphabet.indexOf(ch2).also { require(it >= 0) }
            val c3 = if (ch3 == '=') 0 else alphabet.indexOf(ch3).also { require(it >= 0) }
            val block = (c0 shl 18) or (c1 shl 12) or (c2 shl 6) or c3
            out[outIdx++] = ((block shr 16) and 0xFF).toByte()
            if (ch2 != '=') out[outIdx++] = ((block shr 8) and 0xFF).toByte()
            if (ch3 != '=') out[outIdx++] = (block and 0xFF).toByte()
            i += 4
        }
        return out.copyOf(outIdx)
    }
}

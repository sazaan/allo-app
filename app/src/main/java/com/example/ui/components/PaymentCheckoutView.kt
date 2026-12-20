package com.example.ui.components

import android.annotation.SuppressLint
import android.webkit.WebResourceRequest
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.ErrorOutline
import androidx.compose.material.icons.rounded.HourglassTop
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Science
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.example.data.SubscriptionEngine
import com.example.model.CheckoutSession
import com.example.model.CheckoutState
import com.example.model.PaymentProvider
import com.example.model.SandboxPaymentOutcome
import com.example.ui.theme.BordeauxPrimary
import com.example.ui.theme.BordeauxSoftTint
import com.example.ui.theme.CreamBackground
import com.example.ui.theme.CreamCard
import com.example.ui.theme.ErrorCrimson
import com.example.ui.theme.GoldSoftTint
import com.example.ui.theme.GoldTertiary
import com.example.ui.theme.SageDeep
import com.example.ui.theme.SageSoftTint
import com.example.ui.theme.SuccessSage
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun PaymentCheckoutOverlay(
    state: CheckoutState,
    onGatewayRedirect: (String) -> Unit,
    onSimulateSandbox: (SandboxPaymentOutcome) -> Unit,
    onRetrySession: (CheckoutSession) -> Unit,
    onCancelOrDismiss: () -> Unit
) {
    BackHandler(onBack = onCancelOrDismiss)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(CreamBackground)
            .windowInsetsPadding(WindowInsets.safeDrawing),
        contentAlignment = Alignment.TopCenter
    ) {
        when (state) {
            CheckoutState.Idle -> Unit

            is CheckoutState.Initiating -> {
                CenteredStatusCard(
                    title = "Connecting to ${state.provider.displayName}…",
                    message = "Preparing ${state.plan.title} (${state.plan.formattedPrice}).",
                    showSpinner = true,
                    onCancel = onCancelOrDismiss
                )
            }

            is CheckoutState.Verifying -> {
                CenteredStatusCard(
                    title = "Verifying Payment",
                    message = state.message,
                    showSpinner = true,
                    onCancel = null
                )
            }

            is CheckoutState.AwaitingGateway -> {
                if (state.session.isSandbox) {
                    SandboxCheckoutSheet(
                        session = state.session,
                        onOutcome = onSimulateSandbox,
                        onCancel = onCancelOrDismiss
                    )
                } else {
                    LiveGatewayWebViewScreen(
                        session = state.session,
                        onRedirect = onGatewayRedirect,
                        onCancel = onCancelOrDismiss
                    )
                }
            }

            is CheckoutState.Success -> {
                val formattedDate = if (state.expiresAtMs > 0L) {
                    SimpleDateFormat("dd MMM yyyy", Locale.US).format(Date(state.expiresAtMs))
                } else "Active"

                Column(
                    modifier = Modifier
                        .widthIn(max = 480.dp)
                        .fillMaxSize()
                        .padding(24.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Card(
                        shape = RoundedCornerShape(26.dp),
                        colors = CardDefaults.cardColors(containerColor = CreamCard),
                        border = BorderStroke(1.5.dp, SuccessSage),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            PipMascot(
                                size = 96.dp,
                                mood = PipMood.CELEBRATING,
                                equippedHatId = "hat_crown",
                                equippedScarfStyle = "scarf_bordeaux"
                            )
                            if (state.isSandbox) {
                                Surface(
                                    color = GoldSoftTint,
                                    shape = RoundedCornerShape(50),
                                    border = BorderStroke(1.dp, GoldTertiary)
                                ) {
                                    Text(
                                        text = "SANDBOX RECEIPT",
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFF634817),
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                    )
                                }
                            }
                            Text(
                                text = "Bienvenue in Allo Pro!",
                                style = MaterialTheme.typography.headlineMedium,
                                color = BordeauxPrimary,
                                textAlign = TextAlign.Center
                            )
                            Text(
                                text = "${state.plan.title} via ${state.provider.displayName} is now active through $formattedDate.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                textAlign = TextAlign.Center
                            )
                            Surface(
                                color = SageSoftTint,
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(
                                    modifier = Modifier.padding(12.dp),
                                    verticalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Text(
                                        text = "Reference: ${state.receiptRef}",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = SageDeep
                                    )
                                    Text(
                                        text = "Amount: ${state.plan.formattedPrice} • ${state.plan.durationLabel}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                            Button(
                                onClick = onCancelOrDismiss,
                                colors = ButtonDefaults.buttonColors(containerColor = SuccessSage),
                                shape = RoundedCornerShape(16.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(52.dp)
                                    .testTag("checkout_success_done_button")
                            ) {
                                Icon(Icons.Rounded.CheckCircle, contentDescription = null)
                                Spacer(Modifier.width(8.dp))
                                Text("Start Learning A1–C2", fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }

            is CheckoutState.Pending -> {
                Column(
                    modifier = Modifier
                        .widthIn(max = 480.dp)
                        .fillMaxSize()
                        .padding(24.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Card(
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(containerColor = CreamCard),
                        border = BorderStroke(1.5.dp, GoldTertiary),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(22.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.HourglassTop,
                                contentDescription = null,
                                tint = GoldTertiary,
                                modifier = Modifier.size(44.dp)
                            )
                            Text(
                                text = "Payment Pending",
                                style = MaterialTheme.typography.headlineSmall,
                                color = BordeauxPrimary
                            )
                            Text(
                                text = state.message,
                                style = MaterialTheme.typography.bodyMedium,
                                textAlign = TextAlign.Center,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            if (state.session.isSandbox) {
                                Button(
                                    onClick = { onSimulateSandbox(SandboxPaymentOutcome.COMPLETE) },
                                    colors = ButtonDefaults.buttonColors(containerColor = SuccessSage),
                                    shape = RoundedCornerShape(14.dp),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(50.dp)
                                ) {
                                    Text("Confirm Sandbox Complete")
                                }
                            } else {
                                Button(
                                    onClick = { onRetrySession(state.session) },
                                    colors = ButtonDefaults.buttonColors(containerColor = BordeauxPrimary),
                                    shape = RoundedCornerShape(14.dp),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(50.dp)
                                ) {
                                    Text("Check Again")
                                }
                            }
                            OutlinedButton(
                                onClick = onCancelOrDismiss,
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(48.dp)
                            ) {
                                Text("Close")
                            }
                        }
                    }
                }
            }

            is CheckoutState.Failed -> {
                Column(
                    modifier = Modifier
                        .widthIn(max = 480.dp)
                        .fillMaxSize()
                        .padding(24.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Card(
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(containerColor = CreamCard),
                        border = BorderStroke(1.5.dp, ErrorCrimson.copy(alpha = 0.7f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(22.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.ErrorOutline,
                                contentDescription = null,
                                tint = ErrorCrimson,
                                modifier = Modifier.size(44.dp)
                            )
                            Text(
                                text = "Payment Not Completed",
                                style = MaterialTheme.typography.headlineSmall,
                                color = ErrorCrimson
                            )
                            Text(
                                text = state.message,
                                style = MaterialTheme.typography.bodyMedium,
                                textAlign = TextAlign.Center,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            state.session?.let { retrySession ->
                                Button(
                                    onClick = { onRetrySession(retrySession) },
                                    colors = ButtonDefaults.buttonColors(containerColor = BordeauxPrimary),
                                    shape = RoundedCornerShape(14.dp),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(50.dp)
                                ) {
                                    Text("Try Again")
                                }
                            }
                            OutlinedButton(
                                onClick = onCancelOrDismiss,
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(48.dp)
                            ) {
                                Text("Close")
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun CenteredStatusCard(
    title: String,
    message: String,
    showSpinner: Boolean,
    onCancel: (() -> Unit)?
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Card(
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = CreamCard),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
            modifier = Modifier.widthIn(max = 420.dp).fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                if (showSpinner) {
                    CircularProgressIndicator(color = BordeauxPrimary)
                }
                Text(title, style = MaterialTheme.typography.titleLarge, color = BordeauxPrimary, textAlign = TextAlign.Center)
                Text(message, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant, textAlign = TextAlign.Center)
                if (onCancel != null) {
                    OutlinedButton(onClick = onCancel, modifier = Modifier.height(48.dp)) {
                        Text("Cancel")
                    }
                }
            }
        }
    }
}

@Composable
private fun SandboxCheckoutSheet(
    session: CheckoutSession,
    onOutcome: (SandboxPaymentOutcome) -> Unit,
    onCancel: () -> Unit
) {
    val isEsewa = session.provider == PaymentProvider.ESEWA
    Column(
        modifier = Modifier
            .widthIn(max = 520.dp)
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "${session.provider.displayName} Checkout",
                style = MaterialTheme.typography.headlineSmall,
                color = BordeauxPrimary
            )
            IconButton(onClick = onCancel) {
                Icon(Icons.Rounded.Close, contentDescription = "Cancel checkout")
            }
        }

        // Amber Sandbox Notice Banner
        Surface(
            shape = RoundedCornerShape(16.dp),
            color = GoldSoftTint,
            border = BorderStroke(1.2.dp, GoldTertiary),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.padding(14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Icon(Icons.Rounded.Science, contentDescription = null, tint = Color(0xFF634817))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "SANDBOX MODE — Test Checkout",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF634817)
                    )
                    Text(
                        text = "No live backend URL is set yet. Test completing, pending, or cancelling this ${session.provider.displayName} pass below.",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFF634817)
                    )
                }
            }
        }

        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = CreamCard),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                DetailRow("Pass", "${session.plan.title} (${session.plan.durationLabel})")
                DetailRow("Amount", if (isEsewa) session.plan.formattedPrice else "${session.plan.formattedPrice} (${session.plan.amountPaisa} paisa)")
                DetailRow("Gateway", if (isEsewa) "eSewa ePay v2 (EPAYTEST)" else "Khalti ePayment v2 (KPG-2)")
                DetailRow("Reference", session.transactionId)
                if (!session.pidx.isNullOrBlank()) {
                    DetailRow("Test pidx", session.pidx)
                }
                HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.6f))
                Text(
                    text = if (isEsewa) {
                        "Sandbox endpoint: rc-epay.esewa.com.np • Live merchant signing runs on your verification backend."
                    } else {
                        "Sandbox endpoint: dev.khalti.com • Live secret-key lookup runs on your verification backend."
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        Button(
            onClick = { onOutcome(SandboxPaymentOutcome.COMPLETE) },
            colors = ButtonDefaults.buttonColors(containerColor = SuccessSage),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
                .testTag("sandbox_complete_payment_button")
        ) {
            Icon(Icons.Rounded.CheckCircle, contentDescription = null)
            Spacer(Modifier.width(8.dp))
            Text("Complete Payment (Sandbox)", fontWeight = FontWeight.Bold)
        }

        OutlinedButton(
            onClick = { onOutcome(SandboxPaymentOutcome.PENDING) },
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
                .testTag("sandbox_pending_payment_button")
        ) {
            Icon(Icons.Rounded.HourglassTop, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(Modifier.width(8.dp))
            Text("Simulate Pending Verification")
        }

        OutlinedButton(
            onClick = { onOutcome(SandboxPaymentOutcome.FAILED) },
            colors = ButtonDefaults.outlinedButtonColors(contentColor = ErrorCrimson),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
                .testTag("sandbox_fail_payment_button")
        ) {
            Icon(Icons.Rounded.ErrorOutline, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(Modifier.width(8.dp))
            Text("Simulate Cancel / Fail")
        }
    }
}

@Composable
private fun DetailRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Spacer(Modifier.width(12.dp))
        Text(value, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onSurface, textAlign = TextAlign.End)
    }
}

@SuppressLint("SetJavaScriptEnabled")
@Composable
private fun LiveGatewayWebViewScreen(
    session: CheckoutSession,
    onRedirect: (String) -> Unit,
    onCancel: () -> Unit
) {
    Column(modifier = Modifier.fillMaxSize()) {
        Surface(
            color = CreamCard,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Rounded.Lock, contentDescription = null, tint = SageDeep, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(8.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "${session.provider.displayName} Secure Checkout",
                        style = MaterialTheme.typography.titleSmall,
                        color = BordeauxPrimary
                    )
                    Text(
                        text = "${session.plan.title} • ${session.plan.formattedPrice}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                IconButton(onClick = onCancel) {
                    Icon(Icons.Rounded.Close, contentDescription = "Close checkout")
                }
            }
        }

        AndroidView(
            modifier = Modifier.weight(1f).fillMaxWidth(),
            factory = { ctx ->
                WebView(ctx).apply {
                    settings.javaScriptEnabled = true
                    settings.domStorageEnabled = true
                    settings.allowFileAccess = false
                    settings.allowContentAccess = false
                    settings.mixedContentMode = WebSettings.MIXED_CONTENT_NEVER_ALLOW
                    webViewClient = object : WebViewClient() {
                        override fun shouldOverrideUrlLoading(
                            view: WebView?,
                            request: WebResourceRequest?
                        ): Boolean {
                            val targetUrl = request?.url?.toString().orEmpty()
                            if (targetUrl.startsWith(session.returnUrlPrefix) ||
                                targetUrl.startsWith(session.failureUrlPrefix)
                            ) {
                                onRedirect(targetUrl)
                                return true
                            }
                            return !SubscriptionEngine.isTrustedGatewayUrl(targetUrl, session.returnUrlPrefix)
                        }
                    }

                    if (session.provider == PaymentProvider.ESEWA && session.formFields.isNotEmpty()) {
                        val html = SubscriptionEngine.buildEsewaPostHtml(session.gatewayUrl, session.formFields)
                        loadDataWithBaseURL(session.gatewayUrl, html, "text/html", "UTF-8", null)
                    } else if (SubscriptionEngine.isTrustedGatewayUrl(session.gatewayUrl, session.returnUrlPrefix)) {
                        loadUrl(session.gatewayUrl)
                    }
                }
            }
        )
    }
}

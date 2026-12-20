package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ReceiptLong
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.RestartAlt
import androidx.compose.material.icons.rounded.WorkspacePremium
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.model.PaymentReceipt
import com.example.model.SubscriptionCatalog
import com.example.model.UserEntitlement
import com.example.ui.theme.BordeauxDeep
import com.example.ui.theme.BordeauxPrimary
import com.example.ui.theme.BordeauxSoftTint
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
fun PlanAndBillingCard(
    entitlement: UserEntitlement,
    receipts: List<PaymentReceipt>,
    isSandboxMode: Boolean,
    onOpenPaywall: () -> Unit,
    onResetSandboxToFree: () -> Unit
) {
    val isPro = entitlement.isActive()
    val daysLeft = entitlement.daysRemaining()
    val expiringSoon = entitlement.isExpiringSoon()
    val expiryFormatted = remember(entitlement.effectiveExpiresAtMs) {
        if (entitlement.effectiveExpiresAtMs > 0L) {
            SimpleDateFormat("dd MMM yyyy", Locale.US).format(Date(entitlement.effectiveExpiresAtMs))
        } else ""
    }
    var showReceipts by remember { mutableStateOf(false) }

    Card(
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = if (isPro) GoldSoftTint.copy(alpha = 0.55f) else CreamCard),
        border = BorderStroke(if (isPro) 1.4.dp else 1.dp, if (isPro) GoldTertiary else MaterialTheme.colorScheme.outline),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("plan_and_billing_card")
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                    Icon(
                        imageVector = Icons.Rounded.WorkspacePremium,
                        contentDescription = null,
                        tint = if (isPro) Color(0xFF634817) else BordeauxPrimary,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(Modifier.width(8.dp))
                    Column {
                        Text(
                            text = if (isPro) "Allo Pro" else "Allo Gratuit",
                            style = MaterialTheme.typography.titleLarge,
                            color = if (isPro) Color(0xFF634817) else BordeauxPrimary
                        )
                        Text(
                            text = if (isPro) {
                                "${SubscriptionCatalog.planById(entitlement.planId).title} • $daysLeft day(s) left"
                            } else {
                                "A1 core + daily AI limits (5/5/1)"
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                if (isSandboxMode) {
                    Surface(
                        color = CreamCard,
                        shape = RoundedCornerShape(50),
                        border = BorderStroke(1.dp, GoldTertiary)
                    ) {
                        Text(
                            text = "SANDBOX",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF634817),
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }
            }

            if (isPro) {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = if (expiringSoon) BordeauxSoftTint else SageSoftTint,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = if (expiringSoon) {
                            "Expiring soon on $expiryFormatted. Renew early — remaining days are kept!"
                        } else {
                            "Active via ${entitlement.provider} • Valid through $expiryFormatted"
                        },
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.Medium,
                        color = if (expiringSoon) BordeauxDeep else SageDeep,
                        modifier = Modifier.padding(12.dp)
                    )
                }
            }

            Button(
                onClick = onOpenPaywall,
                colors = ButtonDefaults.buttonColors(containerColor = BordeauxPrimary),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .testTag("plan_upgrade_or_renew_button")
            ) {
                Icon(Icons.Rounded.WorkspacePremium, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(8.dp))
                Text(
                    text = if (isPro) "Renew / Extend Pass" else "Upgrade to Allo Pro",
                    fontWeight = FontWeight.Bold
                )
            }

            if (receipts.isNotEmpty()) {
                OutlinedButton(
                    onClick = { showReceipts = !showReceipts },
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("toggle_receipts_button")
                ) {
                    Icon(Icons.AutoMirrored.Rounded.ReceiptLong, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("Receipt History (${receipts.size})")
                    Spacer(Modifier.width(4.dp))
                    Icon(
                        imageVector = if (showReceipts) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                        contentDescription = null
                    )
                }

                AnimatedVisibility(visible = showReceipts) {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        receipts.forEachIndexed { idx, rcpt ->
                            val dateStr = if (rcpt.effectiveCreatedAtMs > 0L) {
                                SimpleDateFormat("dd MMM yyyy", Locale.US).format(Date(rcpt.effectiveCreatedAtMs))
                            } else "Recent"
                            val statusColor = when (rcpt.status) {
                                "VERIFIED" -> SuccessSage
                                "PENDING" -> GoldTertiary
                                else -> ErrorCrimson
                            }
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = CreamCard,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = "${SubscriptionCatalog.planById(rcpt.planId).title} • ${rcpt.provider}${if (rcpt.isSandbox) " (Sandbox)" else ""}",
                                            style = MaterialTheme.typography.labelLarge
                                        )
                                        Text(
                                            text = "$dateStr • Ref ${rcpt.externalRef}",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                    Column(horizontalAlignment = Alignment.End) {
                                        Text(
                                            text = "NPR ${rcpt.amountNpr}",
                                            style = MaterialTheme.typography.labelLarge,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Text(
                                            text = rcpt.status,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = statusColor,
                                            fontWeight = FontWeight.SemiBold
                                        )
                                    }
                                }
                            }
                            if (idx < receipts.lastIndex) {
                                HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.4f))
                            }
                        }
                    }
                }
            }

            if (isSandboxMode && isPro) {
                OutlinedButton(
                    onClick = onResetSandboxToFree,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("reset_sandbox_free_button")
                ) {
                    Icon(Icons.Rounded.RestartAlt, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("Reset to Free (Sandbox Test)")
                }
            }
        }
    }
}

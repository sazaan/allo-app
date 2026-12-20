package com.example.ui.components

import androidx.activity.compose.BackHandler
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.spring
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AccountBalanceWallet
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.RadioButtonUnchecked
import androidx.compose.material.icons.rounded.WorkspacePremium
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.model.PaymentProvider
import com.example.model.PaywallContext
import com.example.model.SubscriptionCatalog
import com.example.model.SubscriptionPlan
import com.example.ui.theme.BordeauxDeep
import com.example.ui.theme.BordeauxPrimary
import com.example.ui.theme.BordeauxSoftTint
import com.example.ui.theme.CreamBackground
import com.example.ui.theme.CreamCard
import com.example.ui.theme.GoldCrest
import com.example.ui.theme.GoldSoftTint
import com.example.ui.theme.GoldTertiary
import com.example.ui.theme.SageDeep
import com.example.ui.theme.SageSoftTint
import com.example.ui.theme.SuccessSage

private val EsewaBrandGreen = Color(0xFF41A124)
private val KhaltiBrandPurple = Color(0xFF5C2D91)

@Composable
fun AlloProPaywallOverlay(
    context: PaywallContext,
    isSandboxMode: Boolean,
    isAlreadyPro: Boolean,
    onSelectPayment: (SubscriptionPlan, PaymentProvider) -> Unit,
    onDismiss: () -> Unit
) {
    BackHandler(onBack = onDismiss)

    var selectedPlanId by remember(context.defaultPlanId) {
        mutableStateOf(context.defaultPlanId)
    }
    val selectedPlan = remember(selectedPlanId) { SubscriptionCatalog.planById(selectedPlanId) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(CreamBackground)
            .windowInsetsPadding(WindowInsets.safeDrawing),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 560.dp)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 14.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Top bar with Sandbox indicator and accessible Close button
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (isSandboxMode) {
                    Surface(
                        color = GoldSoftTint,
                        shape = RoundedCornerShape(50),
                        border = BorderStroke(1.dp, GoldTertiary)
                    ) {
                        Text(
                            text = "SANDBOX TEST MODE",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF634817),
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                        )
                    }
                } else {
                    Spacer(Modifier.width(12.dp))
                }
                IconButton(
                    onClick = onDismiss,
                    modifier = Modifier.testTag("paywall_close_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Close,
                        contentDescription = "Close upgrade screen",
                        tint = MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            // Crowned Pip Hero Card
            Card(
                shape = RoundedCornerShape(26.dp),
                colors = CardDefaults.cardColors(containerColor = CreamCard),
                border = BorderStroke(1.dp, GoldCrest),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.verticalGradient(
                                listOf(GoldSoftTint.copy(alpha = 0.72f), CreamCard)
                            )
                        )
                        .padding(horizontal = 18.dp, vertical = 18.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    PipMascot(
                        size = 86.dp,
                        mood = PipMood.CELEBRATING,
                        equippedHatId = "hat_crown",
                        equippedScarfStyle = "scarf_bordeaux"
                    )
                    if (!context.highlightFeature.isNullOrBlank()) {
                        Surface(color = BordeauxSoftTint, shape = RoundedCornerShape(50)) {
                            Text(
                                text = context.highlightFeature,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = BordeauxDeep,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                    }
                    Text(
                        text = if (isAlreadyPro) "Extend Your Allo Pro Pass" else context.headline,
                        style = MaterialTheme.typography.headlineMedium,
                        color = BordeauxPrimary,
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = context.reasonSubtitle,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                }
            }

            // Compact Free vs Pro Matrix Card
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = CreamCard),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "Included Features",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.weight(1.35f)
                        )
                        Text(
                            text = "Free",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.weight(0.75f)
                        )
                        Text(
                            text = "Pro",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = BordeauxPrimary,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.weight(0.75f)
                        )
                    }
                    HorizontalDivider(color = MaterialTheme.colorScheme.outline)

                    val rows = listOf(
                        Triple("CEFR Path", "A1", "A1–C2"),
                        Triple("Live Translator", "5 / day", "Unlimited"),
                        Triple("Pip Chat Turns", "5 / day", "Unlimited"),
                        Triple("Fresh AI Quizzes", "1 / day", "Unlimited"),
                        Triple("TEF / TCF Studio", "Preview", "Full Mocks"),
                        Triple("Verb Lab Tenses", "Présent", "All 6"),
                        Triple("La Dictée", "A1 (4)", "All 24"),
                        Triple("Cultural Notes", "A1", "All 26")
                    )
                    rows.forEachIndexed { idx, (label, freeText, proText) ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = label,
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.Medium,
                                modifier = Modifier.weight(1.35f)
                            )
                            Text(
                                text = freeText,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.weight(0.75f)
                            )
                            Text(
                                text = proText,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = SageDeep,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.weight(0.75f)
                            )
                        }
                        if (idx < rows.lastIndex) {
                            HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.45f))
                        }
                    }
                }
            }

            // Selectable NPR Pass Cards
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = "Choose Your NPR Pass",
                    style = MaterialTheme.typography.titleMedium,
                    color = BordeauxPrimary
                )
                SubscriptionCatalog.allPlans.forEach { plan ->
                    PlanOptionCard(
                        plan = plan,
                        selected = plan.id == selectedPlan.id,
                        onClick = { selectedPlanId = plan.id }
                    )
                }
            }

            // Local Wallet Buttons
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Button(
                    onClick = { onSelectPayment(selectedPlan, PaymentProvider.ESEWA) },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = EsewaBrandGreen,
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp)
                        .testTag("pay_with_esewa_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.AccountBalanceWallet,
                        contentDescription = null,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = "Pay ${selectedPlan.formattedPrice} with eSewa",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold
                    )
                }

                Button(
                    onClick = { onSelectPayment(selectedPlan, PaymentProvider.KHALTI) },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = KhaltiBrandPurple,
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp)
                        .testTag("pay_with_khalti_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.WorkspacePremium,
                        contentDescription = null,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = "Pay ${selectedPlan.formattedPrice} with Khalti",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            // Plain-language manual renewal & sandbox notice
            Text(
                text = buildString {
                    append("One-time fixed-term pass (${selectedPlan.durationLabel}) • No automatic recurring charges. ")
                    if (isAlreadyPro) {
                        append("Renewing adds ${selectedPlan.durationDays} days onto your remaining balance. ")
                    }
                    if (isSandboxMode) {
                        append("Running in Sandbox Test Mode — no real money will be charged.")
                    }
                },
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 8.dp)
            )
            Spacer(Modifier.height(12.dp))
        }
    }
}

@Composable
private fun PlanOptionCard(
    plan: SubscriptionPlan,
    selected: Boolean,
    onClick: () -> Unit
) {
    val borderColor by animateColorAsState(
        targetValue = when {
            selected -> BordeauxPrimary
            plan.isBestValue -> GoldTertiary.copy(alpha = 0.7f)
            else -> MaterialTheme.colorScheme.outline
        },
        label = "plan_border_color"
    )
    val bgColor by animateColorAsState(
        targetValue = when {
            selected -> BordeauxSoftTint.copy(alpha = 0.65f)
            plan.isBestValue -> GoldSoftTint.copy(alpha = 0.45f)
            else -> CreamCard
        },
        label = "plan_bg_color"
    )
    val elevation by animateDpAsState(
        targetValue = if (selected) 3.dp else 0.dp,
        animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
        label = "plan_elevation"
    )

    Card(
        onClick = onClick,
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = bgColor),
        border = BorderStroke(if (selected) 2.dp else 1.dp, borderColor),
        elevation = CardDefaults.cardElevation(defaultElevation = elevation),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("plan_card_${plan.id}")
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = if (selected) Icons.Rounded.CheckCircle else Icons.Rounded.RadioButtonUnchecked,
                contentDescription = if (selected) "Selected" else "Not selected",
                tint = if (selected) BordeauxPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(24.dp)
            )
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = plan.title,
                        style = MaterialTheme.typography.titleMedium,
                        color = if (selected) BordeauxPrimary else MaterialTheme.colorScheme.onSurface
                    )
                    if (!plan.badgeText.isNullOrBlank()) {
                        Surface(color = GoldTertiary, shape = CircleShape) {
                            Text(
                                text = plan.badgeText,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = CreamCard,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                            )
                        }
                    }
                }
                Text(
                    text = buildString {
                        append(plan.durationLabel)
                        if (plan.durationDays > 30) {
                            append(" • ~NPR ${plan.monthlyEquivalentNpr}/mo")
                        }
                        if (!plan.savingsText.isNullOrBlank()) {
                            append(" • ${plan.savingsText}")
                        }
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = if (plan.savingsText != null) SageDeep else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Spacer(Modifier.width(8.dp))
            Text(
                text = plan.formattedPrice,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = if (selected) BordeauxPrimary else MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

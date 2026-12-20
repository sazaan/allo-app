package com.example.ui.components

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.School
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.FrenchCurriculumCatalog
import com.example.model.CefrLevel
import com.example.model.LearnerProfile
import com.example.ui.theme.BordeauxDeep
import com.example.ui.theme.BordeauxPrimary
import com.example.ui.theme.BordeauxSoftTint
import com.example.ui.theme.CreamCard
import com.example.ui.theme.ErrorCrimson
import com.example.ui.theme.GoldSoftTint
import com.example.ui.theme.GoldTertiary
import com.example.ui.theme.SageDeep
import com.example.ui.theme.SageSecondary
import com.example.ui.theme.SageSoftTint
import com.example.ui.theme.SuccessSage

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun OnboardingWizardView(
    profile: LearnerProfile,
    isPipSpeaking: Boolean,
    onPlayFrench: (String, Boolean) -> Unit,
    onFinishOnboarding: (
        targetExam: String,
        targetCefr: String,
        dailyXpGoal: Long,
        placedLevel: CefrLevel,
        diagnosticScorePercent: Int?
    ) -> Unit,
    onSkip: () -> Unit
) {
    var step by remember { mutableIntStateOf(0) } // 0 = Goals, 1 = Start Choice, 2 = Diagnostic Quiz, 3 = Placement Result
    var selectedExam by remember { mutableStateOf(profile.targetExam) }
    var selectedTargetCefr by remember { mutableStateOf(profile.targetCefr) }
    var selectedDailyGoal by remember { mutableStateOf(profile.dailyXpGoal.coerceIn(30L, 100L)) }

    val diagnosticQuestions = remember { FrenchCurriculumCatalog.diagnosticPlacementQuestions }
    var qIndex by remember { mutableIntStateOf(0) }
    var selectedOption by remember { mutableStateOf<Int?>(null) }
    var checked by remember { mutableStateOf(false) }
    var correctCount by remember { mutableIntStateOf(0) }
    var placedLevel by remember { mutableStateOf(CefrLevel.A1) }

    BackHandler(enabled = step > 0) {
        if (step == 2 && qIndex == 0 && !checked) {
            step = 1
        } else if (step == 1) {
            step = 0
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .windowInsetsPadding(WindowInsets.safeDrawing),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 560.dp)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Top bar with Back / Skip
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (step in 1..2) {
                    IconButton(onClick = { if (step == 1) step = 0 else step = 1 }) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                } else {
                    Spacer(Modifier.width(48.dp))
                }
                Text(
                    text = when (step) {
                        0 -> "Step 1 of 2 • Your Goal"
                        1 -> "Step 2 of 2 • Starting Point"
                        2 -> "Level Check • ${qIndex + 1}/${diagnosticQuestions.size}"
                        else -> "Your French Plan"
                    },
                    style = MaterialTheme.typography.labelLarge,
                    color = BordeauxPrimary
                )
                TextButton(
                    onClick = onSkip,
                    modifier = Modifier
                        .height(48.dp)
                        .testTag("onboarding_skip_button")
                ) {
                    Text("Skip")
                }
            }

            when (step) {
                0 -> {
                    Card(
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(containerColor = CreamCard),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            PipMascot(
                                size = 84.dp,
                                mood = if (isPipSpeaking) PipMood.SPEAKING else PipMood.CELEBRATING,
                                equippedHatId = "hat_beret"
                            )
                            Spacer(Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(
                                    text = "Bienvenue, ${profile.displayName.substringBefore(" ")} !",
                                    style = MaterialTheme.typography.titleLarge,
                                    color = BordeauxPrimary
                                )
                                Text(
                                    text = "Let's tailor your French path from beginner A1 to C2 mastery and exam readiness.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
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
                            verticalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            Text("Which certification are you targeting?", style = MaterialTheme.typography.titleSmall, color = BordeauxPrimary)
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                listOf("TEF" to "TEF / TEF Canada", "TCF" to "TCF / Fluency").forEach { (code, label) ->
                                    FilterChip(
                                        selected = selectedExam == code,
                                        onClick = { selectedExam = code },
                                        label = { Text(label, fontWeight = FontWeight.SemiBold) },
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = BordeauxPrimary,
                                            selectedLabelColor = CreamCard
                                        ),
                                        modifier = Modifier.height(48.dp)
                                    )
                                }
                            }

                            Text("Target CEFR Level", style = MaterialTheme.typography.titleSmall, color = BordeauxPrimary)
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                listOf("A2", "B1", "B2", "C1", "C2").forEach { cefr ->
                                    FilterChip(
                                        selected = selectedTargetCefr == cefr,
                                        onClick = { selectedTargetCefr = cefr },
                                        label = { Text(cefr, fontWeight = FontWeight.Bold) },
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = BordeauxPrimary,
                                            selectedLabelColor = CreamCard
                                        ),
                                        modifier = Modifier.height(48.dp)
                                    )
                                }
                            }

                            Text("Daily Study Pace", style = MaterialTheme.typography.titleSmall, color = BordeauxPrimary)
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                listOf(
                                    30L to "Casual (30 XP)",
                                    50L to "Steady (50 XP)",
                                    100L to "Intensive (100)"
                                ).forEach { (goal, label) ->
                                    FilterChip(
                                        selected = selectedDailyGoal == goal,
                                        onClick = { selectedDailyGoal = goal },
                                        label = { Text(label) },
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = SageDeep,
                                            selectedLabelColor = CreamCard
                                        ),
                                        modifier = Modifier.height(48.dp)
                                    )
                                }
                            }
                        }
                    }

                    Button(
                        onClick = { step = 1 },
                        colors = ButtonDefaults.buttonColors(containerColor = BordeauxPrimary),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(54.dp)
                            .testTag("onboarding_continue_button")
                    ) {
                        Text("Continue", style = MaterialTheme.typography.titleMedium)
                    }
                }

                1 -> {
                    Text(
                        text = "Where should Pip place you?",
                        style = MaterialTheme.typography.headlineMedium,
                        color = BordeauxPrimary
                    )
                    Text(
                        text = "Start from Unit 1 or take a quick 8-question level check to unlock your exact CEFR tier right away.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Card(
                        onClick = {
                            step = 2
                            qIndex = 0
                            selectedOption = null
                            checked = false
                            correctCount = 0
                        },
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(containerColor = CreamCard),
                        border = BorderStroke(1.5.dp, BordeauxPrimary.copy(alpha = 0.7f)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("onboarding_start_diagnostic_button")
                    ) {
                        Row(
                            modifier = Modifier.padding(18.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(color = BordeauxSoftTint, shape = RoundedCornerShape(14.dp)) {
                                Icon(
                                    Icons.Rounded.AutoAwesome,
                                    contentDescription = null,
                                    tint = BordeauxPrimary,
                                    modifier = Modifier.padding(12.dp)
                                )
                            }
                            Spacer(Modifier.width(14.dp))
                            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text("Take 2-Minute Level Check", style = MaterialTheme.typography.titleMedium, color = BordeauxPrimary)
                                Text(
                                    "8 graduated questions (A1 → C2) to unlock your true starting level immediately.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }

                    Card(
                        onClick = {
                            onFinishOnboarding(
                                selectedExam,
                                selectedTargetCefr,
                                selectedDailyGoal,
                                CefrLevel.A1,
                                null
                            )
                        },
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(containerColor = CreamCard),
                        border = BorderStroke(1.dp, SageSecondary.copy(alpha = 0.6f)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("onboarding_start_a1_button")
                    ) {
                        Row(
                            modifier = Modifier.padding(18.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(color = SageSoftTint, shape = RoundedCornerShape(14.dp)) {
                                Icon(
                                    Icons.Rounded.Explore,
                                    contentDescription = null,
                                    tint = SageDeep,
                                    modifier = Modifier.padding(12.dp)
                                )
                            }
                            Spacer(Modifier.width(14.dp))
                            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text("I'm a Complete Beginner (Start at A1)", style = MaterialTheme.typography.titleMedium, color = SageDeep)
                                Text(
                                    "Begin step-by-step from phonetics, Bonjour etiquette, and Parisian cafés.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }

                2 -> {
                    val q = diagnosticQuestions[qIndex]
                    LinearProgressIndicator(
                        progress = { (qIndex + 1).toFloat() / diagnosticQuestions.size.toFloat() },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(RoundedCornerShape(50)),
                        color = BordeauxPrimary,
                        trackColor = MaterialTheme.colorScheme.surfaceVariant
                    )

                    Card(
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(containerColor = CreamCard),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Text(q.prompt, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onSurface)
                            q.frenchAudioPrompt?.let { audio ->
                                AudioPlayButtonRow(
                                    frenchText = audio,
                                    onPlayNormal = { onPlayFrench(audio, false) },
                                    onPlaySlow = { onPlayFrench(audio, true) }
                                )
                            }
                        }
                    }

                    q.options.forEachIndexed { idx, opt ->
                        val isSelected = selectedOption == idx
                        val isRight = idx == q.correctIndex
                        val bg = when {
                            checked && isRight -> SageSoftTint
                            checked && isSelected && !isRight -> MaterialTheme.colorScheme.errorContainer
                            isSelected -> BordeauxSoftTint
                            else -> CreamCard
                        }
                        val borderCol = when {
                            checked && isRight -> SuccessSage
                            checked && isSelected && !isRight -> ErrorCrimson
                            isSelected -> BordeauxPrimary
                            else -> MaterialTheme.colorScheme.outline
                        }
                        Surface(
                            onClick = { if (!checked) selectedOption = idx },
                            shape = RoundedCornerShape(16.dp),
                            color = bg,
                            border = BorderStroke(1.3.dp, borderCol),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = opt,
                                style = MaterialTheme.typography.bodyLarge,
                                modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp)
                            )
                        }
                    }

                    AnimatedVisibility(visible = checked) {
                        val wasRight = selectedOption == q.correctIndex
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = if (wasRight) SageSoftTint else GoldSoftTint,
                            border = BorderStroke(1.dp, if (wasRight) SuccessSage else GoldTertiary),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = q.explanation,
                                style = MaterialTheme.typography.bodySmall,
                                color = if (wasRight) SageDeep else Color(0xFF634817),
                                modifier = Modifier.padding(14.dp)
                            )
                        }
                    }

                    Button(
                        onClick = {
                            if (!checked) {
                                checked = true
                                if (selectedOption == q.correctIndex) {
                                    correctCount += 1
                                }
                            } else if (qIndex + 1 < diagnosticQuestions.size) {
                                qIndex += 1
                                selectedOption = null
                                checked = false
                            } else {
                                placedLevel = FrenchCurriculumCatalog.evaluateDiagnosticPlacement(correctCount)
                                step = 3
                            }
                        },
                        enabled = selectedOption != null,
                        colors = ButtonDefaults.buttonColors(containerColor = BordeauxPrimary),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(54.dp)
                            .testTag("onboarding_diag_action_button")
                    ) {
                        Text(
                            if (!checked) "Check Answer"
                            else if (qIndex + 1 < diagnosticQuestions.size) "Next Question"
                            else "See My Placement"
                        )
                    }
                }

                else -> {
                    val pct = ((correctCount.toFloat() / diagnosticQuestions.size.toFloat()) * 100f).toInt()
                    Card(
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(containerColor = CreamCard),
                        border = BorderStroke(1.5.dp, SuccessSage.copy(alpha = 0.65f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(22.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            PipMascot(size = 110.dp, mood = PipMood.CELEBRATING, equippedHatId = "hat_crown")
                            Surface(color = BordeauxSoftTint, shape = RoundedCornerShape(50)) {
                                Text(
                                    text = "RECOMMENDED LEVEL • ${placedLevel.code}",
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = BordeauxDeep,
                                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                                )
                            }
                            Text(
                                text = placedLevel.label,
                                style = MaterialTheme.typography.headlineSmall,
                                color = BordeauxPrimary
                            )
                            Text(
                                text = "You scored $correctCount/${diagnosticQuestions.size} ($pct%). Levels A1 through ${placedLevel.code} are now unlocked for you!",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    Button(
                        onClick = {
                            onFinishOnboarding(
                                selectedExam,
                                selectedTargetCefr,
                                selectedDailyGoal,
                                placedLevel,
                                pct
                            )
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = BordeauxPrimary),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(54.dp)
                            .testTag("onboarding_finish_button")
                    ) {
                        Icon(Icons.Rounded.CheckCircle, contentDescription = null)
                        Spacer(Modifier.width(8.dp))
                        Text("Enter My French Path", style = MaterialTheme.typography.titleMedium)
                    }

                    OutlinedButton(
                        onClick = { step = 1 },
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                    ) {
                        Icon(Icons.Rounded.School, contentDescription = null)
                        Spacer(Modifier.width(8.dp))
                        Text("Change Starting Choice")
                    }
                }
            }
        }
    }
}

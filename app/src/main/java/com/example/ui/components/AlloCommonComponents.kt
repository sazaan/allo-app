package com.example.ui.components

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.scaleIn
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AllInclusive
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.CloudDone
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.SlowMotionVideo
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.model.AssessmentQuestion
import com.example.model.LearnerProfile
import com.example.ui.theme.BordeauxPrimary
import com.example.ui.theme.BordeauxSoftTint
import com.example.ui.theme.ErrorCrimson
import com.example.ui.theme.GoldCrest
import com.example.ui.theme.GoldSoftTint
import com.example.ui.theme.GoldTertiary
import com.example.ui.theme.SageDeep
import com.example.ui.theme.SageSecondary
import com.example.ui.theme.SageSoftTint
import com.example.ui.theme.StreakFlame
import com.example.ui.theme.SuccessSage

@Composable
fun GamificationTopBar(
    profile: LearnerProfile,
    todayXp: Long,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.surface,
        tonalElevation = 2.dp,
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.5f))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // Streak Flame
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Rounded.LocalFireDepartment,
                    contentDescription = "Daily streak",
                    tint = StreakFlame,
                    modifier = Modifier.size(22.dp)
                )
                Spacer(Modifier.width(4.dp))
                Text(
                    text = "${profile.currentStreak}d",
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }

            // Gold Plumes Currency
            Surface(
                color = GoldSoftTint,
                shape = RoundedCornerShape(50)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Rounded.AutoAwesome,
                        contentDescription = "Gold Plumes",
                        tint = GoldTertiary,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(Modifier.width(4.dp))
                    Text(
                        text = "${profile.goldPlumes}",
                        style = MaterialTheme.typography.labelLarge,
                        color = Color(0xFF634817)
                    )
                }
            }

            // Unlimited Pace Indicator (No hearts / No blockers)
            Surface(
                color = SageSoftTint,
                shape = RoundedCornerShape(50)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Rounded.AllInclusive,
                        contentDescription = "Unlimited pace, zero blockers",
                        tint = SageDeep,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(Modifier.width(4.dp))
                    Text(
                        text = "${todayXp}/${profile.dailyXpGoal} XP",
                        style = MaterialTheme.typography.labelMedium,
                        color = SageDeep
                    )
                }
            }

            Icon(
                imageVector = Icons.Rounded.CloudDone,
                contentDescription = "Synced across devices",
                tint = SageSecondary,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

@Composable
fun AudioPlayButtonRow(
    frenchText: String,
    onPlayNormal: (String) -> Unit,
    onPlaySlow: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        FilledTonalButton(
            onClick = { onPlayNormal(frenchText) },
            modifier = Modifier
                .height(48.dp)
                .testTag("play_normal_audio_button"),
            colors = ButtonDefaults.filledTonalButtonColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer,
                contentColor = MaterialTheme.colorScheme.onPrimaryContainer
            )
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                contentDescription = "Play French audio",
                modifier = Modifier.size(18.dp)
            )
            Spacer(Modifier.width(6.dp))
            Text("Listen", style = MaterialTheme.typography.labelLarge)
        }
        OutlinedButton(
            onClick = { onPlaySlow(frenchText) },
            modifier = Modifier
                .height(48.dp)
                .testTag("play_slow_audio_button")
        ) {
            Icon(
                imageVector = Icons.Rounded.SlowMotionVideo,
                contentDescription = "Play slow French audio",
                modifier = Modifier.size(18.dp)
            )
            Spacer(Modifier.width(6.dp))
            Text("Slow 0.65x", style = MaterialTheme.typography.labelMedium)
        }
    }
}

@Composable
fun InteractiveAssessmentView(
    title: String,
    questions: List<AssessmentQuestion>,
    currentIndex: Int,
    selectedOptionIndex: Int?,
    answerChecked: Boolean,
    correctCount: Int,
    comboStreak: Int,
    completed: Boolean,
    passThresholdPercent: Int = 80,
    earnedXp: Int,
    earnedPlumes: Int,
    equippedHatId: String,
    equippedScarfStyle: String,
    isPipSpeaking: Boolean,
    onSelectOption: (Int) -> Unit,
    onCheckAnswer: () -> Unit,
    onNext: () -> Unit,
    onRetry: () -> Unit,
    onClose: () -> Unit,
    onPlayAudio: (String, Boolean) -> Unit
) {
    BackHandler(onBack = onClose)

    if (completed) {
        val total = questions.size.coerceAtLeast(1)
        val scorePercent = ((correctCount.toFloat() / total.toFloat()) * 100f).toInt()
        val passed = scorePercent >= passThresholdPercent

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            AnimatedVisibility(visible = true, enter = fadeIn() + scaleIn()) {
                PipMascot(
                    size = 160.dp,
                    mood = if (passed) PipMood.CELEBRATING else PipMood.ENCOURAGING,
                    equippedHatId = equippedHatId,
                    equippedScarfStyle = equippedScarfStyle
                )
            }
            Spacer(Modifier.height(16.dp))
            Text(
                text = if (passed) "Félicitations !" else "Presque ! Keep Going!",
                style = MaterialTheme.typography.displayMedium,
                color = if (passed) BordeauxPrimary else MaterialTheme.colorScheme.onBackground,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = if (passed) {
                    "You scored $scorePercent% ($correctCount/$total) and unlocked your next milestone."
                } else {
                    "You scored $scorePercent% ($correctCount/$total). Reach $passThresholdPercent% to unlock the next step—unlimited retries, zero blockers!"
                },
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(24.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                RewardStatTile(
                    label = "Earned XP",
                    value = "+$earnedXp",
                    containerColor = BordeauxSoftTint,
                    textColor = BordeauxPrimary,
                    modifier = Modifier.weight(1f)
                )
                RewardStatTile(
                    label = "Gold Plumes",
                    value = "+$earnedPlumes",
                    containerColor = GoldSoftTint,
                    textColor = Color(0xFF634817),
                    modifier = Modifier.weight(1f)
                )
                RewardStatTile(
                    label = "Accuracy",
                    value = "$scorePercent%",
                    containerColor = SageSoftTint,
                    textColor = SageDeep,
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(Modifier.height(28.dp))
            if (!passed) {
                Button(
                    onClick = onRetry,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp)
                        .testTag("retry_assessment_button")
                ) {
                    Icon(Icons.Rounded.Refresh, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text("Retry Test Immediately")
                }
                Spacer(Modifier.height(12.dp))
            }
            OutlinedButton(
                onClick = onClose,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .testTag("finish_assessment_button")
            ) {
                Text(if (passed) "Continue Path" else "Back to Curriculum")
            }
        }
        return
    }

    val question = questions.getOrNull(currentIndex) ?: return
    val isCorrectSelection = answerChecked && selectedOptionIndex == question.correctIndex
    val progress = (currentIndex + 1).toFloat() / questions.size.coerceAtLeast(1).toFloat()

    val pipMood = when {
        isPipSpeaking -> PipMood.SPEAKING
        answerChecked && isCorrectSelection -> PipMood.CELEBRATING
        answerChecked && !isCorrectSelection -> PipMood.ENCOURAGING
        else -> PipMood.IDLE
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 20.dp, vertical = 12.dp)
    ) {
        // Header Bar
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = onClose,
                modifier = Modifier.testTag("close_assessment_button")
            ) {
                Icon(Icons.Rounded.Close, contentDescription = "Close test")
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1
                )
                Spacer(Modifier.height(4.dp))
                LinearProgressIndicator(
                    progress = { progress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .clip(RoundedCornerShape(50)),
                    color = BordeauxPrimary,
                    trackColor = MaterialTheme.colorScheme.surfaceVariant
                )
            }
            Spacer(Modifier.width(12.dp))
            if (comboStreak >= 2) {
                Surface(
                    color = GoldSoftTint,
                    shape = RoundedCornerShape(50)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Rounded.Star,
                            contentDescription = "Combo streak",
                            tint = GoldTertiary,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(Modifier.width(4.dp))
                        Text(
                            text = "${comboStreak}x",
                            style = MaterialTheme.typography.labelLarge,
                            color = Color(0xFF634817)
                        )
                    }
                }
            }
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Spacer(Modifier.height(4.dp))

            // Pip Cheerleader + Question Prompt
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                PipMascot(
                    size = 86.dp,
                    mood = pipMood,
                    equippedHatId = equippedHatId,
                    equippedScarfStyle = equippedScarfStyle
                )
                Spacer(Modifier.width(10.dp))
                Surface(
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                ) {
                    Text(
                        text = question.prompt,
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier.padding(14.dp)
                    )
                }
            }

            // Optional French Listening Audio Card
            if (!question.frenchAudioPrompt.isNullOrBlank()) {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(
                            text = "Audio Prompt",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(Modifier.height(8.dp))
                        AudioPlayButtonRow(
                            frenchText = question.frenchAudioPrompt,
                            onPlayNormal = { onPlayAudio(it, false) },
                            onPlaySlow = { onPlayAudio(it, true) }
                        )
                    }
                }
            }

            // Answer Choices
            question.options.forEachIndexed { idx, option ->
                val isSelected = selectedOptionIndex == idx
                val isCorrectOption = idx == question.correctIndex

                val containerColor = when {
                    answerChecked && isCorrectOption -> SageSoftTint
                    answerChecked && isSelected && !isCorrectOption -> Color(0xFFFBE6E8)
                    isSelected -> MaterialTheme.colorScheme.primaryContainer
                    else -> MaterialTheme.colorScheme.surface
                }
                val borderColor = when {
                    answerChecked && isCorrectOption -> SuccessSage
                    answerChecked && isSelected && !isCorrectOption -> ErrorCrimson
                    isSelected -> MaterialTheme.colorScheme.primary
                    else -> MaterialTheme.colorScheme.outline
                }

                Surface(
                    onClick = { onSelectOption(idx) },
                    enabled = !answerChecked,
                    shape = RoundedCornerShape(16.dp),
                    color = containerColor,
                    border = BorderStroke(if (isSelected || (answerChecked && isCorrectOption)) 2.dp else 1.dp, borderColor),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("assessment_option_$idx")
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(28.dp)
                                .clip(CircleShape)
                                .background(
                                    if (isSelected) MaterialTheme.colorScheme.primary
                                    else MaterialTheme.colorScheme.surfaceVariant
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "${idx + 1}",
                                style = MaterialTheme.typography.labelLarge,
                                color = if (isSelected) MaterialTheme.colorScheme.onPrimary
                                else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Spacer(Modifier.width(12.dp))
                        Text(
                            text = option,
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.weight(1f)
                        )
                        if (answerChecked && isCorrectOption) {
                            Icon(
                                imageVector = Icons.Rounded.CheckCircle,
                                contentDescription = "Correct option",
                                tint = SuccessSage
                            )
                        }
                    }
                }
            }

            // Explanation Feedback Card
            AnimatedVisibility(visible = answerChecked) {
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = if (isCorrectSelection) SageSoftTint else GoldSoftTint,
                    border = BorderStroke(1.dp, if (isCorrectSelection) SuccessSage else GoldTertiary),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(
                            text = if (isCorrectSelection) "Bravo ! Exactement." else "Bon essai — voici l'astuce :",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = if (isCorrectSelection) SageDeep else Color(0xFF634817)
                        )
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = question.explanation,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        if (!question.frenchAudioPrompt.isNullOrBlank()) {
                            Spacer(Modifier.height(6.dp))
                            Text(
                                text = "Transcript: « ${question.frenchAudioPrompt} »",
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.SemiBold,
                                color = BordeauxPrimary
                            )
                        }
                    }
                }
            }
        }

        Spacer(Modifier.height(12.dp))

        if (!answerChecked) {
            Button(
                onClick = onCheckAnswer,
                enabled = selectedOptionIndex != null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
                    .testTag("check_answer_button")
            ) {
                Text("Check Answer")
            }
        } else {
            Button(
                onClick = onNext,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
                    .testTag("next_question_button"),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isCorrectSelection) SuccessSage else BordeauxPrimary
                )
            ) {
                Text(if (currentIndex + 1 < questions.size) "Continue" else "See Results")
            }
        }
    }
}

@Composable
private fun RewardStatTile(
    label: String,
    value: String,
    containerColor: Color,
    textColor: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        color = containerColor,
        shape = RoundedCornerShape(18.dp)
    ) {
        Column(
            modifier = Modifier.padding(vertical = 14.dp, horizontal = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = textColor
            )
            Spacer(Modifier.height(2.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = textColor.copy(alpha = 0.85f)
            )
        }
    }
}

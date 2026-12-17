package com.example.ui.components

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.ErrorOutline
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.PracticeAndExamCatalog
import com.example.model.AssessmentQuestion
import com.example.ui.theme.BordeauxPrimary
import com.example.ui.theme.BordeauxSoftTint
import com.example.ui.theme.CreamCard
import com.example.ui.theme.ErrorCrimson
import com.example.ui.theme.GoldSoftTint
import com.example.ui.theme.GoldTertiary
import com.example.ui.theme.SageDeep
import com.example.ui.theme.SageSoftTint
import com.example.ui.theme.SuccessSage

@Composable
fun TimedExamSimulatorView(
    title: String,
    sectionCode: String,
    exam: String,
    questions: List<AssessmentQuestion>,
    currentIndex: Int,
    remainingSeconds: Int,
    totalSeconds: Int,
    selections: Map<Int, Int>,
    audioPlaysUsed: Map<Int, Int>,
    finished: Boolean,
    timedOut: Boolean,
    equippedHatId: String,
    equippedScarfStyle: String,
    onSelectOption: (Int, Int) -> Unit,
    onJumpQuestion: (Int) -> Unit,
    onPlayTimedAudio: (Int, String) -> Unit,
    onSubmitExam: () -> Unit,
    onRetry: () -> Unit,
    onClose: () -> Unit
) {
    BackHandler(onBack = onClose)

    if (finished) {
        val total = questions.size.coerceAtLeast(1)
        val correctCount = questions.indices.count { selections[it] == questions[it].correctIndex }
        val scorePercent = ((correctCount.toFloat() / total.toFloat()) * 100f).toInt()
        val report = PracticeAndExamCatalog.scorePercentToSectionReport(
            sectionCode = if (sectionCode == "CO") "CO" else "CE",
            label = sectionCode,
            scorePercent = scorePercent
        )
        val elapsedSec = (totalSeconds - remainingSeconds).coerceAtLeast(0)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                PipMascot(
                    size = 96.dp,
                    mood = if (scorePercent >= 70) PipMood.CELEBRATING else PipMood.ENCOURAGING,
                    equippedHatId = equippedHatId,
                    equippedScarfStyle = equippedScarfStyle
                )
                Spacer(Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = if (timedOut) "Time Expired — Official Report" else "Exam Submitted — Official Report",
                        style = MaterialTheme.typography.headlineSmall,
                        color = BordeauxPrimary
                    )
                    Text(
                        text = "$correctCount / $total correct ($scorePercent%) • Time used: ${formatClock(elapsedSec)}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = GoldSoftTint),
                border = BorderStroke(1.5.dp, GoldTertiary),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = "NCLC ${report.nclc} • CEFR ${report.cefr}",
                        style = MaterialTheme.typography.titleLarge,
                        color = Color(0xFF634817)
                    )
                    Text(
                        text = "$exam Equivalent: ${if (exam == "TEF") "${report.tefScoreOutOf699} / 699" else report.tcfScoreText}",
                        style = MaterialTheme.typography.titleSmall,
                        color = BordeauxPrimary
                    )
                    Text(
                        text = "+${if (sectionCode == "FULL_MOCK") 90 else 50} XP synced to your cloud certification tracker.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                Button(
                    onClick = onRetry,
                    colors = ButtonDefaults.buttonColors(containerColor = BordeauxPrimary),
                    modifier = Modifier.weight(1f).height(50.dp)
                ) {
                    Text("Retake Timed")
                }
                OutlinedButton(
                    onClick = onClose,
                    modifier = Modifier.weight(1f).height(50.dp).testTag("timed_exam_done_button")
                ) {
                    Text("Back to Hub")
                }
            }

            Text("Question-by-Question Review", style = MaterialTheme.typography.titleMedium)

            questions.forEachIndexed { idx, q ->
                val userPick = selections[idx]
                val isCorrect = userPick == q.correctIndex
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (isCorrect) SageSoftTint.copy(alpha = 0.5f) else BordeauxSoftTint.copy(alpha = 0.45f)
                    ),
                    border = BorderStroke(1.dp, if (isCorrect) SuccessSage else ErrorCrimson),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = if (isCorrect) Icons.Rounded.CheckCircle else Icons.Rounded.ErrorOutline,
                                contentDescription = null,
                                tint = if (isCorrect) SuccessSage else ErrorCrimson,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(Modifier.width(6.dp))
                            Text(
                                text = "Q${idx + 1}: ${if (isCorrect) "Correct" else if (userPick == null) "Unanswered" else "Incorrect"}",
                                style = MaterialTheme.typography.labelLarge
                            )
                        }
                        Text(q.prompt, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
                        Text(
                            text = "Correct answer: ${q.options.getOrElse(q.correctIndex) { "" }}",
                            style = MaterialTheme.typography.bodySmall,
                            color = SageDeep
                        )
                        if (!isCorrect && userPick != null) {
                            Text(
                                text = "Your choice: ${q.options.getOrElse(userPick) { "" }}",
                                style = MaterialTheme.typography.bodySmall,
                                color = ErrorCrimson
                            )
                        }
                        Text(q.explanation, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
            Spacer(Modifier.height(24.dp))
        }
        return
    }

    val question = questions.getOrNull(currentIndex) ?: return
    val selectedOpt = selections[currentIndex]
    val playsUsed = audioPlaysUsed[currentIndex] ?: 0
    val urgentColor = when {
        remainingSeconds <= 30 -> ErrorCrimson
        remainingSeconds <= 90 -> GoldTertiary
        else -> BordeauxPrimary
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 18.dp, vertical = 12.dp)
    ) {
        // Strict Clock Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onClose, modifier = Modifier.testTag("close_timed_exam_button")) {
                Icon(Icons.Rounded.Close, contentDescription = "Exit timed exam")
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleSmall, maxLines = 1)
                Text(
                    text = "${selections.size}/${questions.size} answered • Strict mode (no mid-exam hints)",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Surface(
                color = urgentColor.copy(alpha = 0.14f),
                shape = RoundedCornerShape(50),
                border = BorderStroke(1.dp, urgentColor)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Rounded.Timer, contentDescription = "Time remaining", tint = urgentColor, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text(
                        text = formatClock(remainingSeconds),
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = urgentColor,
                        modifier = Modifier.testTag("timed_exam_clock")
                    )
                }
            }
        }

        Spacer(Modifier.height(8.dp))

        // Question Navigator Pills (Jump freely before submitting)
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(vertical = 4.dp)
        ) {
            itemsIndexed(questions) { idx, _ ->
                val isCurrent = idx == currentIndex
                val answered = selections.containsKey(idx)
                Surface(
                    onClick = { onJumpQuestion(idx) },
                    shape = CircleShape,
                    color = when {
                        isCurrent -> BordeauxPrimary
                        answered -> SageSoftTint
                        else -> MaterialTheme.colorScheme.surface
                    },
                    border = BorderStroke(1.dp, if (isCurrent) BordeauxPrimary else MaterialTheme.colorScheme.outline),
                    modifier = Modifier.size(48.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = "${idx + 1}",
                            style = MaterialTheme.typography.labelLarge,
                            color = when {
                                isCurrent -> CreamCard
                                answered -> SageDeep
                                else -> MaterialTheme.colorScheme.onSurface
                            }
                        )
                    }
                }
            }
        }

        Spacer(Modifier.height(10.dp))

        // Question Body
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Question ${currentIndex + 1} of ${questions.size}\n${question.prompt}",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(16.dp)
                )
            }

            if (!question.frenchAudioPrompt.isNullOrBlank()) {
                val left = (2 - playsUsed).coerceAtLeast(0)
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = GoldSoftTint),
                    border = BorderStroke(1.dp, GoldTertiary)
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            text = "Official Audio Prompt ($left of 2 plays remaining)",
                            style = MaterialTheme.typography.labelMedium,
                            color = Color(0xFF634817)
                        )
                        Button(
                            onClick = { onPlayTimedAudio(currentIndex, question.frenchAudioPrompt) },
                            enabled = left > 0,
                            colors = ButtonDefaults.buttonColors(containerColor = BordeauxPrimary),
                            modifier = Modifier.height(48.dp)
                        ) {
                            Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = null)
                            Spacer(Modifier.width(6.dp))
                            Text(if (left > 0) "Play Audio ($left left)" else "Audio Limit Reached")
                        }
                    }
                }
            }

            question.options.forEachIndexed { optIdx, opt ->
                val isPicked = selectedOpt == optIdx
                Surface(
                    onClick = { onSelectOption(currentIndex, optIdx) },
                    shape = RoundedCornerShape(16.dp),
                    color = if (isPicked) BordeauxSoftTint else MaterialTheme.colorScheme.surface,
                    border = BorderStroke(if (isPicked) 2.dp else 1.dp, if (isPicked) BordeauxPrimary else MaterialTheme.colorScheme.outline),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("timed_option_$optIdx")
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(28.dp)
                                .clip(CircleShape)
                                .background(if (isPicked) BordeauxPrimary else MaterialTheme.colorScheme.surfaceVariant),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                "${optIdx + 1}",
                                style = MaterialTheme.typography.labelLarge,
                                color = if (isPicked) CreamCard else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Spacer(Modifier.width(12.dp))
                        Text(opt, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.weight(1f))
                    }
                }
            }
            Spacer(Modifier.height(12.dp))
        }

        // Bottom Navigation & Final Submit
        Row(
            modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            OutlinedButton(
                onClick = { onJumpQuestion((currentIndex - 1).coerceAtLeast(0)) },
                enabled = currentIndex > 0,
                modifier = Modifier.height(50.dp)
            ) {
                Text("Prev")
            }
            if (currentIndex + 1 < questions.size) {
                Button(
                    onClick = { onJumpQuestion(currentIndex + 1) },
                    colors = ButtonDefaults.buttonColors(containerColor = BordeauxPrimary),
                    modifier = Modifier.weight(1f).height(50.dp)
                ) {
                    Text("Next Question")
                }
            }
            Button(
                onClick = onSubmitExam,
                colors = ButtonDefaults.buttonColors(containerColor = SageDeep),
                modifier = Modifier
                    .weight(1f)
                    .height(50.dp)
                    .testTag("submit_timed_exam_button")
            ) {
                Text("Submit Exam")
            }
        }
    }
}

private fun formatClock(seconds: Int): String {
    val safe = seconds.coerceAtLeast(0)
    val mins = safe / 60
    val secs = safe % 60
    return "%02d:%02d".format(mins, secs)
}

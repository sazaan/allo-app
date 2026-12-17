package com.example.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.EditNote
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.Headphones
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.RecordVoiceOver
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material.icons.rounded.WorkspacePremium
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.PracticeAndExamCatalog
import com.example.model.AiRubricEvaluation
import com.example.model.CertificationSectionReport
import com.example.model.LearnerProfile
import com.example.model.SpeakingPromptTask
import com.example.model.WritingPromptTask
import com.example.ui.components.InteractiveAssessmentView
import com.example.ui.components.PipMascot
import com.example.ui.components.PipMood
import com.example.ui.components.TimedExamSimulatorView
import com.example.ui.theme.BordeauxPrimary
import com.example.ui.theme.BordeauxSoftTint
import com.example.ui.theme.CreamCard
import com.example.ui.theme.ErrorCrimson
import com.example.ui.theme.GoldSoftTint
import com.example.ui.theme.GoldTertiary
import com.example.ui.theme.SageDeep
import com.example.ui.theme.SageSoftTint
import com.example.ui.theme.SuccessSage
import com.example.ui.viewmodel.PracticeAndExamViewModel
import kotlinx.coroutines.delay

@Composable
fun ExamPrepScreen(
    viewModel: PracticeAndExamViewModel,
    profile: LearnerProfile,
    isListening: Boolean,
    isPipSpeaking: Boolean,
    audioError: String?,
    onPlayFrench: (String, Boolean) -> Unit
) {
    val selectedExam by viewModel.selectedExam.collectAsStateWithLifecycle()
    val selectedCefr by viewModel.selectedExamCefr.collectAsStateWithLifecycle()
    val activeSection by viewModel.activeExamSection.collectAsStateWithLifecycle()
    val objectiveQuestions by viewModel.activeExamObjectiveQuestions.collectAsStateWithLifecycle()
    val qIndex by viewModel.examQuestionIndex.collectAsStateWithLifecycle()
    val selectedOpt by viewModel.examSelectedOption.collectAsStateWithLifecycle()
    val checked by viewModel.examChecked.collectAsStateWithLifecycle()
    val correctCount by viewModel.examCorrectCount.collectAsStateWithLifecycle()
    val finished by viewModel.examObjectiveFinished.collectAsStateWithLifecycle()
    val isLoadingAi by viewModel.isLoadingQuiz.collectAsStateWithLifecycle()
    val errorMsg by viewModel.errorMessage.collectAsStateWithLifecycle()

    val isStrictTimed by viewModel.isStrictTimedExam.collectAsStateWithLifecycle()
    val remainingSecs by viewModel.examRemainingSeconds.collectAsStateWithLifecycle()
    val totalSecs by viewModel.examTotalSeconds.collectAsStateWithLifecycle()
    val timedSelections by viewModel.timedSelections.collectAsStateWithLifecycle()
    val timedAudioPlays by viewModel.timedAudioPlays.collectAsStateWithLifecycle()
    val timedOutOnSubmit by viewModel.timedOutOnSubmit.collectAsStateWithLifecycle()

    var activeWritingTask by remember { mutableStateOf<WritingPromptTask?>(null) }
    var activeSpeakingTask by remember { mutableStateOf<SpeakingPromptTask?>(null) }

    if (activeSection != null && objectiveQuestions.isNotEmpty()) {
        val isFullMock = activeSection == "FULL_MOCK"
        if (isStrictTimed) {
            TimedExamSimulatorView(
                title = if (isFullMock) "Timed $selectedExam Full Mock • $selectedCefr" else "Timed $selectedExam ${activeSection} • $selectedCefr",
                sectionCode = activeSection!!,
                exam = selectedExam,
                questions = objectiveQuestions,
                currentIndex = qIndex,
                remainingSeconds = remainingSecs,
                totalSeconds = totalSecs,
                selections = timedSelections,
                audioPlaysUsed = timedAudioPlays,
                finished = finished,
                timedOut = timedOutOnSubmit,
                equippedHatId = profile.equippedHatId,
                equippedScarfStyle = profile.equippedScarfStyle,
                onSelectOption = viewModel::selectTimedOption,
                onJumpQuestion = viewModel::jumpToTimedQuestion,
                onPlayTimedAudio = { idx, text -> viewModel.playTimedAudioWithLimit(idx, text) },
                onSubmitExam = { viewModel.finishTimedObjectiveExam(timedOut = false) },
                onRetry = { viewModel.startObjectiveExamSection(activeSection!!, useAiFresh = false, strictTimed = true) },
                onClose = viewModel::closeObjectiveExam
            )
            return
        }
        InteractiveAssessmentView(
            title = if (isFullMock) "$selectedExam Full Mock • $selectedCefr" else "$selectedExam ${activeSection} • $selectedCefr",
            questions = objectiveQuestions,
            currentIndex = qIndex,
            selectedOptionIndex = selectedOpt,
            answerChecked = checked,
            correctCount = correctCount,
            comboStreak = 0,
            completed = finished,
            passThresholdPercent = 70,
            earnedXp = if (isFullMock) 75 else 40,
            earnedPlumes = if (isFullMock) {
                if (correctCount * 100 / objectiveQuestions.size.coerceAtLeast(1) >= 70) 35 else 15
            } else {
                if (correctCount * 100 / objectiveQuestions.size.coerceAtLeast(1) >= 75) 20 else 10
            },
            equippedHatId = profile.equippedHatId,
            equippedScarfStyle = profile.equippedScarfStyle,
            isPipSpeaking = isPipSpeaking,
            onSelectOption = viewModel::selectExamOption,
            onCheckAnswer = viewModel::checkExamOption,
            onNext = viewModel::nextExamQuestion,
            onRetry = { viewModel.startObjectiveExamSection(activeSection!!, useAiFresh = false, strictTimed = false) },
            onClose = viewModel::closeObjectiveExam,
            onPlayAudio = onPlayFrench
        )
        return
    }

    if (activeWritingTask != null) {
        WritingExamStudio(
            task = activeWritingTask!!,
            viewModel = viewModel,
            profile = profile,
            onBack = {
                viewModel.clearWritingEvaluation()
                activeWritingTask = null
            }
        )
        return
    }

    if (activeSpeakingTask != null) {
        SpeakingExamStudio(
            task = activeSpeakingTask!!,
            viewModel = viewModel,
            profile = profile,
            isListening = isListening,
            isPipSpeaking = isPipSpeaking,
            audioError = audioError,
            onPlayFrench = onPlayFrench,
            onBack = {
                viewModel.clearSpeakingState()
                activeSpeakingTask = null
            }
        )
        return
    }

    val filteredWriting = PracticeAndExamCatalog.writingPrompts.filter { it.exam == selectedExam }
    val filteredSpeaking = PracticeAndExamCatalog.speakingPrompts.filter { it.exam == selectedExam }
    val reports = remember(
        profile.readingScore,
        profile.listeningScore,
        profile.writingScore,
        profile.speakingScore
    ) {
        PracticeAndExamCatalog.computeCertificationReports(profile)
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(start = 18.dp, top = 14.dp, end = 18.dp, bottom = 32.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Column {
                Text(
                    text = "TEF & TCF Certification Hub",
                    style = MaterialTheme.typography.headlineLarge,
                    color = BordeauxPrimary
                )
                Text(
                    text = "Train all 4 official skills, track NCLC 1–12 & /699 projections, and sit mock exams",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.height(12.dp))
                SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                    SegmentedButton(
                        selected = selectedExam == "TEF",
                        onClick = { viewModel.selectExamMode("TEF") },
                        shape = SegmentedButtonDefaults.itemShape(0, 2)
                    ) { Text("TEF Canada / France") }
                    SegmentedButton(
                        selected = selectedExam == "TCF",
                        onClick = { viewModel.selectExamMode("TCF") },
                        shape = SegmentedButtonDefaults.itemShape(1, 2)
                    ) { Text("TCF") }
                }
                Spacer(Modifier.height(10.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(listOf("B1", "B2", "C1")) { band ->
                        FilterChip(
                            selected = selectedCefr == band,
                            onClick = { viewModel.selectExamCefr(band) },
                            label = {
                                Text(
                                    when (band) {
                                        "B1" -> "B1 (NCLC 5–6)"
                                        "B2" -> "B2 (NCLC 7–8)"
                                        else -> "C1 (NCLC 9–10)"
                                    }
                                )
                            },
                            modifier = Modifier.height(48.dp)
                        )
                    }
                }
            }
        }

        if (errorMsg != null) {
            item {
                Surface(color = MaterialTheme.colorScheme.errorContainer, shape = RoundedCornerShape(14.dp)) {
                    Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                        Text(errorMsg ?: "", style = MaterialTheme.typography.bodySmall, modifier = Modifier.weight(1f))
                        OutlinedButton(onClick = viewModel::clearError) { Text("OK") }
                    }
                }
            }
        }

        // Certification Readiness & NCLC / TEF / TCF Converter
        item {
            CertificationReadinessCard(
                selectedExam = selectedExam,
                reports = reports
            )
        }

        // Full Certification Mock Exam (Combined CE + CO)
        item {
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = GoldSoftTint),
                border = BorderStroke(1.5.dp, GoldTertiary),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Rounded.WorkspacePremium, contentDescription = null, tint = Color(0xFF634817))
                        Spacer(Modifier.width(8.dp))
                        Text(
                            text = "Full $selectedExam Certification Mock ($selectedCefr)",
                            style = MaterialTheme.typography.titleMedium,
                            color = Color(0xFF634817)
                        )
                    }
                    Spacer(Modifier.height(6.dp))
                    Text(
                        text = "Complete 10 combined Reading (CE) & Audio Listening (CO) exam items to benchmark your $selectedCefr NCLC & /699 readiness (+75 XP).",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(Modifier.height(12.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                        Button(
                            onClick = { viewModel.startObjectiveExamSection("FULL_MOCK", useAiFresh = false, strictTimed = true) },
                            colors = ButtonDefaults.buttonColors(containerColor = BordeauxPrimary),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("start_full_mock_timed")
                        ) {
                            Icon(Icons.Rounded.Timer, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(4.dp))
                            Text("Timed Mock Exam", maxLines = 1)
                        }
                        OutlinedButton(
                            onClick = { viewModel.startObjectiveExamSection("FULL_MOCK", useAiFresh = false, strictTimed = false) },
                            modifier = Modifier
                                .height(48.dp)
                                .testTag("start_full_mock_standard")
                        ) {
                            Text("Untimed")
                        }
                        OutlinedButton(
                            onClick = { viewModel.startObjectiveExamSection("FULL_MOCK", useAiFresh = true, strictTimed = true) },
                            enabled = !isLoadingAi,
                            modifier = Modifier
                                .height(48.dp)
                                .testTag("start_full_mock_ai")
                        ) {
                            if (isLoadingAi) {
                                CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp)
                            } else {
                                Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(4.dp))
                                Text("AI")
                            }
                        }
                    }
                }
            }
        }

        // Section 1: CE Reading & Lexique
        item {
            ExamObjectiveSectionCard(
                icon = Icons.AutoMirrored.Rounded.MenuBook,
                badge = "$selectedExam • CE",
                title = "Reading & Grammar (CE / Lexique)",
                subtitle = "Authentic notices, editorials, connectors & structure tailored to $selectedCefr.",
                currentScore = profile.readingScore.toInt(),
                isLoadingAi = isLoadingAi,
                onStartTimed = { viewModel.startObjectiveExamSection("CE", useAiFresh = false, strictTimed = true) },
                onStartStandard = { viewModel.startObjectiveExamSection("CE", useAiFresh = false, strictTimed = false) },
                onStartAiFresh = { viewModel.startObjectiveExamSection("CE", useAiFresh = true, strictTimed = false) },
                testTagPrefix = "ce"
            )
        }

        // Section 2: CO Listening Comprehension with Audio
        item {
            ExamObjectiveSectionCard(
                icon = Icons.Rounded.Headphones,
                badge = "$selectedExam • CO",
                title = "Listening Comprehension with Audio (CO)",
                subtitle = "Radio briefs, voicemails & debates at $selectedCefr (max 2 replays in Timed Sim).",
                currentScore = profile.listeningScore.toInt(),
                isLoadingAi = isLoadingAi,
                onStartTimed = { viewModel.startObjectiveExamSection("CO", useAiFresh = false, strictTimed = true) },
                onStartStandard = { viewModel.startObjectiveExamSection("CO", useAiFresh = false, strictTimed = false) },
                onStartAiFresh = { viewModel.startObjectiveExamSection("CO", useAiFresh = true, strictTimed = false) },
                testTagPrefix = "co"
            )
        }

        // Section 3: EE Written Expression with AI Scoring
        item {
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Rounded.EditNote, contentDescription = null, tint = BordeauxPrimary)
                        Spacer(Modifier.width(8.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Written Expression with AI Examiner (EE)", style = MaterialTheme.typography.titleMedium)
                            Text("Latest readiness: ${profile.writingScore}%", style = MaterialTheme.typography.bodySmall, color = SageDeep)
                        }
                    }
                    filteredWriting.forEach { task ->
                        Surface(
                            onClick = { activeWritingTask = task },
                            shape = RoundedCornerShape(16.dp),
                            color = BordeauxSoftTint.copy(alpha = 0.45f),
                            border = BorderStroke(1.dp, BordeauxPrimary.copy(alpha = 0.4f)),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("writing_task_${task.id}")
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Text(task.sectionLabel, style = MaterialTheme.typography.labelSmall, color = BordeauxPrimary)
                                Text(task.title, style = MaterialTheme.typography.titleSmall)
                                Text("Target: ${task.cefrTarget} • Min ${task.minWords} words", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                    }
                }
            }
        }

        // Section 4: EO Speaking Practice with AI Feedback
        item {
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Rounded.RecordVoiceOver, contentDescription = null, tint = SageDeep)
                        Spacer(Modifier.width(8.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Speaking Practice with AI Examiner (EO)", style = MaterialTheme.typography.titleMedium)
                            Text("Latest readiness: ${profile.speakingScore}%", style = MaterialTheme.typography.bodySmall, color = SageDeep)
                        }
                    }
                    filteredSpeaking.forEach { task ->
                        Surface(
                            onClick = { activeSpeakingTask = task },
                            shape = RoundedCornerShape(16.dp),
                            color = SageSoftTint.copy(alpha = 0.55f),
                            border = BorderStroke(1.dp, SageDeep.copy(alpha = 0.4f)),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("speaking_task_${task.id}")
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Text(task.sectionLabel, style = MaterialTheme.typography.labelSmall, color = SageDeep)
                                Text(task.title, style = MaterialTheme.typography.titleSmall)
                                Text("Target: ${task.cefrTarget} • ~${task.suggestedMinutes} min", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun CertificationReadinessCard(
    selectedExam: String,
    reports: List<CertificationSectionReport>
) {
    var showGuide by remember { mutableStateOf(false) }
    val minNclc = reports.minOfOrNull { it.nclc } ?: 1
    val avgTef = reports.map { it.tefScoreOutOf699 }.average().toInt()

    Card(
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "$selectedExam Readiness & NCLC Tracker",
                        style = MaterialTheme.typography.titleMedium,
                        color = BordeauxPrimary
                    )
                    Text(
                        text = "Minimum across 4 skills determines certification NCLC",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Surface(color = SageSoftTint, shape = RoundedCornerShape(50)) {
                    Text(
                        text = if (minNclc <= 1 && reports.all { it.scorePercent == 0 }) "Start Exams" else "NCLC $minNclc",
                        style = MaterialTheme.typography.labelLarge,
                        color = SageDeep,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                    )
                }
            }

            reports.forEach { r ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(r.label, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.weight(1f))
                    Text(
                        text = "${r.cefr} (NCLC ${r.nclc}) • ${if (selectedExam == "TEF") "${r.tefScoreOutOf699}/699" else r.tcfScoreText}",
                        style = MaterialTheme.typography.labelMedium,
                        color = BordeauxPrimary
                    )
                }
            }

            Text(
                text = "Projected avg TEF band: $avgTef / 699",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            PracticeAndExamCatalog.officialBenchmarks.forEach { bench ->
                val met = minNclc >= bench.requiredNclc && reports.all { it.scorePercent > 0 }
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = if (met) SageSoftTint.copy(alpha = 0.7f) else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = if (met) Icons.Rounded.Verified else Icons.Rounded.CheckCircle,
                            contentDescription = null,
                            tint = if (met) SuccessSage else MaterialTheme.colorScheme.outline,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(Modifier.width(8.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(bench.title, style = MaterialTheme.typography.labelLarge)
                            Text(bench.subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }

            OutlinedButton(
                onClick = { showGuide = !showGuide },
                modifier = Modifier.fillMaxWidth().height(48.dp)
            ) {
                Icon(
                    imageVector = if (showGuide) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                    contentDescription = null
                )
                Spacer(Modifier.width(6.dp))
                Text(if (showGuide) "Hide Official Scoring Guide" else "View Official TEF & TCF Format Guide")
            }

            AnimatedVisibility(visible = showGuide) {
                Surface(
                    color = BordeauxSoftTint.copy(alpha = 0.45f),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text("Official Score & Format Conversion", style = MaterialTheme.typography.titleSmall, color = BordeauxPrimary)
                        Text("• NCLC 5–6 (B1): ~300–399/699 — Naturalization & skilled worker base", style = MaterialTheme.typography.bodySmall)
                        Text("• NCLC 7–8 (B2): ~400–499/699 — Canada Express Entry target (EE/EO ≥10/20 on TCF)", style = MaterialTheme.typography.bodySmall)
                        Text("• NCLC 9–12 (C1–C2): ~500–699/699 — University DAP & top bilingual bonus", style = MaterialTheme.typography.bodySmall)
                        Text("• Tip: Never leave blanks on CE or CO—there is zero negative marking!", style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold)
                    }
                }
            }
        }
    }
}

@Composable
private fun ExamObjectiveSectionCard(
    icon: ImageVector,
    badge: String,
    title: String,
    subtitle: String,
    currentScore: Int,
    isLoadingAi: Boolean,
    onStartTimed: () -> Unit,
    onStartStandard: () -> Unit,
    onStartAiFresh: () -> Unit,
    testTagPrefix: String
) {
    Card(
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(icon, contentDescription = null, tint = BordeauxPrimary)
                Spacer(Modifier.width(8.dp))
                Surface(color = GoldSoftTint, shape = RoundedCornerShape(50)) {
                    Text(
                        badge,
                        style = MaterialTheme.typography.labelSmall,
                        color = Color(0xFF634817),
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
                Spacer(Modifier.weight(1f))
                Text("$currentScore%", style = MaterialTheme.typography.labelLarge, color = SageDeep)
            }
            Spacer(Modifier.height(8.dp))
            Text(title, style = MaterialTheme.typography.titleMedium)
            Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Spacer(Modifier.height(12.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                Button(
                    onClick = onStartTimed,
                    colors = ButtonDefaults.buttonColors(containerColor = BordeauxPrimary),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("start_${testTagPrefix}_timed")
                ) {
                    Icon(Icons.Rounded.Timer, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text("Timed Sim", maxLines = 1)
                }
                OutlinedButton(
                    onClick = onStartStandard,
                    modifier = Modifier
                        .height(48.dp)
                        .testTag("start_${testTagPrefix}_standard")
                ) {
                    Text("Practice")
                }
                OutlinedButton(
                    onClick = onStartAiFresh,
                    enabled = !isLoadingAi,
                    modifier = Modifier
                        .height(48.dp)
                        .testTag("start_${testTagPrefix}_ai")
                ) {
                    Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(4.dp))
                    Text("AI")
                }
            }
        }
    }
}

@Composable
private fun WritingExamStudio(
    task: WritingPromptTask,
    viewModel: PracticeAndExamViewModel,
    profile: LearnerProfile,
    onBack: () -> Unit
) {
    BackHandler(onBack = onBack)

    val eval by viewModel.writingEvaluation.collectAsStateWithLifecycle()
    val isGrading by viewModel.isGradingWriting.collectAsStateWithLifecycle()
    val errorMsg by viewModel.errorMessage.collectAsStateWithLifecycle()
    var draft by remember { mutableStateOf("") }
    val wordCount = remember(draft) { draft.trim().split(Regex("\\s+")).count { it.isNotBlank() } }

    var strictClockActive by remember(task.id) { mutableStateOf(false) }
    var remainingSecs by remember(task.id) { mutableIntStateOf(task.suggestedMinutes * 60) }
    var timeExpired by remember(task.id) { mutableStateOf(false) }

    LaunchedEffect(strictClockActive, eval) {
        if (!strictClockActive || eval != null) return@LaunchedEffect
        while (remainingSecs > 0 && strictClockActive && eval == null) {
            delay(1000L)
            remainingSecs -= 1
            if (remainingSecs == 0) {
                timeExpired = true
                strictClockActive = false
                if (draft.trim().length >= 20 && !isGrading) {
                    viewModel.gradeWritingTask(task, draft)
                }
            }
        }
    }

    val minsLeft = remainingSecs / 60
    val secsLeft = remainingSecs % 60
    val clockColor = when {
        timeExpired || remainingSecs <= 60 -> ErrorCrimson
        remainingSecs <= 180 -> GoldTertiary
        else -> BordeauxPrimary
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .imePadding()
            .verticalScroll(rememberScrollState())
            .padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack) {
                Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back to exam hub")
            }
            Column(modifier = Modifier.weight(1f)) {
                Text("${task.exam} • ${task.sectionLabel}", style = MaterialTheme.typography.labelMedium, color = BordeauxPrimary)
                Text(task.title, style = MaterialTheme.typography.titleLarge)
            }
            PipMascot(
                size = 56.dp,
                mood = if (eval != null) PipMood.CELEBRATING else PipMood.IDLE,
                equippedHatId = profile.equippedHatId,
                equippedScarfStyle = profile.equippedScarfStyle
            )
        }

        // Strict Timed Writing Bar
        Surface(
            shape = RoundedCornerShape(16.dp),
            color = clockColor.copy(alpha = 0.1f),
            border = BorderStroke(1.dp, clockColor.copy(alpha = 0.6f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                    Icon(Icons.Rounded.Timer, contentDescription = null, tint = clockColor)
                    Spacer(Modifier.width(8.dp))
                    Column {
                        Text(
                            text = if (timeExpired) "Time Expired!" else "Exam Clock: %02d:%02d".format(minsLeft, secsLeft),
                            style = MaterialTheme.typography.titleSmall,
                            color = clockColor
                        )
                        Text(
                            text = if (strictClockActive) "Auto-submits at 00:00" else "Enable strict ${task.suggestedMinutes}-min timer",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                Switch(
                    checked = strictClockActive,
                    enabled = !timeExpired && eval == null,
                    onCheckedChange = { enabled ->
                        if (enabled && remainingSecs == 0) remainingSecs = task.suggestedMinutes * 60
                        strictClockActive = enabled
                    }
                )
            }
        }

        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = GoldSoftTint),
            border = BorderStroke(1.dp, GoldTertiary)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(task.instructions, style = MaterialTheme.typography.bodyMedium)
                Spacer(Modifier.height(6.dp))
                Text(
                    "Target: ${task.cefrTarget} • Recommended minimum ${task.minWords} words (~${task.suggestedMinutes} min)",
                    style = MaterialTheme.typography.labelMedium,
                    color = Color(0xFF634817)
                )
            }
        }

        OutlinedTextField(
            value = draft,
            onValueChange = { if (!timeExpired) draft = it },
            enabled = !timeExpired,
            label = { Text("Compose your French response ($wordCount / ${task.minWords} words)") },
            minLines = 7,
            modifier = Modifier
                .fillMaxWidth()
                .testTag("writing_exam_input")
        )

        if (errorMsg != null) {
            Text(errorMsg ?: "", color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)
        }

        Button(
            onClick = { viewModel.gradeWritingTask(task, draft) },
            enabled = !isGrading && draft.isNotBlank(),
            colors = ButtonDefaults.buttonColors(containerColor = BordeauxPrimary),
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
                .testTag("submit_writing_exam_button")
        ) {
            if (isGrading) {
                CircularProgressIndicator(modifier = Modifier.size(20.dp), color = CreamCard, strokeWidth = 2.dp)
                Spacer(Modifier.width(8.dp))
                Text("Examiner Pip is grading...")
            } else {
                Icon(Icons.Rounded.AutoAwesome, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text("Submit for AI Rubric Scoring")
            }
        }

        AnimatedVisibility(visible = eval != null) {
            eval?.let { RubricEvaluationCard(eval = it) }
        }

        Spacer(Modifier.height(24.dp))
    }
}

@Composable
private fun SpeakingExamStudio(
    task: SpeakingPromptTask,
    viewModel: PracticeAndExamViewModel,
    profile: LearnerProfile,
    isListening: Boolean,
    isPipSpeaking: Boolean,
    audioError: String?,
    onPlayFrench: (String, Boolean) -> Unit,
    onBack: () -> Unit
) {
    BackHandler(onBack = onBack)

    val context = LocalContext.current
    val transcript by viewModel.speakingTranscript.collectAsStateWithLifecycle()
    val eval by viewModel.speakingEvaluation.collectAsStateWithLifecycle()
    val isGrading by viewModel.isGradingSpeaking.collectAsStateWithLifecycle()
    val errorMsg by viewModel.errorMessage.collectAsStateWithLifecycle()

    // Official 2-phase Oral Timer: 60s Prep -> Speaking Countdown
    var strictOralClock by remember(task.id) { mutableStateOf(false) }
    var inPrepPhase by remember(task.id) { mutableStateOf(true) }
    var remainingSecs by remember(task.id) { mutableIntStateOf(60) }
    var oralTimeUp by remember(task.id) { mutableStateOf(false) }

    LaunchedEffect(strictOralClock, inPrepPhase, eval) {
        if (!strictOralClock || eval != null) return@LaunchedEffect
        while (remainingSecs > 0 && strictOralClock && eval == null) {
            delay(1000L)
            remainingSecs -= 1
            if (remainingSecs == 0) {
                if (inPrepPhase) {
                    inPrepPhase = false
                    remainingSecs = task.suggestedMinutes * 60
                } else {
                    oralTimeUp = true
                    strictOralClock = false
                }
            }
        }
    }

    val clockColor = when {
        oralTimeUp || (!inPrepPhase && remainingSecs <= 30) -> ErrorCrimson
        inPrepPhase -> GoldTertiary
        else -> SageDeep
    }

    val permLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) viewModel.captureSpeakingVoice()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .imePadding()
            .verticalScroll(rememberScrollState())
            .padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack) {
                Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back to exam hub")
            }
            Column(modifier = Modifier.weight(1f)) {
                Text("${task.exam} • ${task.sectionLabel}", style = MaterialTheme.typography.labelMedium, color = SageDeep)
                Text(task.title, style = MaterialTheme.typography.titleLarge)
            }
            PipMascot(
                size = 64.dp,
                mood = when {
                    isListening -> PipMood.LISTENING
                    isPipSpeaking -> PipMood.SPEAKING
                    eval != null -> PipMood.CELEBRATING
                    else -> PipMood.IDLE
                },
                equippedHatId = profile.equippedHatId,
                equippedScarfStyle = profile.equippedScarfStyle
            )
        }

        // Strict Oral Exam Clock (Prep -> Speaking)
        Surface(
            shape = RoundedCornerShape(16.dp),
            color = clockColor.copy(alpha = 0.1f),
            border = BorderStroke(1.dp, clockColor.copy(alpha = 0.6f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                    Icon(Icons.Rounded.Timer, contentDescription = null, tint = clockColor)
                    Spacer(Modifier.width(8.dp))
                    Column {
                        Text(
                            text = when {
                                oralTimeUp -> "Speaking Time Complete"
                                inPrepPhase -> "Prep Timer: %02d:%02d".format(remainingSecs / 60, remainingSecs % 60)
                                else -> "Speaking Clock: %02d:%02d".format(remainingSecs / 60, remainingSecs % 60)
                            },
                            style = MaterialTheme.typography.titleSmall,
                            color = clockColor
                        )
                        Text(
                            text = if (strictOralClock) {
                                if (inPrepPhase) "Plan notes before recording starts" else "Official response window active"
                            } else "Enable 1m prep + ${task.suggestedMinutes}m oral clock",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                Switch(
                    checked = strictOralClock,
                    enabled = !oralTimeUp && eval == null,
                    onCheckedChange = { strictOralClock = it }
                )
            }
        }

        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = SageSoftTint),
            border = BorderStroke(1.dp, SageDeep)
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(task.scenario, style = MaterialTheme.typography.bodyMedium)
                task.bulletHints.forEach { hint ->
                    Text("• $hint", style = MaterialTheme.typography.bodySmall, color = SageDeep)
                }
            }
        }

        Button(
            onClick = {
                if (strictOralClock && inPrepPhase) {
                    inPrepPhase = false
                    remainingSecs = task.suggestedMinutes * 60
                }
                val hasPerm = ContextCompat.checkSelfPermission(
                    context,
                    Manifest.permission.RECORD_AUDIO
                ) == PackageManager.PERMISSION_GRANTED
                if (hasPerm) viewModel.captureSpeakingVoice() else permLauncher.launch(Manifest.permission.RECORD_AUDIO)
            },
            colors = ButtonDefaults.buttonColors(containerColor = SageDeep),
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
                .testTag("record_speaking_exam_button")
        ) {
            Icon(Icons.Rounded.Mic, contentDescription = null)
            Spacer(Modifier.width(8.dp))
            Text(if (isListening) "Listening in French..." else "Speak in French (Appends to Transcript)")
        }

        OutlinedTextField(
            value = transcript,
            onValueChange = viewModel::updateSpeakingTranscript,
            label = { Text("Your spoken response (editable)") },
            minLines = 5,
            modifier = Modifier
                .fillMaxWidth()
                .testTag("speaking_exam_transcript")
        )

        val err = errorMsg ?: audioError
        if (err != null) {
            Text(err, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)
        }

        Button(
            onClick = { viewModel.gradeSpeakingTask(task) },
            enabled = !isGrading && transcript.isNotBlank(),
            colors = ButtonDefaults.buttonColors(containerColor = BordeauxPrimary),
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
                .testTag("submit_speaking_exam_button")
        ) {
            if (isGrading) {
                CircularProgressIndicator(modifier = Modifier.size(20.dp), color = CreamCard, strokeWidth = 2.dp)
                Spacer(Modifier.width(8.dp))
                Text("Examiner Pip is evaluating...")
            } else {
                Icon(Icons.Rounded.AutoAwesome, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text("Get Examiner AI Feedback")
            }
        }

        AnimatedVisibility(visible = eval != null) {
            eval?.let { result ->
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    RubricEvaluationCard(eval = result)
                    if (result.correctedSample.isNotBlank()) {
                        OutlinedButton(
                            onClick = { onPlayFrench(result.correctedSample, false) },
                            modifier = Modifier.fillMaxWidth().height(48.dp)
                        ) {
                            Text("Hear Pip Read Model Answer")
                        }
                    }
                }
            }
        }

        Spacer(Modifier.height(24.dp))
    }
}

@Composable
private fun RubricEvaluationCard(eval: AiRubricEvaluation) {
    Card(
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.5.dp, SuccessSage),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(eval.estimatedNclc, style = MaterialTheme.typography.headlineSmall, color = BordeauxPrimary)
                    Text("CEFR ${eval.estimatedCefr}", style = MaterialTheme.typography.bodySmall, color = SageDeep)
                }
                Surface(color = SageSoftTint, shape = RoundedCornerShape(50)) {
                    Text(
                        "${eval.scorePercent}%",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = SageDeep,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                    )
                }
            }

            RubricBar("Grammar", eval.grammarScore)
            RubricBar("Vocabulary", eval.vocabularyScore)
            RubricBar("Coherence", eval.coherenceScore)
            RubricBar("Task & Register", eval.taskScore)

            Text("Strengths: ${eval.strengths}", style = MaterialTheme.typography.bodyMedium)
            Text("To Improve: ${eval.improvements}", style = MaterialTheme.typography.bodyMedium)

            if (eval.correctedSample.isNotBlank()) {
                Surface(color = BordeauxSoftTint.copy(alpha = 0.5f), shape = RoundedCornerShape(14.dp)) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text("Model Polished French:", style = MaterialTheme.typography.labelMedium, color = BordeauxPrimary)
                        Spacer(Modifier.height(4.dp))
                        Text(eval.correctedSample, style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }
    }
}

@Composable
private fun RubricBar(label: String, value: Int) {
    Column {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(label, style = MaterialTheme.typography.labelMedium)
            Text("$value%", style = MaterialTheme.typography.labelMedium, color = BordeauxPrimary)
        }
        Spacer(Modifier.height(3.dp))
        LinearProgressIndicator(
            progress = { value / 100f },
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
                .clip(RoundedCornerShape(50)),
            color = BordeauxPrimary
        )
    }
}

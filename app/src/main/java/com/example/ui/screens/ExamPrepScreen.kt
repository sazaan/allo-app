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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.EditNote
import androidx.compose.material.icons.rounded.Headphones
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.RecordVoiceOver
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
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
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
import com.example.model.LearnerProfile
import com.example.model.SpeakingPromptTask
import com.example.model.WritingPromptTask
import com.example.ui.components.InteractiveAssessmentView
import com.example.ui.components.PipMascot
import com.example.ui.components.PipMood
import com.example.ui.theme.BordeauxPrimary
import com.example.ui.theme.BordeauxSoftTint
import com.example.ui.theme.CreamCard
import com.example.ui.theme.GoldSoftTint
import com.example.ui.theme.GoldTertiary
import com.example.ui.theme.SageDeep
import com.example.ui.theme.SageSoftTint
import com.example.ui.theme.SuccessSage
import com.example.ui.viewmodel.PracticeAndExamViewModel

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

    var activeWritingTask by remember { mutableStateOf<WritingPromptTask?>(null) }
    var activeSpeakingTask by remember { mutableStateOf<SpeakingPromptTask?>(null) }

    if (activeSection != null && objectiveQuestions.isNotEmpty()) {
        InteractiveAssessmentView(
            title = "$selectedExam ${activeSection} • $selectedCefr",
            questions = objectiveQuestions,
            currentIndex = qIndex,
            selectedOptionIndex = selectedOpt,
            answerChecked = checked,
            correctCount = correctCount,
            comboStreak = 0,
            completed = finished,
            passThresholdPercent = 70,
            earnedXp = 40,
            earnedPlumes = if (correctCount * 100 / objectiveQuestions.size.coerceAtLeast(1) >= 75) 20 else 10,
            equippedHatId = profile.equippedHatId,
            equippedScarfStyle = profile.equippedScarfStyle,
            isPipSpeaking = isPipSpeaking,
            onSelectOption = viewModel::selectExamOption,
            onCheckAnswer = viewModel::checkExamOption,
            onNext = viewModel::nextExamQuestion,
            onRetry = { viewModel.startObjectiveExamSection(activeSection!!, useAiFresh = false) },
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

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(horizontal = 18.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Column {
                Text(
                    text = "TEF & TCF Exam Prep",
                    style = MaterialTheme.typography.headlineLarge,
                    color = BordeauxPrimary
                )
                Text(
                    text = "Train all 4 official skills mapped to CEFR & NCLC bands",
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
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("B1", "B2", "C1").forEach { band ->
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

        // Section 1: CE Reading & Lexique
        item {
            ExamObjectiveSectionCard(
                icon = Icons.AutoMirrored.Rounded.MenuBook,
                badge = "$selectedExam • CE",
                title = "Reading & Grammar (CE / Lexique)",
                subtitle = "Authentic passages, connectors, and vocabulary precision.",
                currentScore = profile.readingScore.toInt(),
                isLoadingAi = isLoadingAi,
                onStartStandard = { viewModel.startObjectiveExamSection("CE", useAiFresh = false) },
                onStartAiFresh = { viewModel.startObjectiveExamSection("CE", useAiFresh = true) },
                testTagPrefix = "ce"
            )
        }

        // Section 2: CO Listening Comprehension with Audio
        item {
            ExamObjectiveSectionCard(
                icon = Icons.Rounded.Headphones,
                badge = "$selectedExam • CO",
                title = "Listening Comprehension with Audio (CO)",
                subtitle = "Radio briefs, voicemails & debates with normal/slow replay.",
                currentScore = profile.listeningScore.toInt(),
                isLoadingAi = isLoadingAi,
                onStartStandard = { viewModel.startObjectiveExamSection("CO", useAiFresh = false) },
                onStartAiFresh = { viewModel.startObjectiveExamSection("CO", useAiFresh = true) },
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
                            Text("Written Expression with AI Scoring (EE)", style = MaterialTheme.typography.titleMedium)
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
                            Text("Speaking Practice with AI Feedback (EO)", style = MaterialTheme.typography.titleMedium)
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
private fun ExamObjectiveSectionCard(
    icon: ImageVector,
    badge: String,
    title: String,
    subtitle: String,
    currentScore: Int,
    isLoadingAi: Boolean,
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
                    onClick = onStartStandard,
                    colors = ButtonDefaults.buttonColors(containerColor = BordeauxPrimary),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("start_${testTagPrefix}_standard")
                ) {
                    Text("Practice Set")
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
                    Text("New AI Set")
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

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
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

        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = GoldSoftTint),
            border = BorderStroke(1.dp, GoldTertiary)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(task.instructions, style = MaterialTheme.typography.bodyMedium)
                Spacer(Modifier.height(6.dp))
                Text(
                    "Target: ${task.cefrTarget} • Recommended minimum ${task.minWords} words",
                    style = MaterialTheme.typography.labelMedium,
                    color = Color(0xFF634817)
                )
            }
        }

        OutlinedTextField(
            value = draft,
            onValueChange = { draft = it },
            label = { Text("Compose your French response ($wordCount words)") },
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

    val permLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) viewModel.captureSpeakingVoice()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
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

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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.ChatBubble
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.RecordVoiceOver
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.PracticeAndExamCatalog
import com.example.model.CefrLevel
import com.example.model.LearnerProfile
import com.example.model.PronunciationGuide
import com.example.model.PronunciationProgress
import com.example.ui.components.AudioPlayButtonRow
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
import com.example.ui.viewmodel.PipChatViewModel
import com.example.ui.viewmodel.PracticeAndExamViewModel

@Composable
fun PracticeScreen(
    viewModel: PracticeAndExamViewModel,
    pipChatViewModel: PipChatViewModel,
    profile: LearnerProfile,
    isListening: Boolean,
    isPipSpeaking: Boolean,
    partialTranscript: String,
    audioError: String?,
    onPlayFrench: (String, Boolean) -> Unit,
    onCaptureFrench: ((String) -> Unit) -> Unit = {}
) {
    val quizState by viewModel.quizState.collectAsStateWithLifecycle()
    val isLoadingQuiz by viewModel.isLoadingQuiz.collectAsStateWithLifecycle()
    val selectedGuide by viewModel.selectedGuide.collectAsStateWithLifecycle()
    val pronProgressList by viewModel.pronunciationProgress.collectAsStateWithLifecycle()
    val errorMsg by viewModel.errorMessage.collectAsStateWithLifecycle()

    if (quizState != null) {
        val q = quizState!!
        InteractiveAssessmentView(
            title = "${q.topic} • ${q.cefr}",
            questions = q.questions,
            currentIndex = q.index,
            selectedOptionIndex = q.selectedOption,
            answerChecked = q.checked,
            correctCount = q.correctCount,
            comboStreak = q.comboStreak,
            completed = q.finished,
            passThresholdPercent = 75,
            earnedXp = 20 + q.correctCount * 5,
            earnedPlumes = if (q.correctCount * 100 / q.questions.size.coerceAtLeast(1) >= 75) 15 else 6,
            equippedHatId = profile.equippedHatId,
            equippedScarfStyle = profile.equippedScarfStyle,
            isPipSpeaking = isPipSpeaking,
            isListening = isListening,
            partialTranscript = partialTranscript,
            onSelectOption = viewModel::selectQuizOption,
            onCheckAnswer = viewModel::checkQuizAnswer,
            onSubmitInteractive = viewModel::submitQuizInteractiveOutcome,
            onNext = viewModel::nextQuizQuestion,
            onRetry = { viewModel.startCuratedQuiz(q.topic, q.cefr) },
            onClose = viewModel::closeQuiz,
            onPlayAudio = onPlayFrench,
            onCaptureSpeech = onCaptureFrench
        )
        return
    }

    if (selectedGuide != null) {
        PronunciationGuideDetailView(
            guide = selectedGuide!!,
            viewModel = viewModel,
            profile = profile,
            isListening = isListening,
            isPipSpeaking = isPipSpeaking,
            audioError = audioError,
            onPlayFrench = onPlayFrench,
            onBack = viewModel::closePronunciationGuide
        )
        return
    }

    var subTab by remember { mutableIntStateOf(0) } // 0 = Pip Chat, 1 = Quizzes, 2 = Pronunciation
    var selectedTopic by remember { mutableStateOf(PracticeAndExamCatalog.quizTopics.first()) }
    var selectedCefr by remember { mutableStateOf("A2") }

    if (subTab == 0) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
        ) {
            Column(modifier = Modifier.padding(start = 18.dp, top = 14.dp, end = 18.dp, bottom = 10.dp)) {
                Text(
                    text = "Practice Studio",
                    style = MaterialTheme.typography.headlineLarge,
                    color = BordeauxPrimary
                )
                Text(
                    text = "Free-form French conversation with Pip, quizzes & pronunciation",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.height(10.dp))
                PracticeStudioTabBar(subTab = subTab, onSelect = { subTab = it })
            }
            PipConversationView(
                viewModel = pipChatViewModel,
                profile = profile,
                isListening = isListening,
                isPipSpeaking = isPipSpeaking,
                partialTranscript = partialTranscript,
                audioError = audioError,
                onPlayFrench = onPlayFrench
            )
        }
        return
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
                    text = "Practice Studio",
                    style = MaterialTheme.typography.headlineLarge,
                    color = BordeauxPrimary
                )
                Text(
                    text = "Free-form French conversation with Pip, quizzes & pronunciation",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.height(10.dp))
                PracticeStudioTabBar(subTab = subTab, onSelect = { subTab = it })
            }
        }

        val activeError = errorMsg ?: audioError
        if (activeError != null) {
            item {
                Surface(
                    color = MaterialTheme.colorScheme.errorContainer,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = activeError,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onErrorContainer,
                            modifier = Modifier.weight(1f)
                        )
                        OutlinedButton(onClick = viewModel::clearError) {
                            Text("OK")
                        }
                    }
                }
            }
        }

        if (subTab == 1) {
            item {
                Card(
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Text("1. Choose CEFR Difficulty", style = MaterialTheme.typography.titleMedium)
                        Spacer(Modifier.height(8.dp))
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(CefrLevel.entries) { level ->
                                FilterChip(
                                    selected = selectedCefr == level.code,
                                    onClick = { selectedCefr = level.code },
                                    label = { Text(level.code, fontWeight = FontWeight.Bold) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = BordeauxPrimary,
                                        selectedLabelColor = CreamCard
                                    ),
                                    modifier = Modifier.height(48.dp)
                                )
                            }
                        }

                        Spacer(Modifier.height(14.dp))
                        Text("2. Select Topic", style = MaterialTheme.typography.titleMedium)
                        Spacer(Modifier.height(8.dp))
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            PracticeAndExamCatalog.quizTopics.forEach { topic ->
                                val active = selectedTopic == topic
                                Surface(
                                    onClick = { selectedTopic = topic },
                                    shape = RoundedCornerShape(14.dp),
                                    color = if (active) BordeauxSoftTint else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                                    border = BorderStroke(1.dp, if (active) BordeauxPrimary else MaterialTheme.colorScheme.outline),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 14.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = topic,
                                            style = MaterialTheme.typography.titleSmall,
                                            modifier = Modifier.weight(1f)
                                        )
                                        if (active) {
                                            Icon(Icons.Rounded.CheckCircle, contentDescription = "Selected", tint = BordeauxPrimary)
                                        }
                                    }
                                }
                            }
                        }

                        Spacer(Modifier.height(16.dp))
                        Button(
                            onClick = { viewModel.startCuratedQuiz(selectedTopic, selectedCefr) },
                            colors = ButtonDefaults.buttonColors(containerColor = BordeauxPrimary),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(52.dp)
                                .testTag("start_curated_quiz_button")
                        ) {
                            Text("Start Quick Quiz")
                        }
                        Spacer(Modifier.height(10.dp))
                        OutlinedButton(
                            onClick = { viewModel.startAiQuiz(selectedTopic, selectedCefr) },
                            enabled = !isLoadingQuiz,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(52.dp)
                                .testTag("start_ai_quiz_button")
                        ) {
                            if (isLoadingQuiz) {
                                CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.dp)
                                Spacer(Modifier.width(8.dp))
                                Text("Pip is crafting questions...")
                            } else {
                                Icon(Icons.Rounded.AutoAwesome, contentDescription = null)
                                Spacer(Modifier.width(8.dp))
                                Text("Generate Fresh AI Quiz ($selectedCefr)")
                            }
                        }
                    }
                }
            }
        } else {
            item {
                Text(
                    text = "Master Parisian phonemes with slow audio & AI voice coaching:",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            items(PracticeAndExamCatalog.pronunciationGuides, key = { it.id }) { guide ->
                val progress: PronunciationProgress? = pronProgressList.find { it.guideId == guide.id }
                PronunciationGuideCard(
                    guide = guide,
                    progress = progress,
                    onOpen = { viewModel.openPronunciationGuide(guide) }
                )
            }
        }
    }
}

@Composable
private fun PracticeStudioTabBar(
    subTab: Int,
    onSelect: (Int) -> Unit
) {
    SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
        SegmentedButton(
            selected = subTab == 0,
            onClick = { onSelect(0) },
            shape = SegmentedButtonDefaults.itemShape(0, 3),
            icon = { Icon(Icons.Rounded.ChatBubble, contentDescription = null, modifier = Modifier.size(17.dp)) },
            modifier = Modifier.testTag("practice_tab_pip_chat")
        ) {
            Text("Pip Chat", maxLines = 1)
        }
        SegmentedButton(
            selected = subTab == 1,
            onClick = { onSelect(1) },
            shape = SegmentedButtonDefaults.itemShape(1, 3),
            icon = { Icon(Icons.Rounded.Quiz, contentDescription = null, modifier = Modifier.size(17.dp)) },
            modifier = Modifier.testTag("practice_tab_quizzes")
        ) {
            Text("Quizzes", maxLines = 1)
        }
        SegmentedButton(
            selected = subTab == 2,
            onClick = { onSelect(2) },
            shape = SegmentedButtonDefaults.itemShape(2, 3),
            icon = { Icon(Icons.Rounded.RecordVoiceOver, contentDescription = null, modifier = Modifier.size(17.dp)) },
            modifier = Modifier.testTag("practice_tab_audio")
        ) {
            Text("Audio", maxLines = 1)
        }
    }
}

@Composable
private fun PronunciationGuideCard(
    guide: PronunciationGuide,
    progress: PronunciationProgress?,
    onOpen: () -> Unit
) {
    Card(
        onClick = onOpen,
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, if (progress?.mastered == true) SuccessSage else MaterialTheme.colorScheme.outline),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("pronunciation_card_${guide.id}")
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                color = BordeauxSoftTint,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.size(54.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Rounded.GraphicEq,
                        contentDescription = null,
                        tint = BordeauxPrimary,
                        modifier = Modifier.size(26.dp)
                    )
                }
            }
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(guide.title, style = MaterialTheme.typography.titleMedium)
                Text(
                    text = "${guide.phonemeLabel} • ${guide.cefr}",
                    style = MaterialTheme.typography.bodySmall,
                    color = SageDeep
                )
                if (progress != null && progress.practiceCount > 0) {
                    Text(
                        text = "Best clarity: ${progress.bestScore}% • ${progress.practiceCount} drills",
                        style = MaterialTheme.typography.labelSmall,
                        color = if (progress.mastered) SuccessSage else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            if (progress?.mastered == true) {
                Icon(Icons.Rounded.CheckCircle, contentDescription = "Mastered", tint = SuccessSage)
            }
        }
    }
}

@Composable
private fun PronunciationGuideDetailView(
    guide: PronunciationGuide,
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
    val selectedIdx by viewModel.selectedPronunciationIndex.collectAsStateWithLifecycle()
    val eval by viewModel.pronunciationEval.collectAsStateWithLifecycle()
    val isEvaluating by viewModel.isEvaluatingPronunciation.collectAsStateWithLifecycle()
    val errorMsg by viewModel.errorMessage.collectAsStateWithLifecycle()

    val example = guide.examples.getOrElse(selectedIdx) { guide.examples.first() }

    val permLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            viewModel.checkPronunciationByVoice(guide, example.french)
        }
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
                Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back to guides")
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(guide.title, style = MaterialTheme.typography.headlineSmall, color = BordeauxPrimary)
                Text("${guide.phonemeLabel} • ${guide.cefr}", style = MaterialTheme.typography.bodySmall, color = SageDeep)
            }
            PipMascot(
                size = 64.dp,
                mood = when {
                    isListening -> PipMood.LISTENING
                    isPipSpeaking -> PipMood.SPEAKING
                    eval != null && eval!!.scorePercent >= 80 -> PipMood.CELEBRATING
                    else -> PipMood.IDLE
                },
                equippedHatId = profile.equippedHatId,
                equippedScarfStyle = profile.equippedScarfStyle
            )
        }

        // Articulation & Contrast Guide
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = GoldSoftTint),
            border = BorderStroke(1.dp, GoldTertiary)
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("How to Produce This Sound", style = MaterialTheme.typography.titleMedium, color = Color(0xFF634817))
                Text(guide.mouthTip, style = MaterialTheme.typography.bodyMedium)
                Text("Watch Out: ${guide.contrastHint}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }

        // Selectable Practice Phrases
        Text("Practice Phrases", style = MaterialTheme.typography.titleMedium)
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(guide.examples.indices.toList()) { idx ->
                FilterChip(
                    selected = idx == selectedIdx,
                    onClick = { viewModel.selectPronunciationExample(idx) },
                    label = { Text("Phrase ${idx + 1}") },
                    modifier = Modifier.height(48.dp)
                )
            }
        }

        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.5.dp, BordeauxPrimary.copy(alpha = 0.5f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Text(example.french, style = MaterialTheme.typography.headlineSmall)
                Spacer(Modifier.height(4.dp))
                Text(example.ipa, style = MaterialTheme.typography.bodyMedium, color = SageDeep)
                Spacer(Modifier.height(4.dp))
                Text(example.english, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Spacer(Modifier.height(14.dp))
                AudioPlayButtonRow(
                    frenchText = example.french,
                    onPlayNormal = { onPlayFrench(it, false) },
                    onPlaySlow = { onPlayFrench(it, true) }
                )
                Spacer(Modifier.height(14.dp))
                Button(
                    onClick = {
                        val hasPerm = ContextCompat.checkSelfPermission(
                            context,
                            Manifest.permission.RECORD_AUDIO
                        ) == PackageManager.PERMISSION_GRANTED
                        if (hasPerm) {
                            viewModel.checkPronunciationByVoice(guide, example.french)
                        } else {
                            permLauncher.launch(Manifest.permission.RECORD_AUDIO)
                        }
                    },
                    enabled = !isEvaluating,
                    colors = ButtonDefaults.buttonColors(containerColor = BordeauxPrimary),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .testTag("say_it_aloud_button")
                ) {
                    if (isEvaluating) {
                        CircularProgressIndicator(modifier = Modifier.size(20.dp), color = CreamCard, strokeWidth = 2.dp)
                        Spacer(Modifier.width(8.dp))
                        Text("Pip is evaluating pronunciation...")
                    } else {
                        Icon(Icons.Rounded.Mic, contentDescription = null)
                        Spacer(Modifier.width(8.dp))
                        Text(if (isListening) "Listening in French..." else "Say It Aloud for AI Feedback")
                    }
                }
            }
        }

        val err = errorMsg ?: audioError
        AnimatedVisibility(visible = err != null) {
            Surface(color = MaterialTheme.colorScheme.errorContainer, shape = RoundedCornerShape(14.dp)) {
                Text(
                    text = err.orEmpty(),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onErrorContainer,
                    modifier = Modifier.padding(12.dp)
                )
            }
        }

        AnimatedVisibility(visible = eval != null) {
            eval?.let { result ->
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = SageSoftTint),
                    border = BorderStroke(1.dp, SuccessSage)
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            text = "${result.clarityLabel} • ${result.scorePercent}%",
                            style = MaterialTheme.typography.titleLarge,
                            color = SageDeep
                        )
                        Text(result.feedback, style = MaterialTheme.typography.bodyMedium)
                        Text("Coach Tip: ${result.tip}", style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold)
                    }
                }
            }
        }

        Spacer(Modifier.height(24.dp))
    }
}

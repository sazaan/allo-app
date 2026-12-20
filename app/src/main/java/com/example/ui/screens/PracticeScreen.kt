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
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.ChatBubble
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.EditNote
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.RecordVoiceOver
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilledTonalButton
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
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.CulturalNotesCatalog
import com.example.data.PracticeAndExamCatalog
import com.example.model.CefrLevel
import com.example.model.CulturalNote
import com.example.model.DailyAiQuotaStatus
import com.example.model.LearnerProfile
import com.example.model.PronunciationGuide
import com.example.model.PronunciationProgress
import com.example.ui.components.AudioPlayButtonRow
import com.example.ui.components.ConjugationLabSection
import com.example.ui.components.DictationPracticeSection
import com.example.ui.components.InteractiveAssessmentView
import com.example.ui.components.PipMascot
import com.example.ui.components.PipMood
import com.example.ui.components.ProCrestBadge
import com.example.ui.components.QuotaRemainingPill
import com.example.ui.components.RegionalFrenchVoiceSelector
import com.example.ui.theme.BordeauxDeep
import com.example.ui.theme.BordeauxPrimary
import com.example.ui.theme.BordeauxSoftTint
import com.example.ui.theme.CreamCard
import com.example.ui.theme.GoldSoftTint
import com.example.ui.theme.GoldTertiary
import com.example.ui.theme.SageDeep
import com.example.ui.theme.SageSecondary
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
    frenchLocaleTag: String = "fr-FR",
    onSelectFrenchLocale: (String) -> Unit = {},
    onPlayFrench: (String, Boolean) -> Unit,
    onCaptureFrench: ((String) -> Unit) -> Unit = {},
    isPro: Boolean = true,
    pipChatQuota: DailyAiQuotaStatus? = null,
    aiQuizQuota: DailyAiQuotaStatus? = null,
    onConsumePipChatQuota: () -> Unit = {},
    onConsumeAiQuizQuota: () -> Unit = {},
    onRequirePro: (headline: String, reason: String, featureTag: String) -> Unit = { _, _, _ -> }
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

    var subTab by remember { mutableIntStateOf(0) } // 0 = Chat, 1 = Quiz, 2 = Verbs, 3 = Audio & Dictée, 4 = Culture
    var audioSubMode by remember { mutableIntStateOf(0) } // 0 = Dictée Lab, 1 = Pronunciation
    var selectedTopic by remember { mutableStateOf(PracticeAndExamCatalog.quizTopics.first()) }
    var selectedCefr by remember { mutableStateOf("A2") }
    var selectedCultureCefr by remember(isPro) { mutableStateOf<CefrLevel?>(if (isPro) null else CefrLevel.A1) }
    var selectedCultureCategory by remember { mutableStateOf<String?>(null) }

    if (subTab == 0) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
        ) {
            Column(
                modifier = Modifier.padding(start = 20.dp, top = 14.dp, end = 20.dp, bottom = 10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = "Practice",
                    style = MaterialTheme.typography.headlineLarge,
                    color = BordeauxPrimary
                )
                PracticeStudioTabBar(subTab = subTab, onSelect = { subTab = it })
            }
            PipConversationView(
                viewModel = pipChatViewModel,
                profile = profile,
                isListening = isListening,
                isPipSpeaking = isPipSpeaking,
                partialTranscript = partialTranscript,
                audioError = audioError,
                onPlayFrench = onPlayFrench,
                quotaStatus = pipChatQuota,
                onQuotaConsumed = onConsumePipChatQuota,
                onUpgradeClick = {
                    onRequirePro(
                        "Unlimited Pip Chat",
                        "Free plans include 5 Pip conversation turns per day. Upgrade to Allo Pro for unlimited speaking practice.",
                        "Daily AI Quota"
                    )
                }
            )
        }
        return
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(start = 20.dp, top = 14.dp, end = 20.dp, bottom = 36.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    text = "Practice",
                    style = MaterialTheme.typography.headlineLarge,
                    color = BordeauxPrimary
                )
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
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = CreamCard),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text("Difficulty", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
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
                                        border = FilterChipDefaults.filterChipBorder(
                                            enabled = true,
                                            selected = selectedCefr == level.code,
                                            borderColor = MaterialTheme.colorScheme.outline
                                        ),
                                        modifier = Modifier.height(48.dp)
                                    )
                                }
                            }
                        }

                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text("Topic", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            PracticeAndExamCatalog.quizTopics.chunked(2).forEach { pair ->
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    pair.forEach { topic ->
                                        val active = selectedTopic == topic
                                        Surface(
                                            onClick = { selectedTopic = topic },
                                            shape = RoundedCornerShape(16.dp),
                                            color = if (active) BordeauxSoftTint else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                                            border = if (active) BorderStroke(1.5.dp, BordeauxPrimary) else null,
                                            modifier = Modifier
                                                .weight(1f)
                                                .height(64.dp)
                                        ) {
                                            Row(
                                                modifier = Modifier
                                                    .fillMaxSize()
                                                    .padding(horizontal = 12.dp),
                                                verticalAlignment = Alignment.CenterVertically
                                            ) {
                                                Text(
                                                    text = topic,
                                                    style = MaterialTheme.typography.labelLarge,
                                                    color = if (active) BordeauxPrimary else MaterialTheme.colorScheme.onSurface,
                                                    maxLines = 2,
                                                    modifier = Modifier.weight(1f)
                                                )
                                                if (active) {
                                                    Spacer(Modifier.width(4.dp))
                                                    Icon(
                                                        Icons.Rounded.CheckCircle,
                                                        contentDescription = "Selected",
                                                        tint = BordeauxPrimary,
                                                        modifier = Modifier.size(18.dp)
                                                    )
                                                }
                                            }
                                        }
                                    }
                                    if (pair.size == 1) {
                                        Spacer(Modifier.weight(1f))
                                    }
                                }
                            }
                        }

                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Button(
                                onClick = { viewModel.startCuratedQuiz(selectedTopic, selectedCefr) },
                                colors = ButtonDefaults.buttonColors(containerColor = BordeauxPrimary),
                                shape = RoundedCornerShape(16.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(52.dp)
                                    .testTag("start_curated_quiz_button")
                            ) {
                                Text("Start Quick Quiz")
                            }
                            if (aiQuizQuota != null && !aiQuizQuota.isPro) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.End
                                ) {
                                    QuotaRemainingPill(
                                        status = aiQuizQuota,
                                        onUpgradeClick = {
                                            onRequirePro(
                                                "Unlimited AI Quizzes",
                                                "Free plans include 1 fresh AI-generated quiz per day. Upgrade to Allo Pro for unlimited custom quizzes.",
                                                "Daily AI Quota"
                                            )
                                        },
                                        testTag = "ai_quiz_quota_pill"
                                    )
                                }
                            }
                            FilledTonalButton(
                                onClick = {
                                    if (aiQuizQuota != null && !aiQuizQuota.isAllowed) {
                                        onRequirePro(
                                            "Unlimited AI Quizzes",
                                            "You've used today's free fresh AI quiz. Upgrade to Allo Pro for unlimited quizzes across A1–C2.",
                                            "Daily AI Quota"
                                        )
                                    } else {
                                        onConsumeAiQuizQuota()
                                        viewModel.startAiQuiz(selectedTopic, selectedCefr)
                                    }
                                },
                                enabled = !isLoadingQuiz,
                                shape = RoundedCornerShape(16.dp),
                                colors = ButtonDefaults.filledTonalButtonColors(
                                    containerColor = SageSoftTint,
                                    contentColor = SageDeep
                                ),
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
                                    Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                                    Spacer(Modifier.width(8.dp))
                                    Text("Generate Fresh AI Quiz ($selectedCefr)")
                                }
                            }
                        }
                    }
                }
            }
        } else if (subTab == 2) {
            item {
                ConjugationLabSection(
                    isPro = isPro,
                    onRequirePro = { tense ->
                        val label = tense?.label ?: "All Tenses Mix"
                        onRequirePro(
                            "Unlock $label & All 6 Tenses",
                            "Free plans include Présent tense drills. Upgrade to Allo Pro to master all 20 verbs × 6 tenses including Conditionnel & Subjonctif.",
                            "Conjugation Lab Pro"
                        )
                    },
                    onPlayFrench = onPlayFrench,
                    onLogMistake = { cefr, sourceTitle, prompt, correctAnswer, explanation ->
                        viewModel.logStudyMistake(cefr, sourceTitle, prompt, correctAnswer, explanation)
                    },
                    onDrillCompleted = { title, cefr, scorePercent ->
                        viewModel.recordPracticeLabRound(
                            title = title,
                            sectionCode = "VERB_LAB",
                            cefr = cefr,
                            scorePercent = scorePercent,
                            xp = 25,
                            plumes = if (scorePercent >= 75) 12 else 6
                        )
                    }
                )
            }
        } else if (subTab == 3) {
            item {
                SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                    SegmentedButton(
                        selected = audioSubMode == 0,
                        onClick = { audioSubMode = 0 },
                        shape = SegmentedButtonDefaults.itemShape(0, 2),
                        modifier = Modifier.testTag("audio_mode_dictee")
                    ) { Text("La Dictée") }
                    SegmentedButton(
                        selected = audioSubMode == 1,
                        onClick = { audioSubMode = 1 },
                        shape = SegmentedButtonDefaults.itemShape(1, 2),
                        modifier = Modifier.testTag("audio_mode_pronunciation")
                    ) { Text("Pronunciation") }
                }
            }

            if (audioSubMode == 0) {
                item {
                    DictationPracticeSection(
                        isPro = isPro,
                        onRequirePro = { level ->
                            val lbl = level?.code ?: "A1–C2"
                            onRequirePro(
                                "Unlock $lbl Dictées",
                                "Free plans include A1 dictation practice (4 sentences). Upgrade to Allo Pro for all 24 A1–C2 dictations.",
                                "La Dictée Pro"
                            )
                        },
                        currentLocaleTag = frenchLocaleTag,
                        onSelectLocale = onSelectFrenchLocale,
                        onPlayFrench = onPlayFrench,
                        onLogMistake = { cefr, sourceTitle, prompt, correctAnswer, explanation ->
                            viewModel.logStudyMistake(cefr, sourceTitle, prompt, correctAnswer, explanation)
                        },
                        onRoundCompleted = { title, cefr, avgScore ->
                            viewModel.recordPracticeLabRound(
                                title = title,
                                sectionCode = "DICTEE",
                                cefr = cefr,
                                scorePercent = avgScore,
                                xp = 30,
                                plumes = if (avgScore >= 80) 15 else 7
                            )
                        }
                    )
                }
            } else {
                item {
                    RegionalFrenchVoiceSelector(
                        currentLocaleTag = frenchLocaleTag,
                        onSelectLocale = onSelectFrenchLocale
                    )
                }
                item {
                    Text(
                        text = "French sounds with slow playback & voice coaching",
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
        } else {
            val filteredNotes = CulturalNotesCatalog.notesFiltered(
                cefr = selectedCultureCefr,
                category = selectedCultureCategory
            )
            item {
                Card(
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = CreamCard),
                    border = BorderStroke(1.dp, SageSecondary.copy(alpha = 0.55f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Public,
                                contentDescription = null,
                                tint = SageDeep,
                                modifier = Modifier.size(20.dp)
                            )
                            Text(
                                text = "Francophone Cultural Notes",
                                style = MaterialTheme.typography.titleMedium,
                                color = BordeauxPrimary
                            )
                        }
                        Text(
                            text = "Master social codes, dining etiquette, civic traditions, and Francophone differences across France, Québec, Belgium, Switzerland, and Africa (A1–C2).",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        item {
                            FilterChip(
                                selected = isPro && selectedCultureCefr == null,
                                onClick = {
                                    if (isPro) selectedCultureCefr = null
                                    else onRequirePro(
                                        "Unlock All 26 Cultural Notes",
                                        "Free plans include A1 Francophone cultural notes. Upgrade to Allo Pro for all 26 A1–C2 notes.",
                                        "Cultural Notes Pro"
                                    )
                                },
                                label = { Text("All Levels", fontWeight = FontWeight.SemiBold) },
                                leadingIcon = if (!isPro) {
                                    { Icon(Icons.Rounded.Lock, contentDescription = "Pro cultural notes", modifier = Modifier.size(14.dp)) }
                                } else null,
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = BordeauxPrimary,
                                    selectedLabelColor = CreamCard
                                ),
                                modifier = Modifier.height(48.dp)
                            )
                        }
                        items(CefrLevel.entries) { level ->
                            val allowed = isPro || level == CefrLevel.A1
                            FilterChip(
                                selected = selectedCultureCefr == level,
                                onClick = {
                                    if (allowed) {
                                        selectedCultureCefr = if (isPro && selectedCultureCefr == level) null else level
                                    } else {
                                        onRequirePro(
                                            "Unlock ${level.code} Cultural Notes",
                                            "Upgrade to Allo Pro to explore Francophone cultural codes across all A1–C2 levels.",
                                            "Cultural Notes ${level.code}"
                                        )
                                    }
                                },
                                label = { Text(level.code, fontWeight = FontWeight.Bold) },
                                leadingIcon = if (!allowed) {
                                    { Icon(Icons.Rounded.Lock, contentDescription = "Pro level", modifier = Modifier.size(14.dp)) }
                                } else null,
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = BordeauxPrimary,
                                    selectedLabelColor = CreamCard
                                ),
                                modifier = Modifier.height(48.dp)
                            )
                        }
                    }
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        item {
                            FilterChip(
                                selected = selectedCultureCategory == null,
                                onClick = { selectedCultureCategory = null },
                                label = { Text("All Topics") },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = SageDeep,
                                    selectedLabelColor = CreamCard
                                ),
                                modifier = Modifier.height(48.dp)
                            )
                        }
                        items(CulturalNotesCatalog.categories) { cat ->
                            FilterChip(
                                selected = selectedCultureCategory == cat,
                                onClick = { selectedCultureCategory = if (selectedCultureCategory == cat) null else cat },
                                label = { Text(cat) },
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
            items(filteredNotes, key = { it.id }) { note ->
                CulturalNoteCard(
                    note = note,
                    onPlayFrench = onPlayFrench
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
    val tabs = listOf(
        Triple(0, "Chat", Icons.Rounded.ChatBubble) to "practice_tab_pip_chat",
        Triple(1, "Quiz", Icons.Rounded.Quiz) to "practice_tab_quizzes",
        Triple(2, "Verbs", Icons.Rounded.EditNote) to "practice_tab_verbs",
        Triple(3, "Audio & Dictée", Icons.Rounded.RecordVoiceOver) to "practice_tab_audio",
        Triple(4, "Culture", Icons.Rounded.Public) to "practice_tab_culture"
    )
    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        items(tabs, key = { it.first.first }) { (spec, tag) ->
            val (idx, label, icon) = spec
            val selected = subTab == idx
            FilterChip(
                selected = selected,
                onClick = { onSelect(idx) },
                label = { Text(label, fontWeight = FontWeight.SemiBold) },
                leadingIcon = {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = BordeauxPrimary,
                    selectedLabelColor = CreamCard,
                    selectedLeadingIconColor = CreamCard
                ),
                border = FilterChipDefaults.filterChipBorder(
                    enabled = true,
                    selected = selected,
                    borderColor = MaterialTheme.colorScheme.outline
                ),
                modifier = Modifier
                    .height(48.dp)
                    .testTag(tag)
            )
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
        colors = CardDefaults.cardColors(containerColor = CreamCard),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        border = BorderStroke(1.dp, if (progress?.mastered == true) SuccessSage.copy(alpha = 0.6f) else MaterialTheme.colorScheme.outline),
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
                modifier = Modifier.size(48.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Rounded.GraphicEq,
                        contentDescription = null,
                        tint = BordeauxPrimary,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }
            Spacer(Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(guide.title, style = MaterialTheme.typography.titleMedium)
                Text(
                    text = "${guide.phonemeLabel} • ${guide.cefr}",
                    style = MaterialTheme.typography.bodySmall,
                    color = SageDeep
                )
                if (progress != null && progress.practiceCount > 0) {
                    Text(
                        text = "Best clarity: ${progress.bestScore}%",
                        style = MaterialTheme.typography.labelSmall,
                        color = if (progress.mastered) SuccessSage else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            Icon(
                imageVector = if (progress?.mastered == true) Icons.Rounded.CheckCircle else Icons.AutoMirrored.Rounded.KeyboardArrowRight,
                contentDescription = if (progress?.mastered == true) "Mastered" else "Open guide",
                tint = if (progress?.mastered == true) SuccessSage else MaterialTheme.colorScheme.onSurfaceVariant
            )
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
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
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
                size = 58.dp,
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

        Surface(
            shape = RoundedCornerShape(18.dp),
            color = GoldSoftTint,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text("Mouth Position", style = MaterialTheme.typography.titleSmall, color = Color(0xFF634817))
                Text(guide.mouthTip, style = MaterialTheme.typography.bodyMedium)
                Text("Contrast: ${guide.contrastHint}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }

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
            colors = CardDefaults.cardColors(containerColor = CreamCard),
            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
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
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .testTag("say_it_aloud_button")
                ) {
                    if (isEvaluating) {
                        CircularProgressIndicator(modifier = Modifier.size(20.dp), color = CreamCard, strokeWidth = 2.dp)
                        Spacer(Modifier.width(8.dp))
                        Text("Pip is evaluating...")
                    } else {
                        Icon(Icons.Rounded.Mic, contentDescription = null)
                        Spacer(Modifier.width(8.dp))
                        Text(if (isListening) "Listening..." else "Say It Aloud")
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
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = SageSoftTint,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            text = "${result.clarityLabel} • ${result.scorePercent}%",
                            style = MaterialTheme.typography.titleMedium,
                            color = SageDeep
                        )
                        Text(result.feedback, style = MaterialTheme.typography.bodyMedium)
                        Text("Tip: ${result.tip}", style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold)
                    }
                }
            }
        }

        Spacer(Modifier.height(20.dp))
    }
}

@Composable
private fun CulturalNoteCard(
    note: CulturalNote,
    onPlayFrench: (String, Boolean) -> Unit
) {
    var expanded by remember(note.id) { mutableStateOf(false) }

    Card(
        onClick = { expanded = !expanded },
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = CreamCard),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("cultural_note_card_${note.id}")
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Surface(color = BordeauxSoftTint, shape = RoundedCornerShape(50)) {
                        Text(
                            text = note.cefr.code,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = BordeauxDeep,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                    Surface(color = SageSoftTint, shape = RoundedCornerShape(50)) {
                        Text(
                            text = note.region,
                            style = MaterialTheme.typography.labelSmall,
                            color = SageDeep,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                }
                Icon(
                    imageVector = if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                    contentDescription = if (expanded) "Collapse note" else "Expand note",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Text(
                text = note.title,
                style = MaterialTheme.typography.titleMedium,
                color = BordeauxPrimary
            )
            Text(
                text = note.summary,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )

            AnimatedVisibility(visible = expanded) {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = GoldSoftTint,
                        border = BorderStroke(1.dp, GoldTertiary.copy(alpha = 0.7f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = note.etiquetteTip,
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFF634817),
                            modifier = Modifier.padding(12.dp)
                        )
                    }

                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = BordeauxSoftTint.copy(alpha = 0.5f),
                        border = BorderStroke(1.dp, BordeauxPrimary.copy(alpha = 0.25f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = "« ${note.frenchPhrase} »",
                                style = MaterialTheme.typography.titleSmall,
                                color = BordeauxPrimary
                            )
                            Text(
                                text = note.ipa,
                                style = MaterialTheme.typography.labelSmall,
                                color = SageDeep
                            )
                            Text(
                                text = note.englishMeaning,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            AudioPlayButtonRow(
                                frenchText = note.frenchPhrase,
                                onPlayNormal = { onPlayFrench(note.frenchPhrase, false) },
                                onPlaySlow = { onPlayFrench(note.frenchPhrase, true) }
                            )
                        }
                    }
                }
            }
        }
    }
}

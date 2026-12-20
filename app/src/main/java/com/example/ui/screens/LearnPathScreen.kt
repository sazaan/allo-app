package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.BookmarkAdd
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.FastForward
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Psychology
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.CulturalNotesCatalog
import com.example.data.FrenchCurriculumCatalog
import com.example.data.LessonTeachingEngine
import com.example.data.MistakeBookEngine
import com.example.data.SpacedRepetitionEngine
import com.example.model.CefrLevel
import com.example.model.CurriculumLesson
import com.example.model.CurriculumUnit
import com.example.model.DailyLog
import com.example.model.ExamAttempt
import com.example.model.LearnerProfile
import com.example.model.SavedPhrase
import com.example.ui.components.GamificationTopBar
import com.example.ui.components.InteractiveAssessmentView
import com.example.ui.components.LessonClassroomView
import com.example.ui.components.MistakesReviewView
import com.example.ui.components.PipMascot
import com.example.ui.components.PipMood
import com.example.ui.components.ProCrestBadge
import com.example.ui.components.SpacedRepetitionReviewView
import com.example.ui.components.TactileButton3D
import com.example.ui.theme.BordeauxDeep
import com.example.ui.theme.BordeauxPrimary
import com.example.ui.theme.BordeauxSoftTint
import com.example.ui.theme.CreamCard
import com.example.ui.theme.GoldCrest
import com.example.ui.theme.GoldSoftTint
import com.example.ui.theme.GoldTertiary
import com.example.ui.theme.SageDeep
import com.example.ui.theme.SageSecondary
import com.example.ui.theme.SageSoftTint
import com.example.ui.theme.SuccessSage
import com.example.ui.viewmodel.ActiveLearningSession
import com.example.ui.viewmodel.AlloMainViewModel

@Composable
fun LearnPathScreen(
    viewModel: AlloMainViewModel,
    profile: LearnerProfile,
    todayLog: DailyLog?,
    savedPhrases: List<SavedPhrase>,
    examAttempts: List<ExamAttempt>,
    isPipSpeaking: Boolean,
    isListening: Boolean = false,
    partialTranscript: String = "",
    onPlayFrench: (String, Boolean) -> Unit,
    onCaptureFrench: ((String) -> Unit) -> Unit = {},
    isPro: Boolean = true,
    onRequirePro: (headline: String, reason: String, featureTag: String) -> Unit = { _, _, _ -> }
) {
    val selectedCefr by viewModel.selectedCefr.collectAsStateWithLifecycle()
    val learningSession by viewModel.learningSession.collectAsStateWithLifecycle()
    val isGeneratingAi by viewModel.isGeneratingAiQuestions.collectAsStateWithLifecycle()
    val srsOverrides by viewModel.srsLocalOverrides.collectAsStateWithLifecycle()

    when (val session = learningSession) {
        is ActiveLearningSession.LessonStudy -> {
            LessonClassroomView(
                unit = session.unit,
                lesson = session.lesson,
                stepIndex = session.cardIndex,
                profile = profile,
                isPipSpeaking = isPipSpeaking,
                isListening = isListening,
                partialTranscript = partialTranscript,
                onPlayFrench = onPlayFrench,
                onCaptureFrench = onCaptureFrench,
                onPrev = viewModel::prevStudyCard,
                onNextOrStartTest = viewModel::nextStudyCard,
                onSkipToTest = { viewModel.startLessonTest(session.unit, session.lesson) },
                onBack = viewModel::closeLearningSession
            )
            return
        }

        is ActiveLearningSession.Assessment -> {
            InteractiveAssessmentView(
                title = session.title,
                questions = session.questions,
                currentIndex = session.currentIndex,
                selectedOptionIndex = session.selectedOptionIndex,
                answerChecked = session.answerChecked,
                correctCount = session.correctCount,
                comboStreak = session.comboStreak,
                completed = session.completed,
                passThresholdPercent = 80,
                earnedXp = session.earnedXp,
                earnedPlumes = session.earnedPlumes,
                equippedHatId = profile.equippedHatId,
                equippedScarfStyle = profile.equippedScarfStyle,
                isPipSpeaking = isPipSpeaking,
                isListening = isListening,
                partialTranscript = partialTranscript,
                onSelectOption = viewModel::selectAssessmentOption,
                onCheckAnswer = viewModel::checkAssessmentAnswer,
                onSubmitInteractive = viewModel::submitInteractiveAnswer,
                onNext = viewModel::advanceAssessment,
                onRetry = viewModel::retryActiveAssessment,
                onClose = viewModel::closeLearningSession,
                onPlayAudio = onPlayFrench,
                onCaptureSpeech = onCaptureFrench
            )
            return
        }

        is ActiveLearningSession.SpacedRepetitionReview -> {
            SpacedRepetitionReviewView(
                cards = session.cards,
                currentIndex = session.currentIndex,
                revealed = session.revealed,
                reviewedCount = session.reviewedCount,
                completed = session.completed,
                earnedXp = session.earnedXp,
                earnedPlumes = session.earnedPlumes,
                equippedHatId = profile.equippedHatId,
                equippedScarfStyle = profile.equippedScarfStyle,
                isPipSpeaking = isPipSpeaking,
                onReveal = viewModel::revealSrsCard,
                onRate = viewModel::rateSrsCard,
                onPlayAudio = onPlayFrench,
                onClose = viewModel::closeLearningSession
            )
            return
        }

        is ActiveLearningSession.MistakesReview -> {
            MistakesReviewView(
                entries = session.entries,
                onPlayFrench = onPlayFrench,
                onMarkMastered = viewModel::markMistakeMastered,
                onClose = viewModel::closeLearningSession
            )
            return
        }

        ActiveLearningSession.None -> Unit
    }

    val totalLessons = FrenchCurriculumCatalog.totalLessonsCount
    val masteredCount = profile.completedLessonIds.count { id ->
        FrenchCurriculumCatalog.allUnits.any { u -> u.lessons.any { it.id == id } }
    }
    val dueSrsCount = remember(profile.completedLessonIds, savedPhrases, examAttempts, srsOverrides) {
        val stateMap = SpacedRepetitionEngine.extractStateMap(examAttempts) + srsOverrides
        SpacedRepetitionEngine.buildDueQueue(
            profile = profile,
            savedPhrases = savedPhrases,
            stateMap = stateMap,
            maxCards = 30,
            includeUpcomingIfEmpty = false
        ).size
    }
    val mistakeCount = remember(examAttempts) {
        MistakeBookEngine.extractMistakes(examAttempts).size
    }
    val visibleLevels = if (selectedCefr == null) CefrLevel.entries else listOf(selectedCefr!!)

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(start = 20.dp, top = 14.dp, end = 20.dp, bottom = 36.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        item {
            GamificationTopBar(
                profile = profile,
                todayXp = todayLog?.xpEarned ?: 0L
            )
        }

        // Focused Hero Card: Pip + Next Lesson + Quiet Proverb Row
        item {
            val nextRecommended = remember(
                profile.completedLessonIds,
                profile.unlockedCefrLevels,
                profile.passedUnitRevisionIds
            ) {
                FrenchCurriculumCatalog.allUnits.firstNotNullOfOrNull { unit ->
                    unit.lessons.firstOrNull { lesson ->
                        FrenchCurriculumCatalog.isLessonUnlocked(lesson, unit, profile) &&
                            lesson.id !in profile.completedLessonIds
                    }?.let { unit to it }
                }
            }
            PipHeroCard(
                profile = profile,
                isPipSpeaking = isPipSpeaking,
                nextRecommended = nextRecommended,
                onContinueNext = { pair ->
                    if (!isPro && pair.first.cefr != CefrLevel.A1) {
                        onRequirePro(
                            "Unlock ${pair.first.cefr.code} Courses",
                            "Free plans include the complete A1 foundation. Upgrade to Allo Pro to unlock A2–C2 lessons, teaching guides, and unit trophies.",
                            "CEFR ${pair.first.cefr.code}"
                        )
                    } else {
                        viewModel.startLesson(pair.first, pair.second)
                    }
                },
                onPlayFrench = onPlayFrench,
                onSavePhrase = {
                    viewModel.saveWordOfDay(
                        sourceText = "Take your time, step by step!",
                        frenchText = "Petit à petit, l'oiseau fait son nid.",
                        ipaText = "/pə.ti.t‿a pə.ti lwazo fɛ sɔ̃ ni/",
                        note = "French proverb: 'Little by little, the bird builds its nest.'"
                    )
                }
            )
        }

        // Lightweight Spaced-Repetition Strip
        item {
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = SageSoftTint.copy(alpha = 0.65f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Psychology,
                        contentDescription = null,
                        tint = SageDeep,
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(Modifier.width(10.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (dueSrsCount > 0) "Memory Review • $dueSrsCount due" else "Memory Review",
                            style = MaterialTheme.typography.titleSmall,
                            color = SageDeep
                        )
                        Text(
                            text = "Spaced repetition for past lessons",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    FilledTonalButton(
                        onClick = { viewModel.startSpacedRepetitionReview(profile) },
                        colors = ButtonDefaults.filledTonalButtonColors(
                            containerColor = CreamCard,
                            contentColor = SageDeep
                        ),
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("start_srs_review_button")
                    ) {
                        Text(if (dueSrsCount > 0) "Review" else "Drill")
                    }
                }
            }
        }

        // Auto-Collected Mistakes Notebook Strip
        item {
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = if (mistakeCount > 0) BordeauxSoftTint.copy(alpha = 0.6f) else GoldSoftTint.copy(alpha = 0.55f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Quiz,
                        contentDescription = null,
                        tint = if (mistakeCount > 0) BordeauxPrimary else Color(0xFF634817),
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(Modifier.width(10.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (mistakeCount > 0) "Mistakes Notebook • $mistakeCount to clear" else "Mistakes Notebook",
                            style = MaterialTheme.typography.titleSmall,
                            color = if (mistakeCount > 0) BordeauxPrimary else Color(0xFF634817)
                        )
                        Text(
                            text = if (mistakeCount > 0) "Auto-collected from quizzes, dictée & exams" else "Missed questions appear here automatically",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    FilledTonalButton(
                        onClick = { viewModel.startMistakesReview() },
                        colors = ButtonDefaults.filledTonalButtonColors(
                            containerColor = CreamCard,
                            contentColor = BordeauxPrimary
                        ),
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("start_mistakes_review_button")
                    ) {
                        Text(if (mistakeCount > 0) "Fix ($mistakeCount)" else "Open")
                    }
                }
            }
        }

        // Clean CEFR A1-C1 Filter Strip
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Course Path",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = "$masteredCount / $totalLessons lessons",
                        style = MaterialTheme.typography.labelLarge,
                        color = BordeauxPrimary
                    )
                }

                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    item {
                        FilterChip(
                            selected = selectedCefr == null,
                            onClick = { viewModel.selectCefrLevel(null) },
                            label = { Text("All", fontWeight = FontWeight.SemiBold) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = BordeauxPrimary,
                                selectedLabelColor = CreamCard
                            ),
                            border = FilterChipDefaults.filterChipBorder(
                                enabled = true,
                                selected = selectedCefr == null,
                                borderColor = MaterialTheme.colorScheme.outline
                            ),
                            modifier = Modifier
                                .height(48.dp)
                                .testTag("cefr_chip_ALL")
                        )
                    }
                    items(CefrLevel.entries) { level ->
                        val isSelected = level == selectedCefr
                        val unlocked = (isPro || level == CefrLevel.A1) && (
                            level == CefrLevel.A1 ||
                                level.code in profile.unlockedCefrLevels ||
                                FrenchCurriculumCatalog.unitsForLevel(level).any {
                                    FrenchCurriculumCatalog.isUnitUnlocked(it, profile)
                                }
                            )
                        FilterChip(
                            selected = isSelected,
                            onClick = { viewModel.selectCefrLevel(level) },
                            label = { Text(level.code, fontWeight = FontWeight.SemiBold) },
                            leadingIcon = if (!unlocked) {
                                {
                                    Icon(
                                        Icons.Rounded.Lock,
                                        contentDescription = "Locked",
                                        modifier = Modifier.size(15.dp)
                                    )
                                }
                            } else null,
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = BordeauxPrimary,
                                selectedLabelColor = CreamCard
                            ),
                            border = FilterChipDefaults.filterChipBorder(
                                enabled = true,
                                selected = isSelected,
                                borderColor = MaterialTheme.colorScheme.outline
                            ),
                            modifier = Modifier
                                .height(48.dp)
                                .testTag("cefr_chip_${level.code}")
                        )
                    }
                }

                Text(
                    text = selectedCefr?.let { "${it.label} (${it.nclcRange}) • ${it.subtitle}" }
                        ?: "CEFR A1 to C2 (NCLC 1–12) • Learn rules first, then test.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // Visible CEFR Level Sections + Airy Unit Banners & Open Stepping-Stone Paths
        visibleLevels.forEach { level ->
            val levelUnits = FrenchCurriculumCatalog.unitsForLevel(level)
            val tierLocked = !isPro && level != CefrLevel.A1
            val levelUnlocked = !tierLocked && (
                level == CefrLevel.A1 ||
                    (level.code in profile.unlockedCefrLevels) ||
                    levelUnits.any { FrenchCurriculumCatalog.isUnitUnlocked(it, profile) }
                )
            val levelLessonsCount = levelUnits.sumOf { it.lessons.size }
            val levelCompletedCount = levelUnits.sumOf { u ->
                u.lessons.count { it.id in profile.completedLessonIds }
            }

            item(key = "header_${level.code}") {
                CefrLevelHeaderSection(
                    level = level,
                    unlocked = levelUnlocked,
                    tierLocked = tierLocked,
                    completedLessons = levelCompletedCount,
                    totalLessons = levelLessonsCount,
                    onJumpAhead = {
                        if (tierLocked) {
                            onRequirePro(
                                "Unlock ${level.code} • ${level.nclcRange}",
                                "Your Free plan includes every A1 lesson. Upgrade to Allo Pro to unlock all A2–C2 levels (26 units / 123 lessons).",
                                "CEFR ${level.code}"
                            )
                        } else {
                            viewModel.startPlacementJumpTest(level)
                        }
                    }
                )
            }

            items(levelUnits, key = { it.id }) { unit ->
                UnitPathSection(
                    unit = unit,
                    profile = profile,
                    tierLocked = tierLocked,
                    isGeneratingAi = isGeneratingAi,
                    onStartLesson = { lesson ->
                        if (tierLocked) {
                            onRequirePro(
                                "Unlock ${unit.cefr.code} • ${unit.title}",
                                "Upgrade to Allo Pro with eSewa or Khalti to study A2–C2 lessons, grammar guides, and full unit revisions.",
                                "Allo Pro Curriculum"
                            )
                        } else {
                            viewModel.startLesson(unit, lesson)
                        }
                    },
                    onStartUnitRevision = { useAi ->
                        if (tierLocked) {
                            onRequirePro(
                                "Unlock ${unit.cefr.code} Revisions",
                                "Upgrade to Allo Pro to take A2–C2 unit revision exams and unlock trophies.",
                                "CEFR ${unit.cefr.code}"
                            )
                        } else {
                            viewModel.startUnitRevisionTest(unit, useAi)
                        }
                    },
                    onPlayFrench = onPlayFrench
                )
            }
        }

        item { Spacer(Modifier.height(12.dp)) }
    }
}

@Composable
private fun CefrLevelHeaderSection(
    level: CefrLevel,
    unlocked: Boolean,
    tierLocked: Boolean = false,
    completedLessons: Int,
    totalLessons: Int,
    onJumpAhead: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = if (unlocked) BordeauxSoftTint.copy(alpha = 0.45f) else GoldSoftTint.copy(alpha = 0.7f),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = level.label,
                            style = MaterialTheme.typography.titleMedium,
                            color = if (unlocked) BordeauxPrimary else Color(0xFF634817)
                        )
                        if (tierLocked) {
                            ProCrestBadge(label = "PRO")
                        }
                    }
                    Text(
                        text = "${level.nclcRange} • ${level.certificationFocus}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Spacer(Modifier.width(8.dp))
                Text(
                    text = "$completedLessons/$totalLessons",
                    style = MaterialTheme.typography.labelLarge,
                    color = if (unlocked) BordeauxPrimary else Color(0xFF634817)
                )
            }

            if (!unlocked) {
                Spacer(Modifier.height(10.dp))
                OutlinedButton(
                    onClick = onJumpAhead,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("jump_ahead_button_${level.code}")
                ) {
                    Icon(
                        imageVector = if (tierLocked) Icons.Rounded.Lock else Icons.Rounded.FastForward,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(Modifier.width(6.dp))
                    Text(if (tierLocked) "Unlock ${level.code} with Allo Pro" else "Test Out to Unlock ${level.code}")
                }
            }
        }
    }
}

@Composable
private fun PipHeroCard(
    profile: LearnerProfile,
    isPipSpeaking: Boolean,
    nextRecommended: Pair<CurriculumUnit, CurriculumLesson>?,
    onContinueNext: (Pair<CurriculumUnit, CurriculumLesson>) -> Unit,
    onPlayFrench: (String, Boolean) -> Unit,
    onSavePhrase: () -> Unit
) {
    val proverb = "Petit à petit, l'oiseau fait son nid."
    Card(
        shape = RoundedCornerShape(26.dp),
        colors = CardDefaults.cardColors(containerColor = CreamCard),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(
                        listOf(BordeauxSoftTint.copy(alpha = 0.28f), CreamCard)
                    )
                )
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                PipMascot(
                    size = 84.dp,
                    mood = if (isPipSpeaking) PipMood.SPEAKING else PipMood.IDLE,
                    equippedHatId = profile.equippedHatId,
                    equippedScarfStyle = profile.equippedScarfStyle
                )
                Spacer(Modifier.width(14.dp))
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "Bonjour, ${profile.displayName.substringBefore(' ')} !",
                        style = MaterialTheme.typography.headlineMedium,
                        color = BordeauxPrimary
                    )
                    Text(
                        text = nextRecommended?.let { (_, lesson) ->
                            "Up next: ${lesson.cefr.code} • ${lesson.title}"
                        } ?: "Every A1–C2 lesson unlocked—pick any topic below!",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Quiet Proverb Strip with Clean Audio & Bookmark Icon Targets
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(start = 12.dp, end = 4.dp, top = 4.dp, bottom = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "« $proverb »",
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.weight(1f)
                    )
                    IconButton(onClick = { onPlayFrench(proverb, false) }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                            contentDescription = "Hear proverb",
                            tint = BordeauxPrimary,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    IconButton(onClick = onSavePhrase) {
                        Icon(
                            imageVector = Icons.Rounded.BookmarkAdd,
                            contentDescription = "Save proverb to phrasebook",
                            tint = SageDeep,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }

            if (nextRecommended != null) {
                TactileButton3D(
                    onClick = { onContinueNext(nextRecommended) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("hero_continue_next_button")
                ) {
                    Icon(Icons.Rounded.PlayArrow, contentDescription = null, modifier = Modifier.size(20.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(
                        text = "Start ${nextRecommended.second.title}",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1
                    )
                }
            }
        }
    }
}

@Composable
private fun UnitPathSection(
    unit: CurriculumUnit,
    profile: LearnerProfile,
    tierLocked: Boolean = false,
    isGeneratingAi: Boolean,
    onStartLesson: (CurriculumLesson) -> Unit,
    onStartUnitRevision: (Boolean) -> Unit,
    onPlayFrench: (String, Boolean) -> Unit
) {
    val unitUnlocked = !tierLocked && FrenchCurriculumCatalog.isUnitUnlocked(unit, profile)
    val revisionUnlocked = FrenchCurriculumCatalog.isUnitRevisionUnlocked(unit, profile)
    val revisionPassed = unit.id in profile.passedUnitRevisionIds
    val completedCount = unit.lessons.count { it.id in profile.completedLessonIds }
    val totalSteps = unit.lessons.size + 1
    val completedSteps = completedCount + if (revisionPassed) 1 else 0
    val haptic = LocalHapticFeedback.current
    var showUnitNotes by remember(unit.id) { mutableStateOf(false) }

    val activeLessonId = unit.lessons.firstOrNull { lesson ->
        FrenchCurriculumCatalog.isLessonUnlocked(lesson, unit, profile) &&
            lesson.id !in profile.completedLessonIds
    }?.id

    val isDefaultExpanded = activeLessonId != null ||
        (revisionUnlocked && !revisionPassed) ||
        (unitUnlocked && completedCount == 0 && unit.orderInLevel == 1) ||
        (unit.id == "a1_u1" && profile.completedLessonIds.isEmpty())
    var pathExpanded by remember(unit.id, activeLessonId, revisionUnlocked, revisionPassed) {
        mutableStateOf(isDefaultExpanded)
    }

    val bounceTransition = rememberInfiniteTransition(label = "startBadgeBounce")
    val bounceOffset by bounceTransition.animateFloat(
        initialValue = -4f,
        targetValue = 2f,
        animationSpec = infiniteRepeatable(animation = tween(750), repeatMode = RepeatMode.Reverse),
        label = "bounceY"
    )

    val curveOffsets = listOf(0.dp, (-54).dp, 0.dp, 54.dp)
    val trailColor = if (unitUnlocked) BordeauxPrimary.copy(alpha = 0.28f) else MaterialTheme.colorScheme.outline

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Editorial Unit Banner Header Card
        Card(
            onClick = { pathExpanded = !pathExpanded },
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = CreamCard),
            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
            border = BorderStroke(
                width = 1.dp,
                color = if (revisionPassed) SuccessSage.copy(alpha = 0.6f) else MaterialTheme.colorScheme.outline
            ),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("unit_banner_${unit.id}")
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = unit.title,
                            style = MaterialTheme.typography.titleLarge,
                            color = if (unitUnlocked) BordeauxPrimary else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(Modifier.height(2.dp))
                        Text(
                            text = unit.description,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Spacer(Modifier.width(8.dp))
                    FilledTonalButton(
                        onClick = { showUnitNotes = !showUnitNotes },
                        colors = ButtonDefaults.filledTonalButtonColors(
                            containerColor = if (showUnitNotes) BordeauxSoftTint else SageSoftTint,
                            contentColor = if (showUnitNotes) BordeauxPrimary else SageDeep
                        ),
                        contentPadding = PaddingValues(horizontal = 12.dp),
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("unit_notes_toggle_${unit.id}")
                    ) {
                        Icon(Icons.AutoMirrored.Rounded.MenuBook, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Guide", style = MaterialTheme.typography.labelLarge)
                        Icon(
                            imageVector = if (showUnitNotes) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }

                Spacer(Modifier.height(10.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    LinearProgressIndicator(
                        progress = { completedSteps.toFloat() / totalSteps.toFloat() },
                        modifier = Modifier
                            .weight(1f)
                            .height(6.dp)
                            .clip(RoundedCornerShape(50)),
                        color = if (revisionPassed) SuccessSage else BordeauxPrimary,
                        trackColor = MaterialTheme.colorScheme.surfaceVariant
                    )
                    Text(
                        text = "$completedSteps/$totalSteps",
                        style = MaterialTheme.typography.labelMedium,
                        color = if (revisionPassed) SageDeep else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Icon(
                        imageVector = if (pathExpanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                        contentDescription = if (pathExpanded) "Collapse unit lessons" else "Expand unit lessons",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(18.dp)
                    )
                }

                AnimatedVisibility(visible = showUnitNotes) {
                    val unitCulture = remember(unit.id) { CulturalNotesCatalog.noteForUnit(unit.id) }
                    Column(
                        modifier = Modifier.padding(top = 12.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        HorizontalDivider(color = MaterialTheme.colorScheme.outline)
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = SageSoftTint.copy(alpha = 0.65f),
                            border = BorderStroke(1.dp, SageSecondary.copy(alpha = 0.45f)),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("unit_cultural_spotlight_${unit.id}")
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Public,
                                        contentDescription = null,
                                        tint = SageDeep,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Text(
                                        text = "Cultural Spotlight • ${unitCulture.region}",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = SageDeep
                                    )
                                }
                                Text(
                                    text = unitCulture.title,
                                    style = MaterialTheme.typography.titleSmall,
                                    color = BordeauxPrimary
                                )
                                Text(
                                    text = unitCulture.summary,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = unitCulture.etiquetteTip,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = Color(0xFF634817)
                                )
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = "« ${unitCulture.frenchPhrase} »",
                                            style = MaterialTheme.typography.labelLarge,
                                            color = BordeauxPrimary
                                        )
                                        Text(
                                            text = unitCulture.englishMeaning,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                    IconButton(onClick = { onPlayFrench(unitCulture.frenchPhrase, false) }) {
                                        Icon(
                                            imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                                            contentDescription = "Listen to cultural note phrase",
                                            tint = BordeauxPrimary,
                                            modifier = Modifier.size(20.dp)
                                        )
                                    }
                                }
                            }
                        }
                        unit.lessons.forEach { lesson ->
                            val guide = remember(lesson.id) { LessonTeachingEngine.buildGuide(lesson, unit) }
                            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(
                                    text = "${lesson.orderInUnit}. ${lesson.title} — ${guide.coreRuleTitle}",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = BordeauxPrimary
                                )
                                Text(
                                    text = guide.overviewSummary,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Text(
                                    text = "Pattern: ${guide.patternFormula}",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = SageDeep
                                )
                                lesson.studyCards.take(2).forEach { c ->
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(c.french, style = MaterialTheme.typography.labelLarge)
                                            Text(c.english, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                        }
                                        IconButton(onClick = { onPlayFrench(c.french, false) }) {
                                            Icon(
                                                imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                                                contentDescription = "Listen to ${c.french}",
                                                tint = BordeauxPrimary,
                                                modifier = Modifier.size(20.dp)
                                            )
                                        }
                                    }
                                }
                            }
                            if (lesson != unit.lessons.last()) {
                                HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.6f))
                            }
                        }
                    }
                }
            }
        }

        // Open Canvas Winding Stepping-Stone Path (Expandable per unit)
        AnimatedVisibility(visible = pathExpanded) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            unit.lessons.forEachIndexed { idx, lesson ->
                val completed = lesson.id in profile.completedLessonIds
                val unlocked = FrenchCurriculumCatalog.isLessonUnlocked(lesson, unit, profile)
                val isCurrent = lesson.id == activeLessonId
                val xShift = curveOffsets[idx % curveOffsets.size]

                val stoneColor = when {
                    completed -> SuccessSage
                    unlocked -> BordeauxPrimary
                    else -> MaterialTheme.colorScheme.surfaceVariant
                }
                val stoneLip = when {
                    completed -> SageDeep
                    unlocked -> BordeauxDeep
                    else -> MaterialTheme.colorScheme.outline
                }
                val iconTint = if (unlocked || completed) CreamCard else MaterialTheme.colorScheme.onSurfaceVariant

                Column(
                    modifier = Modifier
                        .offset(x = xShift)
                        .widthIn(max = 210.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    if (isCurrent) {
                        Surface(
                            color = GoldSoftTint,
                            shape = RoundedCornerShape(50),
                            border = BorderStroke(1.2.dp, GoldTertiary),
                            modifier = Modifier
                                .offset(y = bounceOffset.dp)
                                .padding(bottom = 6.dp)
                        ) {
                            Text(
                                text = "START",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color(0xFF634817),
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                            )
                        }
                    }

                    // 3D Tactile Stepping Stone
                    Box(
                        modifier = Modifier
                            .size(72.dp)
                            .padding(bottom = 5.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        if (completed) {
                            Box(
                                modifier = Modifier
                                    .size(72.dp)
                                    .clip(CircleShape)
                                    .background(GoldCrest.copy(alpha = 0.25f))
                            )
                        }
                        Surface(
                            modifier = Modifier
                                .size(62.dp)
                                .offset(y = 5.dp),
                            shape = CircleShape,
                            color = stoneLip
                        ) {}
                        Surface(
                            onClick = {
                                if (unlocked) {
                                    haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                    onStartLesson(lesson)
                                }
                            },
                            enabled = unlocked,
                            shape = CircleShape,
                            color = stoneColor,
                            border = if (isCurrent) BorderStroke(2.dp, GoldCrest) else null,
                            modifier = Modifier
                                .size(62.dp)
                                .testTag("lesson_node_${lesson.id}")
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = when {
                                        completed -> Icons.Rounded.Star
                                        unlocked -> Icons.Rounded.PlayArrow
                                        else -> Icons.Rounded.Lock
                                    },
                                    contentDescription = lesson.title,
                                    tint = iconTint,
                                    modifier = Modifier.size(28.dp)
                                )
                            }
                        }
                    }

                    // Clean Unboxed Label Directly Below the Stepping Stone
                    Column(
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .clickable(enabled = unlocked) {
                                haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                onStartLesson(lesson)
                            }
                            .padding(horizontal = 10.dp, vertical = 4.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "${lesson.orderInUnit}. ${lesson.title}",
                            style = MaterialTheme.typography.labelLarge,
                            color = if (unlocked) MaterialTheme.colorScheme.onBackground else MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text = when {
                                completed -> "Completed"
                                unlocked -> "+${lesson.xpReward} XP"
                                else -> "Locked"
                            },
                            style = MaterialTheme.typography.labelSmall,
                            color = if (completed) SageDeep else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                // Dashed Curved Path Connector
                val nextOffset = if (idx + 1 < unit.lessons.size) curveOffsets[(idx + 1) % curveOffsets.size] else 0.dp
                Canvas(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(26.dp)
                ) {
                    val centerX = size.width / 2f
                    val startX = centerX + xShift.toPx()
                    val endX = centerX + nextOffset.toPx()
                    drawLine(
                        color = trailColor,
                        start = Offset(startX, 2f),
                        end = Offset(endX, size.height - 2f),
                        strokeWidth = 4.5f,
                        pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 10f), 0f)
                    )
                }
            }

            // Sleek End-of-Unit Trophy Milestone Card
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = when {
                        revisionPassed -> SageSoftTint.copy(alpha = 0.75f)
                        revisionUnlocked -> GoldSoftTint
                        else -> CreamCard
                    }
                ),
                border = BorderStroke(
                    width = 1.dp,
                    color = when {
                        revisionPassed -> SuccessSage.copy(alpha = 0.6f)
                        revisionUnlocked -> GoldTertiary
                        else -> MaterialTheme.colorScheme.outline
                    }
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("unit_revision_${unit.id}")
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(CircleShape)
                                .background(
                                    when {
                                        revisionPassed -> SuccessSage
                                        revisionUnlocked -> GoldTertiary
                                        else -> MaterialTheme.colorScheme.surfaceVariant
                                    }
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = if (revisionUnlocked) Icons.Rounded.EmojiEvents else Icons.Rounded.Lock,
                                contentDescription = "Unit Revision Test",
                                tint = if (revisionUnlocked) CreamCard else MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                        Spacer(Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Unit Trophy • ${unit.trophyTitle}",
                                style = MaterialTheme.typography.titleSmall,
                                color = if (revisionUnlocked) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = if (revisionUnlocked) {
                                    "+${unit.revisionXpBonus} XP • +${unit.revisionPlumeBonus} Plumes"
                                } else {
                                    "Complete all ${unit.lessons.size} lessons to unlock"
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    if (revisionUnlocked) {
                        Spacer(Modifier.height(12.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Button(
                                onClick = { onStartUnitRevision(false) },
                                enabled = !isGeneratingAi,
                                colors = ButtonDefaults.buttonColors(containerColor = BordeauxPrimary),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .testTag("start_unit_revision_${unit.id}")
                            ) {
                                Icon(Icons.Rounded.Quiz, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(6.dp))
                                Text(if (revisionPassed) "Retake Revision" else "Take Revision", maxLines = 1)
                            }
                            OutlinedButton(
                                onClick = { onStartUnitRevision(true) },
                                enabled = !isGeneratingAi,
                                modifier = Modifier
                                    .height(48.dp)
                                    .testTag("ai_unit_revision_${unit.id}")
                            ) {
                                if (isGeneratingAi) {
                                    CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp)
                                } else {
                                    Icon(Icons.Rounded.AutoAwesome, contentDescription = "Fresh AI Revision", modifier = Modifier.size(18.dp))
                                    Spacer(Modifier.width(4.dp))
                                    Text("AI Mix")
                                }
                            }
                        }
                    }
                }
            }
        }
        }
    }
}

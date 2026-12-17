package com.example.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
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
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.BookmarkAdd
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.FastForward
import androidx.compose.material.icons.rounded.Flip
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Psychology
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.FrenchCurriculumCatalog
import com.example.data.InteractiveChallengeBuilder
import com.example.data.SpacedRepetitionEngine
import com.example.model.CefrLevel
import com.example.model.CurriculumLesson
import com.example.model.CurriculumUnit
import com.example.model.DailyLog
import com.example.model.ExamAttempt
import com.example.model.LearnerProfile
import com.example.model.SavedPhrase
import com.example.ui.components.AudioPlayButtonRow
import com.example.ui.components.GamificationTopBar
import com.example.ui.components.InteractiveAssessmentView
import com.example.ui.components.PipMascot
import com.example.ui.components.PipMood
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
    onCaptureFrench: ((String) -> Unit) -> Unit = {}
) {
    val selectedCefr by viewModel.selectedCefr.collectAsStateWithLifecycle()
    val learningSession by viewModel.learningSession.collectAsStateWithLifecycle()
    val isGeneratingAi by viewModel.isGeneratingAiQuestions.collectAsStateWithLifecycle()
    val srsOverrides by viewModel.srsLocalOverrides.collectAsStateWithLifecycle()

    when (val session = learningSession) {
        is ActiveLearningSession.LessonStudy -> {
            LessonStudyDeckView(
                session = session,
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
    val visibleLevels = if (selectedCefr == null) CefrLevel.entries else listOf(selectedCefr!!)

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(start = 18.dp, top = 14.dp, end = 18.dp, bottom = 32.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            GamificationTopBar(
                profile = profile,
                todayXp = todayLog?.xpEarned ?: 0L
            )
        }

        // Pip Hero Welcome, Phrase of the Day & One-Tap Continue CTA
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
                onContinueNext = { pair -> viewModel.startLesson(pair.first, pair.second) },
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

        // Spaced-Repetition Memory Review (SM-2) for Older Vocabulary & Phrasebook
        item {
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = SageSoftTint.copy(alpha = 0.72f)),
                border = BorderStroke(1.dp, SageSecondary),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        color = CreamCard,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.size(48.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(Icons.Rounded.Psychology, contentDescription = null, tint = SageDeep)
                        }
                    }
                    Spacer(Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (dueSrsCount > 0) "Memory Review • $dueSrsCount due" else "Memory Review (SM-2)",
                            style = MaterialTheme.typography.titleMedium,
                            color = SageDeep
                        )
                        Text(
                            text = "Refresh older lessons & saved phrases before they fade (+XP)",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Spacer(Modifier.width(8.dp))
                    Button(
                        onClick = { viewModel.startSpacedRepetitionReview(profile) },
                        colors = ButtonDefaults.buttonColors(containerColor = SageDeep),
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("start_srs_review_button")
                    ) {
                        Text(if (dueSrsCount > 0) "Review" else "Drill")
                    }
                }
            }
        }

        // CEFR A1 -> C1 & NCLC 1-12 Curriculum Filter Rail
        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "CEFR & NCLC Roadmap",
                        style = MaterialTheme.typography.headlineSmall
                    )
                    Surface(
                        color = BordeauxSoftTint,
                        shape = RoundedCornerShape(50)
                    ) {
                        Text(
                            text = "$masteredCount/$totalLessons lessons",
                            style = MaterialTheme.typography.labelMedium,
                            color = BordeauxPrimary,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                }
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    item {
                        FilterChip(
                            selected = selectedCefr == null,
                            onClick = { viewModel.selectCefrLevel(null) },
                            label = {
                                Text(
                                    text = "All (A1–C1)",
                                    fontWeight = FontWeight.Bold
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = BordeauxPrimary,
                                selectedLabelColor = CreamCard
                            ),
                            modifier = Modifier
                                .height(48.dp)
                                .testTag("cefr_chip_ALL")
                        )
                    }
                    items(CefrLevel.entries) { level ->
                        val isSelected = level == selectedCefr
                        val unlocked = level == CefrLevel.A1 ||
                            level.code in profile.unlockedCefrLevels ||
                            FrenchCurriculumCatalog.unitsForLevel(level).any {
                                FrenchCurriculumCatalog.isUnitUnlocked(it, profile)
                            }
                        FilterChip(
                            selected = isSelected,
                            onClick = { viewModel.selectCefrLevel(level) },
                            label = {
                                Text(
                                    text = if (unlocked) "${level.code} • ${level.nclcRange}" else "${level.code} • Jump",
                                    fontWeight = FontWeight.Bold
                                )
                            },
                            leadingIcon = if (!unlocked) {
                                {
                                    Icon(
                                        Icons.Rounded.Lock,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp)
                                    )
                                }
                            } else null,
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = BordeauxPrimary,
                                selectedLabelColor = CreamCard
                            ),
                            modifier = Modifier
                                .height(48.dp)
                                .testTag("cefr_chip_${level.code}")
                        )
                    }
                }
                Text(
                    text = selectedCefr?.let { "${it.label} — ${it.subtitle}" }
                        ?: "Full A1 → C1 (NCLC 1–12) course path • Scroll freely or jump ahead anytime.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // Render each visible CEFR + NCLC level section and all its Units, Lessons & Revision Tests
        visibleLevels.forEach { level ->
            val levelUnits = FrenchCurriculumCatalog.unitsForLevel(level)
            val levelUnlocked = level == CefrLevel.A1 ||
                (level.code in profile.unlockedCefrLevels) ||
                levelUnits.any { FrenchCurriculumCatalog.isUnitUnlocked(it, profile) }
            val levelLessonsCount = levelUnits.sumOf { it.lessons.size }
            val levelCompletedCount = levelUnits.sumOf { u ->
                u.lessons.count { it.id in profile.completedLessonIds }
            }

            item(key = "header_${level.code}") {
                CefrLevelHeaderCard(
                    level = level,
                    unlocked = levelUnlocked,
                    completedLessons = levelCompletedCount,
                    totalLessons = levelLessonsCount,
                    onJumpAhead = { viewModel.startPlacementJumpTest(level) }
                )
            }

            items(levelUnits, key = { it.id }) { unit ->
                UnitPathCard(
                    unit = unit,
                    profile = profile,
                    isGeneratingAi = isGeneratingAi,
                    onStartLesson = { lesson -> viewModel.startLesson(unit, lesson) },
                    onStartUnitRevision = { useAi -> viewModel.startUnitRevisionTest(unit, useAi) }
                )
            }
        }

        item { Spacer(Modifier.height(16.dp)) }
    }
}

@Composable
private fun CefrLevelHeaderCard(
    level: CefrLevel,
    unlocked: Boolean,
    completedLessons: Int,
    totalLessons: Int,
    onJumpAhead: () -> Unit
) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = if (unlocked) MaterialTheme.colorScheme.surface else GoldSoftTint
        ),
        shape = RoundedCornerShape(22.dp),
        border = BorderStroke(
            width = 1.dp,
            color = if (unlocked) BordeauxPrimary.copy(alpha = 0.35f) else GoldTertiary
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = level.label,
                    style = MaterialTheme.typography.titleLarge,
                    color = if (unlocked) BordeauxPrimary else Color(0xFF634817),
                    modifier = Modifier.weight(1f)
                )
                Surface(
                    color = if (unlocked) SageSoftTint else MaterialTheme.colorScheme.surface,
                    shape = RoundedCornerShape(50)
                ) {
                    Text(
                        text = "$completedLessons/$totalLessons done",
                        style = MaterialTheme.typography.labelMedium,
                        color = if (unlocked) SageDeep else Color(0xFF634817),
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }
            Spacer(Modifier.height(4.dp))
            Text(
                text = level.certificationFocus,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            if (!unlocked) {
                Spacer(Modifier.height(10.dp))
                Button(
                    onClick = onJumpAhead,
                    colors = ButtonDefaults.buttonColors(containerColor = BordeauxPrimary),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("jump_ahead_button_${level.code}")
                ) {
                    Icon(Icons.Rounded.FastForward, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text("Test Out to Unlock ${level.code} (${level.nclcRange})")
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
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.2.dp, MaterialTheme.colorScheme.outline),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                PipMascot(
                    size = 100.dp,
                    mood = if (isPipSpeaking) PipMood.SPEAKING else PipMood.IDLE,
                    equippedHatId = profile.equippedHatId,
                    equippedScarfStyle = profile.equippedScarfStyle
                )
                Spacer(Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Bonjour, ${profile.displayName.substringBefore(' ')} !",
                        style = MaterialTheme.typography.headlineSmall,
                        color = BordeauxPrimary
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = "« $proverb »",
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "Learn by building, matching & speaking French—no hearts or timers blocking you!",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(Modifier.height(8.dp))
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        FilledTonalButton(
                            onClick = { onPlayFrench(proverb, false) },
                            modifier = Modifier.height(48.dp)
                        ) {
                            Icon(Icons.Rounded.PlayArrow, contentDescription = "Listen to Pip", modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(4.dp))
                            Text("Hear Pip")
                        }
                        IconButton(onClick = onSavePhrase) {
                            Icon(
                                imageVector = Icons.Rounded.BookmarkAdd,
                                contentDescription = "Save proverb to phrasebook",
                                tint = BordeauxPrimary
                            )
                        }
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
                        text = "Continue ${nextRecommended.second.cefr.code} • ${nextRecommended.second.title}",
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
private fun UnitPathCard(
    unit: CurriculumUnit,
    profile: LearnerProfile,
    isGeneratingAi: Boolean,
    onStartLesson: (CurriculumLesson) -> Unit,
    onStartUnitRevision: (Boolean) -> Unit
) {
    val unitUnlocked = FrenchCurriculumCatalog.isUnitUnlocked(unit, profile)
    val revisionUnlocked = FrenchCurriculumCatalog.isUnitRevisionUnlocked(unit, profile)
    val revisionPassed = unit.id in profile.passedUnitRevisionIds
    val completedCount = unit.lessons.count { it.id in profile.completedLessonIds }
    val totalSteps = unit.lessons.size + 1
    val completedSteps = completedCount + if (revisionPassed) 1 else 0
    val haptic = LocalHapticFeedback.current

    val activeLessonId = unit.lessons.firstOrNull { lesson ->
        FrenchCurriculumCatalog.isLessonUnlocked(lesson, unit, profile) &&
            lesson.id !in profile.completedLessonIds
    }?.id

    val bounceTransition = rememberInfiniteTransition(label = "startBadgeBounce")
    val bounceOffset by bounceTransition.animateFloat(
        initialValue = -4f,
        targetValue = 2f,
        animationSpec = infiniteRepeatable(animation = tween(750), repeatMode = RepeatMode.Reverse),
        label = "bounceY"
    )

    val curveOffsets = listOf(0.dp, (-60).dp, 0.dp, 60.dp)
    val trailColor = if (unitUnlocked) BordeauxPrimary.copy(alpha = 0.35f) else MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)

    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(
            width = if (unitUnlocked) 1.5.dp else 1.dp,
            color = if (revisionPassed) SuccessSage else MaterialTheme.colorScheme.outline
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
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
                Surface(
                    color = if (revisionPassed) SageSoftTint else MaterialTheme.colorScheme.surfaceVariant,
                    shape = RoundedCornerShape(50)
                ) {
                    Text(
                        text = "$completedSteps/$totalSteps",
                        style = MaterialTheme.typography.labelLarge,
                        color = if (revisionPassed) SageDeep else MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                    )
                }
            }

            Spacer(Modifier.height(10.dp))
            LinearProgressIndicator(
                progress = { completedSteps.toFloat() / totalSteps.toFloat() },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(RoundedCornerShape(50)),
                color = if (revisionPassed) SuccessSage else BordeauxPrimary,
                trackColor = MaterialTheme.colorScheme.surfaceVariant
            )
            Spacer(Modifier.height(16.dp))

            // Winding Duolingo Stepping-Stone Path
            Column(
                modifier = Modifier.fillMaxWidth(),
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
                        else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.7f)
                    }
                    val iconTint = if (unlocked || completed) CreamCard else MaterialTheme.colorScheme.onSurfaceVariant

                    Column(
                        modifier = Modifier
                            .offset(x = xShift)
                            .widthIn(max = 220.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        if (isCurrent) {
                            Surface(
                                color = GoldSoftTint,
                                shape = RoundedCornerShape(50),
                                border = BorderStroke(1.5.dp, GoldTertiary),
                                shadowElevation = 2.dp,
                                modifier = Modifier
                                    .offset(y = bounceOffset.dp)
                                    .padding(bottom = 6.dp)
                            ) {
                                Text(
                                    text = "START",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = Color(0xFF634817),
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                                )
                            }
                        }

                        // 3D Raised Stepping Stone Circle
                        Box(
                            modifier = Modifier
                                .size(76.dp)
                                .padding(bottom = 6.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            if (completed) {
                                Box(
                                    modifier = Modifier
                                        .size(74.dp)
                                        .clip(CircleShape)
                                        .background(GoldCrest.copy(alpha = 0.28f))
                                )
                            }
                            Surface(
                                modifier = Modifier
                                    .size(66.dp)
                                    .offset(y = 6.dp),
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
                                border = if (isCurrent) BorderStroke(2.5.dp, GoldCrest) else null,
                                modifier = Modifier
                                    .size(66.dp)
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
                                        modifier = Modifier.size(30.dp)
                                    )
                                }
                            }
                        }

                        Surface(
                            onClick = {
                                if (unlocked) {
                                    haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                    onStartLesson(lesson)
                                }
                            },
                            enabled = unlocked,
                            shape = RoundedCornerShape(14.dp),
                            color = when {
                                isCurrent -> BordeauxSoftTint
                                completed -> SageSoftTint.copy(alpha = 0.65f)
                                else -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)
                            },
                            border = BorderStroke(
                                1.dp,
                                when {
                                    isCurrent -> BordeauxPrimary.copy(alpha = 0.55f)
                                    completed -> SuccessSage.copy(alpha = 0.55f)
                                    else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)
                                }
                            ),
                            modifier = Modifier.defaultMinSize(minHeight = 48.dp)
                        ) {
                            Column(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = "${lesson.orderInUnit}. ${lesson.title}",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = if (unlocked) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant,
                                    textAlign = TextAlign.Center
                                )
                                Text(
                                    text = if (completed) "Completed • Review" else if (unlocked) "+${lesson.xpReward} XP • Test" else "Pass Lesson ${lesson.orderInUnit - 1}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (completed) SageDeep else MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }

                    // Dashed Curved Path Connector to Next Node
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
                            strokeWidth = 5f,
                            pathEffect = PathEffect.dashPathEffect(floatArrayOf(12f, 10f), 0f)
                        )
                    }
                }

                // End-of-Unit Trophy Revision Chest
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = when {
                        revisionPassed -> SageSoftTint
                        revisionUnlocked -> GoldSoftTint
                        else -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)
                    },
                    border = BorderStroke(
                        width = if (revisionUnlocked) 2.dp else 1.dp,
                        color = when {
                            revisionPassed -> SuccessSage
                            revisionUnlocked -> GoldTertiary
                            else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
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
                                    .size(48.dp)
                                    .clip(CircleShape)
                                    .background(
                                        when {
                                            revisionPassed -> SuccessSage
                                            revisionUnlocked -> GoldTertiary
                                            else -> MaterialTheme.colorScheme.outline
                                        }
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = if (revisionUnlocked) Icons.Rounded.EmojiEvents else Icons.Rounded.Lock,
                                    contentDescription = "Unit Revision Test",
                                    tint = CreamCard
                                )
                            }
                            Spacer(Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Unit Trophy • ${unit.trophyTitle}",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = if (revisionUnlocked) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Text(
                                    text = if (revisionUnlocked) {
                                        "Covers all ${unit.lessons.size} lessons • +${unit.revisionXpBonus} XP & +${unit.revisionPlumeBonus} Plumes"
                                    } else {
                                        "Complete all ${unit.lessons.size} lessons above to unlock this Unit Revision Test"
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
                                TactileButton3D(
                                    onClick = { onStartUnitRevision(false) },
                                    enabled = !isGeneratingAi,
                                    modifier = Modifier
                                        .weight(1f)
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

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun LessonStudyDeckView(
    session: ActiveLearningSession.LessonStudy,
    profile: LearnerProfile,
    isPipSpeaking: Boolean,
    isListening: Boolean,
    partialTranscript: String,
    onPlayFrench: (String, Boolean) -> Unit,
    onCaptureFrench: ((String) -> Unit) -> Unit,
    onPrev: () -> Unit,
    onNextOrStartTest: () -> Unit,
    onSkipToTest: () -> Unit,
    onBack: () -> Unit
) {
    BackHandler(onBack = onBack)

    val context = LocalContext.current
    val haptic = LocalHapticFeedback.current
    val density = LocalDensity.current.density
    val cards = session.lesson.studyCards
    val card = cards.getOrNull(session.cardIndex) ?: return
    val isLastCard = session.cardIndex + 1 >= cards.size

    var isFlipped by remember(session.lesson.id, session.cardIndex) { mutableStateOf(false) }
    val flipRotation by animateFloatAsState(
        targetValue = if (isFlipped) 180f else 0f,
        animationSpec = tween(420),
        label = "studyCardFlip"
    )

    var lastSpeechScore by remember(session.lesson.id, session.cardIndex) { mutableStateOf<Int?>(null) }
    var lastWordMatches by remember(session.lesson.id, session.cardIndex) {
        mutableStateOf<List<Pair<String, Boolean>>>(emptyList())
    }

    val permLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            onCaptureFrench { heard ->
                val (score, words) = InteractiveChallengeBuilder.scoreSpokenMatch(card.french, heard)
                lastSpeechScore = score
                lastWordMatches = words
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(20.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack, modifier = Modifier.testTag("study_back_button")) {
                Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back to path")
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "${session.lesson.cefr.code} • ${session.lesson.title}",
                    style = MaterialTheme.typography.titleMedium,
                    color = BordeauxPrimary
                )
                Text(
                    text = "Interactive Card ${session.cardIndex + 1} of ${cards.size}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            OutlinedButton(
                onClick = onSkipToTest,
                modifier = Modifier
                    .height(48.dp)
                    .testTag("skip_to_lesson_test_button")
            ) {
                Text("Go to Test")
            }
        }

        Spacer(Modifier.height(10.dp))
        LinearProgressIndicator(
            progress = { (session.cardIndex + 1).toFloat() / cards.size.toFloat() },
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(RoundedCornerShape(50)),
            color = SageSecondary
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(10.dp))
            PipMascot(
                size = 96.dp,
                mood = when {
                    isListening -> PipMood.LISTENING
                    isPipSpeaking -> PipMood.SPEAKING
                    lastSpeechScore != null && lastSpeechScore!! >= 70 -> PipMood.CELEBRATING
                    else -> PipMood.IDLE
                },
                equippedHatId = profile.equippedHatId,
                equippedScarfStyle = profile.equippedScarfStyle
            )
            Spacer(Modifier.height(12.dp))

            // 3D Tap-to-Flip Study Card
            Card(
                shape = RoundedCornerShape(26.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (flipRotation <= 90f) CreamCard else SageSoftTint
                ),
                border = BorderStroke(
                    1.5.dp,
                    if (flipRotation <= 90f) BordeauxPrimary.copy(alpha = 0.55f) else SuccessSage
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 230.dp)
                    .graphicsLayer {
                        rotationY = flipRotation
                        cameraDistance = 12f * density
                    }
                    .clip(RoundedCornerShape(26.dp))
                    .clickable {
                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                        isFlipped = !isFlipped
                    }
                    .testTag("study_flip_card")
            ) {
                if (flipRotation <= 90f) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(22.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(color = BordeauxSoftTint, shape = RoundedCornerShape(50)) {
                                Text(
                                    text = "FRENCH • TAP TO FLIP",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = BordeauxDeep,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                            Icon(Icons.Rounded.Flip, contentDescription = "Flip card", tint = BordeauxPrimary)
                        }

                        if (lastWordMatches.isEmpty()) {
                            Text(
                                text = card.french,
                                style = MaterialTheme.typography.headlineMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        } else {
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                lastWordMatches.forEach { (w, hit) ->
                                    Surface(
                                        color = if (hit) SageSoftTint else GoldSoftTint,
                                        shape = RoundedCornerShape(8.dp),
                                        border = BorderStroke(1.dp, if (hit) SuccessSage else GoldTertiary)
                                    ) {
                                        Text(
                                            text = w,
                                            style = MaterialTheme.typography.titleMedium,
                                            color = if (hit) SageDeep else Color(0xFF634817),
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                        )
                                    }
                                }
                            }
                        }

                        Text(
                            text = card.ipa,
                            style = MaterialTheme.typography.bodyMedium,
                            color = SageDeep
                        )

                        AudioPlayButtonRow(
                            frenchText = card.french,
                            onPlayNormal = { onPlayFrench(it, false) },
                            onPlaySlow = { onPlayFrench(it, true) }
                        )
                    }
                } else {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .graphicsLayer { rotationY = 180f }
                            .padding(22.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(color = CreamCard, shape = RoundedCornerShape(50)) {
                                Text(
                                    text = "MEANING & PIP'S TIP",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = SageDeep,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                            Icon(Icons.Rounded.Flip, contentDescription = "Flip back", tint = SageDeep)
                        }
                        Text(
                            text = card.english,
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Surface(
                            color = CreamCard,
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = "Pip's Tip: ${card.tip}",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(14.dp)
                            )
                        }
                    }
                }
            }

            Spacer(Modifier.height(14.dp))

            // Falou-style Inline "Try Saying It" Mic Check
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Try Saying It Aloud",
                            style = MaterialTheme.typography.titleSmall,
                            color = BordeauxPrimary
                        )
                        lastSpeechScore?.let { sc ->
                            Surface(
                                color = if (sc >= 65) SageSoftTint else GoldSoftTint,
                                shape = RoundedCornerShape(50)
                            ) {
                                Text(
                                    text = if (sc >= 65) "$sc% • Très bien !" else "$sc% • Try again",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = if (sc >= 65) SageDeep else Color(0xFF634817),
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                        }
                    }

                    if (isListening || partialTranscript.isNotBlank()) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Rounded.GraphicEq, contentDescription = null, tint = SageDeep, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text(
                                text = partialTranscript.ifBlank { "Listening in French…" },
                                style = MaterialTheme.typography.bodySmall,
                                color = SageDeep
                            )
                        }
                    }

                    TactileButton3D(
                        onClick = {
                            val hasPerm = ContextCompat.checkSelfPermission(
                                context,
                                Manifest.permission.RECORD_AUDIO
                            ) == PackageManager.PERMISSION_GRANTED
                            if (hasPerm) {
                                onCaptureFrench { heard ->
                                    val (score, words) = InteractiveChallengeBuilder.scoreSpokenMatch(card.french, heard)
                                    lastSpeechScore = score
                                    lastWordMatches = words
                                }
                            } else {
                                permLauncher.launch(Manifest.permission.RECORD_AUDIO)
                            }
                        },
                        containerColor = if (isListening) SageDeep else BordeauxSoftTint,
                        lipColor = if (isListening) Color(0xFF284333) else BordeauxPrimary.copy(alpha = 0.4f),
                        contentColor = if (isListening) CreamCard else BordeauxDeep,
                        borderColor = if (isListening) null else BordeauxPrimary,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("study_try_speaking_button")
                    ) {
                        Icon(Icons.Rounded.Mic, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text(
                            text = if (isListening) "Listening…" else "Practice Speaking Now",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
            Spacer(Modifier.height(12.dp))
        }

        Spacer(Modifier.height(10.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (session.cardIndex > 0) {
                OutlinedButton(
                    onClick = onPrev,
                    modifier = Modifier
                        .weight(1f)
                        .height(52.dp)
                ) {
                    Text("Previous")
                }
            }
            TactileButton3D(
                onClick = onNextOrStartTest,
                containerColor = if (isLastCard) BordeauxPrimary else SageDeep,
                lipColor = if (isLastCard) BordeauxDeep else Color(0xFF253E2E),
                modifier = Modifier
                    .weight(1.5f)
                    .testTag("lesson_study_next_button")
            ) {
                Text(
                    text = if (isLastCard) "Take Lesson Test" else "Next Card",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.width(6.dp))
                Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null)
            }
        }
    }
}

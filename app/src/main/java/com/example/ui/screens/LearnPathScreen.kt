package com.example.ui.screens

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
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Quiz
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.FrenchCurriculumCatalog
import com.example.model.CefrLevel
import com.example.model.CurriculumLesson
import com.example.model.CurriculumUnit
import com.example.model.DailyLog
import com.example.model.LearnerProfile
import com.example.ui.components.AudioPlayButtonRow
import com.example.ui.components.GamificationTopBar
import com.example.ui.components.InteractiveAssessmentView
import com.example.ui.components.PipMascot
import com.example.ui.components.PipMood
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
import com.example.ui.viewmodel.ActiveLearningSession
import com.example.ui.viewmodel.AlloMainViewModel

@Composable
fun LearnPathScreen(
    viewModel: AlloMainViewModel,
    profile: LearnerProfile,
    todayLog: DailyLog?,
    isPipSpeaking: Boolean,
    onPlayFrench: (String, Boolean) -> Unit
) {
    val selectedCefr by viewModel.selectedCefr.collectAsStateWithLifecycle()
    val learningSession by viewModel.learningSession.collectAsStateWithLifecycle()
    val isGeneratingAi by viewModel.isGeneratingAiQuestions.collectAsStateWithLifecycle()

    when (val session = learningSession) {
        is ActiveLearningSession.LessonStudy -> {
            LessonStudyDeckView(
                session = session,
                profile = profile,
                isPipSpeaking = isPipSpeaking,
                onPlayFrench = onPlayFrench,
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
                onSelectOption = viewModel::selectAssessmentOption,
                onCheckAnswer = viewModel::checkAssessmentAnswer,
                onNext = viewModel::advanceAssessment,
                onRetry = viewModel::retryActiveAssessment,
                onClose = viewModel::closeLearningSession,
                onPlayAudio = onPlayFrench
            )
            return
        }

        ActiveLearningSession.None -> Unit
    }

    val units = FrenchCurriculumCatalog.unitsForLevel(selectedCefr)
    val levelUnlocked = selectedCefr == CefrLevel.A1 ||
        (selectedCefr.code in profile.unlockedCefrLevels) ||
        units.any { FrenchCurriculumCatalog.isUnitUnlocked(it, profile) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(horizontal = 18.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            GamificationTopBar(
                profile = profile,
                todayXp = todayLog?.xpEarned ?: 0L
            )
        }

        // Pip Hero Welcome & Phrase of the Day
        item {
            PipHeroCard(
                profile = profile,
                isPipSpeaking = isPipSpeaking,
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

        // CEFR A1 -> C1 Level Rail
        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "A1 → C1 Curriculum Path",
                    style = MaterialTheme.typography.headlineSmall
                )
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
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
                                    text = if (unlocked) level.code else "${level.code} • Jump",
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
                    text = "${selectedCefr.label} — ${selectedCefr.subtitle}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // Optional Jump-Ahead Placement Banner for Experienced Learners
        if (!levelUnlocked) {
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = GoldSoftTint),
                    shape = RoundedCornerShape(22.dp),
                    border = BorderStroke(1.dp, GoldTertiary)
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Text(
                            text = "Already know ${selectedCefr.code} French? No holdbacks!",
                            style = MaterialTheme.typography.titleMedium,
                            color = Color(0xFF634817)
                        )
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = "Complete the previous units OR pass a quick 4-question placement test to unlock ${selectedCefr.code} immediately.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(Modifier.height(12.dp))
                        Button(
                            onClick = { viewModel.startPlacementJumpTest(selectedCefr) },
                            colors = ButtonDefaults.buttonColors(containerColor = BordeauxPrimary),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .testTag("jump_ahead_button_${selectedCefr.code}")
                        ) {
                            Icon(Icons.Rounded.FastForward, contentDescription = null)
                            Spacer(Modifier.width(8.dp))
                            Text("Test Out to Unlock ${selectedCefr.code}")
                        }
                    }
                }
            }
        }

        // Units, Sequential Lessons & Unit Revision Tests
        items(units, key = { it.id }) { unit ->
            UnitPathCard(
                unit = unit,
                profile = profile,
                isGeneratingAi = isGeneratingAi,
                onStartLesson = { lesson -> viewModel.startLesson(unit, lesson) },
                onStartUnitRevision = { useAi -> viewModel.startUnitRevisionTest(unit, useAi) }
            )
        }

        item { Spacer(Modifier.height(16.dp)) }
    }
}

@Composable
private fun PipHeroCard(
    profile: LearnerProfile,
    isPipSpeaking: Boolean,
    onPlayFrench: (String, Boolean) -> Unit,
    onSavePhrase: () -> Unit
) {
    val proverb = "Petit à petit, l'oiseau fait son nid."
    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        modifier = Modifier.fillMaxWidth()
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                PipMascot(
                    size = 104.dp,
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
                        text = "Step by step — learn freely, pass each lesson test to unlock the next!",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(Modifier.height(10.dp))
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
            Spacer(Modifier.height(14.dp))

            // Sequential Lesson Nodes
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                unit.lessons.forEach { lesson ->
                    val completed = lesson.id in profile.completedLessonIds
                    val unlocked = FrenchCurriculumCatalog.isLessonUnlocked(lesson, unit, profile)

                    val nodeBg = when {
                        completed -> SageSoftTint.copy(alpha = 0.65f)
                        unlocked -> BordeauxSoftTint.copy(alpha = 0.7f)
                        else -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                    }
                    val nodeBorder = when {
                        completed -> SuccessSage
                        unlocked -> BordeauxPrimary
                        else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)
                    }

                    Surface(
                        onClick = { if (unlocked) onStartLesson(lesson) },
                        enabled = unlocked,
                        shape = RoundedCornerShape(18.dp),
                        color = nodeBg,
                        border = BorderStroke(if (unlocked && !completed) 1.5.dp else 1.dp, nodeBorder),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("lesson_node_${lesson.id}")
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(44.dp)
                                    .clip(CircleShape)
                                    .background(
                                        when {
                                            completed -> SuccessSage
                                            unlocked -> BordeauxPrimary
                                            else -> MaterialTheme.colorScheme.outline
                                        }
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = when {
                                        completed -> Icons.Rounded.CheckCircle
                                        unlocked -> Icons.Rounded.PlayArrow
                                        else -> Icons.Rounded.Lock
                                    },
                                    contentDescription = null,
                                    tint = CreamCard
                                )
                            }
                            Spacer(Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Lesson ${lesson.orderInUnit}: ${lesson.title}",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = if (unlocked) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Text(
                                    text = if (unlocked) {
                                        "${lesson.subtitle} • Includes Test (+${lesson.xpReward} XP)"
                                    } else {
                                        "Pass Lesson ${lesson.orderInUnit - 1} test to unlock"
                                    },
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            if (unlocked) {
                                Surface(
                                    color = GoldSoftTint,
                                    shape = RoundedCornerShape(50)
                                ) {
                                    Text(
                                        text = if (completed) "Review" else "Start",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = Color(0xFF634817),
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                                    )
                                }
                            }
                        }
                    }
                }

                // End-of-Unit Revision Test Node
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
                                    .size(44.dp)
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
                                    text = "Unit Revision Test • ${unit.trophyTitle}",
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
                                    Text(if (revisionPassed) "Retake Revision" else "Take Revision Test")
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

@Composable
private fun LessonStudyDeckView(
    session: ActiveLearningSession.LessonStudy,
    profile: LearnerProfile,
    isPipSpeaking: Boolean,
    onPlayFrench: (String, Boolean) -> Unit,
    onPrev: () -> Unit,
    onNextOrStartTest: () -> Unit,
    onSkipToTest: () -> Unit,
    onBack: () -> Unit
) {
    BackHandler(onBack = onBack)

    val cards = session.lesson.studyCards
    val card = cards.getOrNull(session.cardIndex) ?: return
    val isLastCard = session.cardIndex + 1 >= cards.size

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
                    text = "Study Card ${session.cardIndex + 1} of ${cards.size}",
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
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            PipMascot(
                size = 112.dp,
                mood = if (isPipSpeaking) PipMood.SPEAKING else PipMood.IDLE,
                equippedHatId = profile.equippedHatId,
                equippedScarfStyle = profile.equippedScarfStyle
            )
            Spacer(Modifier.height(14.dp))

            Card(
                shape = RoundedCornerShape(26.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.outline),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(22.dp)) {
                    Surface(
                        color = BordeauxSoftTint,
                        shape = RoundedCornerShape(50)
                    ) {
                        Text(
                            text = "FRENCH PHRASE",
                            style = MaterialTheme.typography.labelSmall,
                            color = BordeauxDeep,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                    Spacer(Modifier.height(10.dp))
                    Text(
                        text = card.french,
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(Modifier.height(6.dp))
                    Text(
                        text = card.ipa,
                        style = MaterialTheme.typography.bodyMedium,
                        color = SageDeep
                    )
                    Spacer(Modifier.height(14.dp))
                    AudioPlayButtonRow(
                        frenchText = card.french,
                        onPlayNormal = { onPlayFrench(it, false) },
                        onPlaySlow = { onPlayFrench(it, true) }
                    )
                    Spacer(Modifier.height(18.dp))
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceVariant,
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Text(
                                text = card.english,
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Spacer(Modifier.height(6.dp))
                            Text(
                                text = "Pip's Tip: ${card.tip}",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }

        Spacer(Modifier.height(12.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (session.cardIndex > 0) {
                OutlinedButton(
                    onClick = onPrev,
                    modifier = Modifier
                        .weight(1f)
                        .height(54.dp)
                ) {
                    Text("Previous")
                }
            }
            Button(
                onClick = onNextOrStartTest,
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isLastCard) BordeauxPrimary else SageDeep
                ),
                modifier = Modifier
                    .weight(1.5f)
                    .height(54.dp)
                    .testTag("lesson_study_next_button")
            ) {
                Text(if (isLastCard) "Take Lesson Test" else "Next Card")
                Spacer(Modifier.width(6.dp))
                Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null)
            }
        }
    }
}

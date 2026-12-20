package com.example.ui.components

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Forum
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.VisibilityOff
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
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
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.example.data.InteractiveChallengeBuilder
import com.example.data.LessonTeachingEngine
import com.example.data.LessonTeachingGuide
import com.example.data.WordGlossToken
import com.example.model.CurriculumLesson
import com.example.model.CurriculumUnit
import com.example.model.LearnerProfile
import com.example.model.StudyCard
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

@Composable
fun LessonClassroomView(
    unit: CurriculumUnit,
    lesson: CurriculumLesson,
    stepIndex: Int,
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

    val cards = lesson.studyCards
    val totalSteps = cards.size + 2
    val clampedStep = stepIndex.coerceIn(0, totalSteps - 1)
    val guide = remember(lesson.id) { LessonTeachingEngine.buildGuide(lesson, unit) }
    val targetProgress = (clampedStep + 1).toFloat() / totalSteps.toFloat()
    val animatedProgress by animateFloatAsState(targetValue = targetProgress, label = "classroomProgress")

    val phaseSubtitle = when {
        clampedStep == 0 -> "Step 1 • Learn the Rule"
        clampedStep <= cards.size -> "Step 2 • Phrase $clampedStep of ${cards.size}"
        else -> "Step 3 • Real-Life Dialogue"
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(20.dp)
    ) {
        // Top Navigation Bar
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack, modifier = Modifier.testTag("study_back_button")) {
                Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back to path")
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "${lesson.cefr.code} • ${lesson.title}",
                    style = MaterialTheme.typography.titleMedium,
                    color = BordeauxPrimary,
                    maxLines = 1
                )
                Text(
                    text = phaseSubtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = SageDeep,
                    fontWeight = FontWeight.SemiBold
                )
            }
            TextButton(
                onClick = onSkipToTest,
                modifier = Modifier
                    .defaultMinSize(minHeight = 48.dp)
                    .testTag("skip_to_lesson_test_button")
            ) {
                Text("Skip to Test")
            }
        }

        Spacer(Modifier.height(8.dp))
        LinearProgressIndicator(
            progress = { animatedProgress },
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(RoundedCornerShape(50)),
            color = SageSecondary,
            trackColor = MaterialTheme.colorScheme.surfaceVariant
        )

        Spacer(Modifier.height(12.dp))

        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) {
            when {
                clampedStep == 0 -> {
                    LessonConceptBriefingStep(
                        guide = guide,
                        profile = profile,
                        isPipSpeaking = isPipSpeaking,
                        onPlayFrench = onPlayFrench
                    )
                }

                clampedStep <= cards.size -> {
                    val card = cards[clampedStep - 1]
                    GuidedPhraseTeachingStep(
                        lessonId = lesson.id,
                        cardIndex = clampedStep - 1,
                        card = card,
                        profile = profile,
                        isPipSpeaking = isPipSpeaking,
                        isListening = isListening,
                        partialTranscript = partialTranscript,
                        onPlayFrench = onPlayFrench,
                        onCaptureFrench = onCaptureFrench
                    )
                }

                else -> {
                    DialogueContextStep(
                        guide = guide,
                        profile = profile,
                        isPipSpeaking = isPipSpeaking,
                        onPlayFrench = onPlayFrench
                    )
                }
            }
        }

        Spacer(Modifier.height(12.dp))

        // Bottom Stepper Buttons
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (clampedStep > 0) {
                OutlinedButton(
                    onClick = onPrev,
                    modifier = Modifier
                        .weight(1f)
                        .height(52.dp)
                        .testTag("classroom_prev_button")
                ) {
                    Text("Previous")
                }
            }
            val nextLabel = when {
                clampedStep == 0 -> "Teach Phrases"
                clampedStep < cards.size -> "Next Phrase"
                clampedStep == cards.size -> "See Dialogue"
                else -> "Start Lesson Test"
            }
            val isFinalStep = clampedStep >= totalSteps - 1
            TactileButton3D(
                onClick = onNextOrStartTest,
                containerColor = if (isFinalStep) BordeauxPrimary else SageDeep,
                lipColor = if (isFinalStep) BordeauxDeep else Color(0xFF253E2E),
                modifier = Modifier
                    .weight(1.6f)
                    .testTag("lesson_study_next_button")
            ) {
                Text(
                    text = nextLabel,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.width(6.dp))
                Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null)
            }
        }
    }
}

@Composable
private fun LessonConceptBriefingStep(
    guide: LessonTeachingGuide,
    profile: LearnerProfile,
    isPipSpeaking: Boolean,
    onPlayFrench: (String, Boolean) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Pip Intro Banner
        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = CreamCard),
            border = BorderStroke(1.2.dp, BordeauxPrimary.copy(alpha = 0.45f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                PipMascot(
                    size = 84.dp,
                    mood = if (isPipSpeaking) PipMood.SPEAKING else PipMood.IDLE,
                    equippedHatId = profile.equippedHatId,
                    equippedScarfStyle = profile.equippedScarfStyle
                )
                Spacer(Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Surface(color = BordeauxSoftTint, shape = RoundedCornerShape(50)) {
                        Text(
                            text = "BEFORE THE TEST • LESSON GUIDE",
                            style = MaterialTheme.typography.labelSmall,
                            color = BordeauxDeep,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                    Text(
                        text = guide.coreRuleTitle,
                        style = MaterialTheme.typography.titleMedium,
                        color = BordeauxPrimary
                    )
                    Text(
                        text = guide.overviewSummary,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }

        // Pattern Formula Box
        Surface(
            shape = RoundedCornerShape(18.dp),
            color = GoldSoftTint,
            border = BorderStroke(1.dp, GoldTertiary),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.AutoMirrored.Rounded.MenuBook, contentDescription = null, tint = Color(0xFF634817), modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(
                        text = "Core Pattern",
                        style = MaterialTheme.typography.labelLarge,
                        color = Color(0xFF634817)
                    )
                }
                Text(
                    text = guide.patternFormula,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }

        // Key Takeaways
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("What to Know First", style = MaterialTheme.typography.titleSmall, color = SageDeep)
                guide.keyTakeaways.forEach { tip ->
                    Row(verticalAlignment = Alignment.Top) {
                        Icon(
                            imageVector = Icons.Rounded.CheckCircle,
                            contentDescription = null,
                            tint = SuccessSage,
                            modifier = Modifier
                                .padding(top = 2.dp)
                                .size(16.dp)
                        )
                        Spacer(Modifier.width(8.dp))
                        Text(tip, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface)
                    }
                }
            }
        }

        // Cultural Note Card
        val culture = guide.culturalNote
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = CreamCard),
            border = BorderStroke(1.2.dp, SageSecondary.copy(alpha = 0.65f)),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("lesson_cultural_note_card")
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Surface(color = SageSoftTint, shape = RoundedCornerShape(50)) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Public,
                                contentDescription = null,
                                tint = SageDeep,
                                modifier = Modifier.size(14.dp)
                            )
                            Text(
                                text = "CULTURAL NOTE • ${culture.region.uppercase()}",
                                style = MaterialTheme.typography.labelSmall,
                                color = SageDeep,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                Text(
                    text = culture.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = BordeauxPrimary
                )
                Text(
                    text = culture.summary,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = GoldSoftTint,
                    border = BorderStroke(1.dp, GoldTertiary.copy(alpha = 0.7f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = culture.etiquetteTip,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFF634817),
                        modifier = Modifier.padding(12.dp)
                    )
                }

                Surface(
                    onClick = { onPlayFrench(culture.frenchPhrase, false) },
                    shape = RoundedCornerShape(14.dp),
                    color = BordeauxSoftTint.copy(alpha = 0.55f),
                    border = BorderStroke(1.dp, BordeauxPrimary.copy(alpha = 0.25f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Text(
                                text = "« ${culture.frenchPhrase} »",
                                style = MaterialTheme.typography.titleSmall,
                                color = BordeauxPrimary
                            )
                            Text(
                                text = culture.ipa,
                                style = MaterialTheme.typography.labelSmall,
                                color = SageDeep
                            )
                            Text(
                                text = culture.englishMeaning,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Spacer(Modifier.width(8.dp))
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                            contentDescription = "Listen to cultural expression",
                            tint = BordeauxPrimary
                        )
                    }
                }
            }
        }

        // Interactive Rule Examples Table (Tap speaker to hear!)
        Text("Building Blocks (Tap to Hear)", style = MaterialTheme.typography.titleMedium, color = BordeauxPrimary)
        guide.patternExamples.forEach { row ->
            Surface(
                onClick = { onPlayFrench(row.left, false) },
                shape = RoundedCornerShape(16.dp),
                color = CreamCard,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text(row.left, style = MaterialTheme.typography.titleSmall, color = BordeauxPrimary)
                        Text(row.right, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface)
                        Text(row.note, style = MaterialTheme.typography.bodySmall, color = SageDeep)
                    }
                    Spacer(Modifier.width(8.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                        contentDescription = "Listen to ${row.left}",
                        tint = BordeauxPrimary
                    )
                }
            }
        }
        Spacer(Modifier.height(8.dp))
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun GuidedPhraseTeachingStep(
    lessonId: String,
    cardIndex: Int,
    card: StudyCard,
    profile: LearnerProfile,
    isPipSpeaking: Boolean,
    isListening: Boolean,
    partialTranscript: String,
    onPlayFrench: (String, Boolean) -> Unit,
    onCaptureFrench: ((String) -> Unit) -> Unit
) {
    val context = LocalContext.current
    val haptic = LocalHapticFeedback.current
    val wordTokens = remember(lessonId, cardIndex) { LessonTeachingEngine.wordBreakdown(card) }

    var selectedToken by remember(lessonId, cardIndex) { mutableStateOf<WordGlossToken?>(null) }
    var hideMeaningForSelfTest by remember(lessonId, cardIndex) { mutableStateOf(false) }
    var lastSpeechScore by remember(lessonId, cardIndex) { mutableStateOf<Int?>(null) }
    var lastWordMatches by remember(lessonId, cardIndex) {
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
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Teach-First Card: Shows French, IPA, AND Meaning together upfront!
        Card(
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = CreamCard),
            border = BorderStroke(1.5.dp, BordeauxPrimary.copy(alpha = 0.5f)),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("teaching_phrase_card")
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(color = BordeauxSoftTint, shape = RoundedCornerShape(50)) {
                        Text(
                            text = "PHRASE TO LEARN",
                            style = MaterialTheme.typography.labelSmall,
                            color = BordeauxDeep,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                    FilterChip(
                        selected = hideMeaningForSelfTest,
                        onClick = { hideMeaningForSelfTest = !hideMeaningForSelfTest },
                        leadingIcon = {
                            Icon(
                                imageVector = if (hideMeaningForSelfTest) Icons.Rounded.Visibility else Icons.Rounded.VisibilityOff,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                        },
                        label = { Text(if (hideMeaningForSelfTest) "Show English" else "Self-Check") },
                        modifier = Modifier.defaultMinSize(minHeight = 48.dp)
                    )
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

                AnimatedVisibility(visible = !hideMeaningForSelfTest) {
                    Surface(
                        color = SageSoftTint.copy(alpha = 0.7f),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = card.english,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = SageDeep,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
                        )
                    }
                }

                AudioPlayButtonRow(
                    frenchText = card.french,
                    onPlayNormal = { onPlayFrench(it, false) },
                    onPlaySlow = { onPlayFrench(it, true) }
                )
            }
        }

        // Interactive Word-by-Word Breakdown
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    text = "Word-by-Word Breakdown (Tap any word)",
                    style = MaterialTheme.typography.titleSmall,
                    color = BordeauxPrimary
                )
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    wordTokens.forEach { token ->
                        val active = selectedToken == token
                        Surface(
                            onClick = {
                                haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                selectedToken = token
                                onPlayFrench(token.word, false)
                            },
                            shape = RoundedCornerShape(12.dp),
                            color = if (active) BordeauxSoftTint else MaterialTheme.colorScheme.surfaceVariant,
                            border = BorderStroke(1.dp, if (active) BordeauxPrimary else MaterialTheme.colorScheme.outline),
                            modifier = Modifier.defaultMinSize(minHeight = 48.dp)
                        ) {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)
                            ) {
                                Text(
                                    text = token.word,
                                    style = MaterialTheme.typography.titleSmall,
                                    color = if (active) BordeauxDeep else MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }

                selectedToken?.let { tok ->
                    Surface(
                        color = GoldSoftTint,
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.dp, GoldTertiary),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "« ${tok.word} » → ${tok.roleOrMeaning}",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = Color(0xFF634817),
                            modifier = Modifier.padding(10.dp)
                        )
                    }
                }
            }
        }

        // Pip's Rule & Culture Note
        Surface(
            shape = RoundedCornerShape(20.dp),
            color = BordeauxSoftTint.copy(alpha = 0.55f),
            border = BorderStroke(1.dp, BordeauxPrimary.copy(alpha = 0.35f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.padding(14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                PipMascot(
                    size = 64.dp,
                    mood = when {
                        isListening -> PipMood.LISTENING
                        isPipSpeaking -> PipMood.SPEAKING
                        lastSpeechScore != null && lastSpeechScore!! >= 70 -> PipMood.CELEBRATING
                        else -> PipMood.IDLE
                    },
                    equippedHatId = profile.equippedHatId,
                    equippedScarfStyle = profile.equippedScarfStyle
                )
                Spacer(Modifier.width(10.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Rounded.Lightbulb, contentDescription = null, tint = BordeauxPrimary, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Why French Says It This Way", style = MaterialTheme.typography.labelLarge, color = BordeauxPrimary)
                    }
                    Spacer(Modifier.height(2.dp))
                    Text(card.tip, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface)
                }
            }
        }

        // Low-Pressure Speaking Practice
        Surface(
            shape = RoundedCornerShape(20.dp),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Practice Pronunciation (Optional)", style = MaterialTheme.typography.titleSmall, color = SageDeep)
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
                        text = if (isListening) "Listening…" else "Say It Aloud with Pip",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
        Spacer(Modifier.height(8.dp))
    }
}

@Composable
private fun DialogueContextStep(
    guide: LessonTeachingGuide,
    profile: LearnerProfile,
    isPipSpeaking: Boolean,
    onPlayFrench: (String, Boolean) -> Unit
) {
    var showTranslations by remember(guide.lessonId) { mutableStateOf(true) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = SageSoftTint.copy(alpha = 0.7f)),
            border = BorderStroke(1.dp, SageSecondary),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                PipMascot(
                    size = 76.dp,
                    mood = if (isPipSpeaking) PipMood.SPEAKING else PipMood.CELEBRATING,
                    equippedHatId = profile.equippedHatId,
                    equippedScarfStyle = profile.equippedScarfStyle
                )
                Spacer(Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Rounded.Forum, contentDescription = null, tint = SageDeep, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text(guide.dialogueTitle, style = MaterialTheme.typography.titleMedium, color = SageDeep)
                    }
                    Text(
                        text = "Hear how everything you just learned fits into a real conversation before your quiz.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedButton(
                onClick = {
                    val fullText = guide.dialogueLines.joinToString(" ... ") { it.french }
                    onPlayFrench(fullText, false)
                },
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
            ) {
                Icon(Icons.Rounded.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(4.dp))
                Text("Listen to Full Scene")
            }
            FilterChip(
                selected = showTranslations,
                onClick = { showTranslations = !showTranslations },
                label = { Text(if (showTranslations) "English On" else "French Only") },
                modifier = Modifier.defaultMinSize(minHeight = 48.dp)
            )
        }

        guide.dialogueLines.forEach { line ->
            val isUser = line.speaker == "Vous"
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = if (isUser) BordeauxSoftTint.copy(alpha = 0.7f) else CreamCard,
                border = BorderStroke(
                    1.dp,
                    if (isUser) BordeauxPrimary.copy(alpha = 0.45f) else MaterialTheme.colorScheme.outline
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onPlayFrench(line.french, false) }
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = if (isUser) "Vous (You)" else "Pip",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = if (isUser) BordeauxPrimary else SageDeep
                        )
                        Text(
                            text = line.french,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        AnimatedVisibility(visible = showTranslations) {
                            Text(
                                text = line.english,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                    IconButton(onClick = { onPlayFrench(line.french, false) }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                            contentDescription = "Listen to line",
                            tint = if (isUser) BordeauxPrimary else SageDeep
                        )
                    }
                }
            }
        }

        Surface(
            color = GoldSoftTint,
            shape = RoundedCornerShape(16.dp),
            border = BorderStroke(1.dp, GoldTertiary),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Rounded.AutoAwesome, contentDescription = null, tint = Color(0xFF634817))
                Spacer(Modifier.width(8.dp))
                Text(
                    text = "Ready? Next up is your interactive lesson test (sentence builder, matching, speaking & checkups).",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color(0xFF634817)
                )
            }
        }
        Spacer(Modifier.height(8.dp))
    }
}

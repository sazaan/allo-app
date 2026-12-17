package com.example.ui.components

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.Keyboard
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.example.data.InteractiveChallengeBuilder
import com.example.model.AssessmentQuestion
import com.example.ui.theme.BordeauxDeep
import com.example.ui.theme.BordeauxPrimary
import com.example.ui.theme.BordeauxSoftTint
import com.example.ui.theme.CreamCard
import com.example.ui.theme.ErrorCrimson
import com.example.ui.theme.GoldSoftTint
import com.example.ui.theme.GoldTertiary
import com.example.ui.theme.SageDeep
import com.example.ui.theme.SageSecondary
import com.example.ui.theme.SageSoftTint
import com.example.ui.theme.SuccessSage
import kotlinx.coroutines.delay
import kotlin.random.Random

@Composable
fun TactileButton3D(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    containerColor: Color = BordeauxPrimary,
    lipColor: Color = BordeauxDeep,
    contentColor: Color = CreamCard,
    borderColor: Color? = null,
    cornerRadius: Dp = 18.dp,
    lipHeight: Dp = 4.dp,
    content: @Composable RowScope.() -> Unit
) {
    val haptic = LocalHapticFeedback.current
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val pressOffset by animateDpAsState(
        targetValue = if (pressed && enabled) lipHeight - 1.dp else 0.dp,
        label = "tactilePressOffset"
    )

    val effectiveFace = if (enabled) containerColor else containerColor.copy(alpha = 0.45f)
    val effectiveLip = if (enabled) lipColor else lipColor.copy(alpha = 0.35f)
    val effectiveContent = if (enabled) contentColor else contentColor.copy(alpha = 0.7f)

    Box(
        modifier = modifier
            .defaultMinSize(minHeight = 48.dp + lipHeight)
            .padding(bottom = lipHeight)
    ) {
        // Bottom 3D lip shadow
        Surface(
            modifier = Modifier
                .matchParentSize()
                .offset(y = lipHeight),
            shape = RoundedCornerShape(cornerRadius),
            color = effectiveLip
        ) {}

        // Top tactile face
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .defaultMinSize(minHeight = 48.dp)
                .offset(y = pressOffset)
                .clip(RoundedCornerShape(cornerRadius))
                .clickable(
                    interactionSource = interactionSource,
                    indication = null,
                    enabled = enabled,
                    onClick = {
                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                        onClick()
                    }
                ),
            shape = RoundedCornerShape(cornerRadius),
            color = effectiveFace,
            border = borderColor?.let { BorderStroke(1.5.dp, it) }
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                androidx.compose.runtime.CompositionLocalProvider(
                    androidx.compose.material3.LocalContentColor provides effectiveContent
                ) {
                    content()
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun WordBankChallengeBody(
    question: AssessmentQuestion,
    answerChecked: Boolean,
    onPlayAudio: (String, Boolean) -> Unit,
    onSubmitResult: (Boolean) -> Unit
) {
    val haptic = LocalHapticFeedback.current
    val bankTokens = remember(question.id) {
        InteractiveChallengeBuilder.buildShuffledWordBank(
            correctTokens = question.wordBankTokens,
            distractors = question.distractorTokens,
            seed = question.id.hashCode()
        )
    }
    val selectedIndices = remember(question.id) { mutableStateListOf<Int>() }

    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        if (!question.frenchAudioPrompt.isNullOrBlank()) {
            AudioPlayButtonRow(
                frenchText = question.frenchAudioPrompt,
                onPlayNormal = { onPlayAudio(it, false) },
                onPlaySlow = { onPlayAudio(it, true) }
            )
        }

        // Answer Tray
        Surface(
            shape = RoundedCornerShape(20.dp),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(
                width = 1.5.dp,
                color = when {
                    !answerChecked -> MaterialTheme.colorScheme.outline
                    selectedIndices.map { bankTokens[it] } == question.wordBankTokens -> SuccessSage
                    else -> ErrorCrimson
                }
            ),
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 84.dp)
                .testTag("word_bank_answer_tray")
        ) {
            if (selectedIndices.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    contentAlignment = Alignment.CenterStart
                ) {
                    Text(
                        text = "Tap word tiles below to build the French phrase…",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            } else {
                FlowRow(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    selectedIndices.forEachIndexed { pos, bankIdx ->
                        WordTileChip(
                            text = bankTokens[bankIdx],
                            selectedStyle = true,
                            enabled = !answerChecked,
                            onClick = {
                                haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                selectedIndices.removeAt(pos)
                            },
                            modifier = Modifier.testTag("word_tray_chip_$pos")
                        )
                    }
                }
            }
        }

        // Scrambled Word Bank
        FlowRow(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            bankTokens.forEachIndexed { idx, token ->
                val isPlaced = idx in selectedIndices
                if (isPlaced) {
                    // Ghost slot preserves Duolingo-like grid stability
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)),
                        modifier = Modifier.defaultMinSize(minHeight = 48.dp)
                    ) {
                        Text(
                            text = token,
                            style = MaterialTheme.typography.titleSmall,
                            color = Color.Transparent,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp)
                        )
                    }
                } else {
                    WordTileChip(
                        text = token,
                        selectedStyle = false,
                        enabled = !answerChecked,
                        onClick = {
                            haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                            selectedIndices.add(idx)
                        },
                        modifier = Modifier.testTag("word_bank_chip_$idx")
                    )
                }
            }
        }

        if (!answerChecked) {
            TactileButton3D(
                onClick = {
                    val built = selectedIndices.map { bankTokens[it] }
                    val normalizedBuilt = InteractiveChallengeBuilder.normalizeFrenchForCompare(built.joinToString(" "))
                    val normalizedTarget = InteractiveChallengeBuilder.normalizeFrenchForCompare(question.wordBankTokens.joinToString(" "))
                    onSubmitResult(normalizedBuilt == normalizedTarget)
                },
                enabled = selectedIndices.isNotEmpty(),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("check_word_bank_button")
            ) {
                Text("Check Sentence", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
            }
        } else {
            Surface(
                color = SageSoftTint.copy(alpha = 0.5f),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Target: « ${question.wordBankTokens.joinToString(" ")} »",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = SageDeep,
                    modifier = Modifier.padding(12.dp)
                )
            }
        }
    }
}

@Composable
private fun WordTileChip(
    text: String,
    selectedStyle: Boolean,
    enabled: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val bg = if (selectedStyle) BordeauxSoftTint else CreamCard
    val border = if (selectedStyle) BordeauxPrimary else MaterialTheme.colorScheme.outline
    val textColor = if (selectedStyle) BordeauxDeep else MaterialTheme.colorScheme.onSurface
    val lip = if (selectedStyle) BordeauxPrimary.copy(alpha = 0.45f) else MaterialTheme.colorScheme.outline

    Box(modifier = modifier.padding(bottom = 3.dp)) {
        Surface(
            modifier = Modifier
                .matchParentSize()
                .offset(y = 3.dp),
            shape = RoundedCornerShape(14.dp),
            color = lip
        ) {}
        Surface(
            onClick = onClick,
            enabled = enabled,
            shape = RoundedCornerShape(14.dp),
            color = bg,
            border = BorderStroke(1.5.dp, border),
            modifier = Modifier.defaultMinSize(minHeight = 48.dp)
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp)
            ) {
                Text(
                    text = text,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                    color = textColor
                )
            }
        }
    }
}

@Composable
fun MatchPairsChallengeBody(
    question: AssessmentQuestion,
    answerChecked: Boolean,
    onSubmitResult: (Boolean) -> Unit
) {
    val haptic = LocalHapticFeedback.current
    val pairs = question.matchPairs
    val rightOrder = remember(question.id) {
        pairs.indices.toList().shuffled(Random(question.id.hashCode() + 31))
    }

    var selectedLeft by remember(question.id) { mutableStateOf<Int?>(null) }
    var selectedRight by remember(question.id) { mutableStateOf<Int?>(null) }
    var matchedIndices by remember(question.id) { mutableStateOf<Set<Int>>(emptySet()) }
    var mismatchPair by remember(question.id) { mutableStateOf<Pair<Int, Int>?>(null) }
    var mistakes by remember(question.id) { mutableIntStateOf(0) }

    LaunchedEffect(mismatchPair) {
        if (mismatchPair != null) {
            delay(480L)
            mismatchPair = null
            selectedLeft = null
            selectedRight = null
        }
    }

    fun evaluateSelection(left: Int?, right: Int?) {
        if (left == null || right == null) return
        if (left == right) {
            haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
            val updated = matchedIndices + left
            matchedIndices = updated
            selectedLeft = null
            selectedRight = null
            if (updated.size == pairs.size && !answerChecked) {
                onSubmitResult(mistakes <= 2)
            }
        } else {
            haptic.performHapticFeedback(HapticFeedbackType.LongPress)
            mistakes += 1
            mismatchPair = left to right
        }
    }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Matched ${matchedIndices.size} / ${pairs.size}",
                style = MaterialTheme.typography.labelLarge,
                color = SageDeep
            )
            if (mistakes > 0) {
                Text(
                    text = "$mistakes slip${if (mistakes == 1) "" else "s"}",
                    style = MaterialTheme.typography.labelMedium,
                    color = GoldTertiary
                )
            }
        }

        pairs.indices.forEach { rowIdx ->
            val leftPairIdx = rowIdx
            val rightPairIdx = rightOrder[rowIdx]

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                MatchTile(
                    label = pairs[leftPairIdx].first,
                    isMatched = leftPairIdx in matchedIndices,
                    isSelected = selectedLeft == leftPairIdx,
                    isMismatch = mismatchPair?.first == leftPairIdx,
                    enabled = !answerChecked && leftPairIdx !in matchedIndices && mismatchPair == null,
                    onClick = {
                        val nextLeft = if (selectedLeft == leftPairIdx) null else leftPairIdx
                        selectedLeft = nextLeft
                        evaluateSelection(nextLeft, selectedRight)
                    },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("match_left_$leftPairIdx")
                )

                MatchTile(
                    label = pairs[rightPairIdx].second,
                    isMatched = rightPairIdx in matchedIndices,
                    isSelected = selectedRight == rightPairIdx,
                    isMismatch = mismatchPair?.second == rightPairIdx,
                    enabled = !answerChecked && rightPairIdx !in matchedIndices && mismatchPair == null,
                    onClick = {
                        val nextRight = if (selectedRight == rightPairIdx) null else rightPairIdx
                        selectedRight = nextRight
                        evaluateSelection(selectedLeft, nextRight)
                    },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("match_right_$rightPairIdx")
                )
            }
        }
    }
}

@Composable
private fun MatchTile(
    label: String,
    isMatched: Boolean,
    isSelected: Boolean,
    isMismatch: Boolean,
    enabled: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val bg = when {
        isMismatch -> Color(0xFFFBE6E8)
        isMatched -> SageSoftTint.copy(alpha = 0.7f)
        isSelected -> BordeauxSoftTint
        else -> CreamCard
    }
    val border = when {
        isMismatch -> ErrorCrimson
        isMatched -> SuccessSage.copy(alpha = 0.5f)
        isSelected -> BordeauxPrimary
        else -> MaterialTheme.colorScheme.outline
    }
    val textColor = when {
        isMatched -> SageDeep.copy(alpha = 0.65f)
        isMismatch -> ErrorCrimson
        isSelected -> BordeauxDeep
        else -> MaterialTheme.colorScheme.onSurface
    }

    Surface(
        onClick = onClick,
        enabled = enabled,
        shape = RoundedCornerShape(16.dp),
        color = bg,
        border = BorderStroke(if (isSelected || isMismatch) 2.dp else 1.2.dp, border),
        modifier = modifier.heightIn(min = 58.dp)
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 10.dp)
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                color = textColor,
                textAlign = TextAlign.Center
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SpeakRepeatChallengeBody(
    question: AssessmentQuestion,
    answerChecked: Boolean,
    isListening: Boolean,
    partialTranscript: String,
    onPlayAudio: (String, Boolean) -> Unit,
    onCaptureSpeech: (((String) -> Unit) -> Unit)?,
    onSubmitResult: (Boolean) -> Unit
) {
    val context = LocalContext.current
    val haptic = LocalHapticFeedback.current
    val targetFrench = question.speakTargetFrench ?: question.frenchAudioPrompt.orEmpty()

    var lastHeard by remember(question.id) { mutableStateOf("") }
    var lastScore by remember(question.id) { mutableStateOf<Int?>(null) }
    var wordMatches by remember(question.id) {
        mutableStateOf<List<Pair<String, Boolean>>>(emptyList())
    }
    var showTypeFallback by remember(question.id) { mutableStateOf(false) }
    var typedText by remember(question.id) { mutableStateOf("") }

    fun evaluateAttempt(spoken: String) {
        lastHeard = spoken
        val (score, words) = InteractiveChallengeBuilder.scoreSpokenMatch(targetFrench, spoken)
        lastScore = score
        wordMatches = words
        if (score >= 60) {
            haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
            onSubmitResult(true)
        } else {
            haptic.performHapticFeedback(HapticFeedbackType.LongPress)
        }
    }

    val permLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            onCaptureSpeech?.invoke { heard -> evaluateAttempt(heard) }
        }
    }

    val pulseTransition = rememberInfiniteTransition(label = "micPulse")
    val pulseScale by pulseTransition.animateFloat(
        initialValue = 1f,
        targetValue = if (isListening) 1.07f else 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(550),
            repeatMode = RepeatMode.Reverse
        ),
        label = "micScale"
    )

    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = CreamCard),
            border = BorderStroke(1.5.dp, BordeauxPrimary.copy(alpha = 0.45f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Surface(color = BordeauxSoftTint, shape = RoundedCornerShape(50)) {
                    Text(
                        text = "FALOU VOICE CHALLENGE",
                        style = MaterialTheme.typography.labelSmall,
                        color = BordeauxDeep,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }

                if (wordMatches.isEmpty()) {
                    Text(
                        text = targetFrench,
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                } else {
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        wordMatches.forEach { (word, hit) ->
                            Surface(
                                color = if (hit) SageSoftTint else GoldSoftTint,
                                shape = RoundedCornerShape(10.dp),
                                border = BorderStroke(1.dp, if (hit) SuccessSage else GoldTertiary)
                            ) {
                                Text(
                                    text = word,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = if (hit) SageDeep else Color(0xFF634817),
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                        }
                    }
                }

                if (!question.speakTargetIpa.isNullOrBlank()) {
                    Text(
                        text = question.speakTargetIpa,
                        style = MaterialTheme.typography.bodyMedium,
                        color = SageDeep
                    )
                }

                AudioPlayButtonRow(
                    frenchText = targetFrench,
                    onPlayNormal = { onPlayAudio(it, false) },
                    onPlaySlow = { onPlayAudio(it, true) }
                )
            }
        }

        if (isListening || partialTranscript.isNotBlank()) {
            Surface(
                color = SageSoftTint,
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(1.dp, SageSecondary),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Rounded.GraphicEq, contentDescription = null, tint = SageDeep)
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = partialTranscript.ifBlank { "Listening in French… speak clearly" },
                        style = MaterialTheme.typography.bodyMedium,
                        color = SageDeep
                    )
                }
            }
        }

        if (lastScore != null && !answerChecked) {
            Surface(
                color = GoldSoftTint,
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(1.dp, GoldTertiary),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "Heard « $lastHeard » (${lastScore}% match)",
                        style = MaterialTheme.typography.titleSmall,
                        color = Color(0xFF634817)
                    )
                    Text(
                        text = "Tap the mic to try once more, or continue below.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        if (!answerChecked && onCaptureSpeech != null) {
            TactileButton3D(
                onClick = {
                    val hasPerm = ContextCompat.checkSelfPermission(
                        context,
                        Manifest.permission.RECORD_AUDIO
                    ) == PackageManager.PERMISSION_GRANTED
                    if (hasPerm) {
                        onCaptureSpeech.invoke { heard -> evaluateAttempt(heard) }
                    } else {
                        permLauncher.launch(Manifest.permission.RECORD_AUDIO)
                    }
                },
                containerColor = if (isListening) SageDeep else BordeauxPrimary,
                lipColor = if (isListening) Color(0xFF284333) else BordeauxDeep,
                modifier = Modifier
                    .fillMaxWidth()
                    .scale(pulseScale)
                    .testTag("speak_challenge_mic_button")
            ) {
                Icon(
                    imageVector = if (lastScore != null && !isListening) Icons.Rounded.Refresh else Icons.Rounded.Mic,
                    contentDescription = null
                )
                Spacer(Modifier.width(8.dp))
                Text(
                    text = when {
                        isListening -> "Listening in French…"
                        lastScore != null -> "Try Speaking Again"
                        else -> "Tap & Speak in French"
                    },
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        if (!answerChecked) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                TextButton(
                    onClick = { showTypeFallback = !showTypeFallback },
                    modifier = Modifier.heightIn(min = 48.dp)
                ) {
                    Icon(Icons.Rounded.Keyboard, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(if (showTypeFallback) "Hide Keyboard" else "Type Instead")
                }
                TextButton(
                    onClick = { onSubmitResult(true) },
                    modifier = Modifier
                        .heightIn(min = 48.dp)
                        .testTag("skip_speak_challenge_button")
                ) {
                    Text("Can't speak now")
                }
            }

            AnimatedVisibility(visible = showTypeFallback) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = typedText,
                        onValueChange = { typedText = it },
                        label = { Text("Type the French phrase") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedButton(
                        onClick = { evaluateAttempt(typedText) },
                        enabled = typedText.isNotBlank(),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                    ) {
                        Icon(Icons.Rounded.CheckCircle, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Check Typed Phrase")
                    }
                }
            }
        }
    }
}

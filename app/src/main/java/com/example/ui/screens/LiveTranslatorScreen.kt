package com.example.ui.screens

import android.Manifest
import android.content.pm.PackageManager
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.automirrored.rounded.VolumeOff
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.DeleteSweep
import androidx.compose.material.icons.rounded.Keyboard
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.SlowMotionVideo
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.model.DailyAiQuotaStatus
import com.example.model.LearnerProfile
import com.example.model.LiveTranslationTurn
import com.example.ui.components.PipMascot
import com.example.ui.components.PipMood
import com.example.ui.components.QuotaRemainingPill
import com.example.ui.theme.BordeauxDeep
import com.example.ui.theme.BordeauxPrimary
import com.example.ui.theme.BordeauxSoftTint
import com.example.ui.theme.CreamCard
import com.example.ui.theme.GoldSoftTint
import com.example.ui.theme.SageDeep
import com.example.ui.theme.SageSoftTint
import com.example.ui.viewmodel.LiveTranslatorViewModel

@Composable
fun LiveTranslatorScreen(
    viewModel: LiveTranslatorViewModel,
    profile: LearnerProfile,
    isListening: Boolean,
    isPipSpeaking: Boolean,
    partialTranscript: String,
    audioError: String?,
    quotaStatus: DailyAiQuotaStatus? = null,
    onQuotaConsumed: () -> Unit = {},
    onUpgradeClick: () -> Unit = {}
) {
    val context = LocalContext.current
    val turns by viewModel.turns.collectAsStateWithLifecycle()
    val isTranslating by viewModel.isTranslating.collectAsStateWithLifecycle()
    val activeSourceIsFrench by viewModel.activeSourceIsFrench.collectAsStateWithLifecycle()
    val autoSpeak by viewModel.autoSpeakOutput.collectAsStateWithLifecycle()
    val vmError by viewModel.errorMessage.collectAsStateWithLifecycle()

    var showKeyboard by remember { mutableStateOf(false) }
    var typedInput by remember { mutableStateOf("") }
    var pendingVoiceFrench by remember { mutableStateOf(false) }

    val listState = rememberLazyListState()
    LaunchedEffect(turns.size) {
        if (turns.isNotEmpty()) {
            listState.animateScrollToItem(turns.lastIndex)
        }
    }

    fun tryTranslate(raw: String, sourceIsFrench: Boolean, clearInput: Boolean = false) {
        if (quotaStatus != null && !quotaStatus.isAllowed) {
            onUpgradeClick()
            return
        }
        viewModel.translateText(raw, sourceIsFrench)
        onQuotaConsumed()
        if (clearInput) typedInput = ""
    }

    val micPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            onQuotaConsumed()
            viewModel.startVoiceTurn(pendingVoiceFrench)
        } else {
            showKeyboard = true
        }
    }

    fun triggerVoice(sourceIsFrench: Boolean) {
        if (isListening) {
            viewModel.stopVoiceTurn()
            return
        }
        if (quotaStatus != null && !quotaStatus.isAllowed) {
            onUpgradeClick()
            return
        }
        pendingVoiceFrench = sourceIsFrench
        val hasPerm = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.RECORD_AUDIO
        ) == PackageManager.PERMISSION_GRANTED
        if (hasPerm) {
            onQuotaConsumed()
            viewModel.startVoiceTurn(sourceIsFrench)
        } else {
            micPermissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
        }
    }

    val pipMood = when {
        isListening -> PipMood.LISTENING
        isPipSpeaking -> PipMood.SPEAKING
        else -> PipMood.IDLE
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .imePadding()
    ) {
        // Airy Minimal Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 20.dp, top = 12.dp, end = 12.dp, bottom = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            PipMascot(
                size = 52.dp,
                mood = pipMood,
                equippedHatId = profile.equippedHatId,
                equippedScarfStyle = profile.equippedScarfStyle
            )
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Live Translator",
                    style = MaterialTheme.typography.headlineMedium,
                    color = BordeauxPrimary
                )
                Text(
                    text = when {
                        isListening -> if (activeSourceIsFrench) "Listening in French..." else "Listening in English..."
                        isTranslating -> "Pip is translating..."
                        else -> "EN ↔ FR voice & IPA notes"
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            IconButton(onClick = { viewModel.setAutoSpeak(!autoSpeak) }) {
                Icon(
                    imageVector = if (autoSpeak) Icons.AutoMirrored.Rounded.VolumeUp else Icons.AutoMirrored.Rounded.VolumeOff,
                    contentDescription = if (autoSpeak) "Auto-voice on" else "Auto-voice off",
                    tint = if (autoSpeak) SageDeep else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            if (turns.isNotEmpty()) {
                IconButton(onClick = viewModel::clearConversation) {
                    Icon(
                        imageVector = Icons.Rounded.DeleteSweep,
                        contentDescription = "Clear conversation"
                    )
                }
            }
        }
        HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.7f))

        if (quotaStatus != null && !quotaStatus.isPro) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.End
            ) {
                QuotaRemainingPill(
                    status = quotaStatus,
                    onUpgradeClick = onUpgradeClick,
                    testTag = "translator_quota_pill"
                )
            }
        }

        // Combined Error Banner
        val activeError = vmError ?: audioError
        AnimatedVisibility(visible = activeError != null) {
            Surface(
                color = MaterialTheme.colorScheme.errorContainer,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 6.dp),
                shape = RoundedCornerShape(14.dp)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = activeError.orEmpty(),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onErrorContainer,
                        modifier = Modifier.weight(1f)
                    )
                    OutlinedButton(onClick = viewModel::clearError) {
                        Text("Dismiss")
                    }
                }
            }
        }

        // Live Partial Voice Transcript Pill
        AnimatedVisibility(visible = isListening || partialTranscript.isNotBlank() || isTranslating) {
            Surface(
                color = if (activeSourceIsFrench) BordeauxSoftTint else SageSoftTint,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 8.dp)
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (isTranslating) {
                        CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp)
                        Spacer(Modifier.width(10.dp))
                        Text("Translating with IPA...", style = MaterialTheme.typography.bodyMedium)
                    } else {
                        Icon(Icons.Rounded.Mic, contentDescription = null, tint = BordeauxPrimary)
                        Spacer(Modifier.width(8.dp))
                        Text(
                            text = partialTranscript.ifBlank {
                                if (activeSourceIsFrench) "Parlez français maintenant..." else "Speak English now..."
                            },
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }
        }

        // Conversation Dialogue Feed
        LazyColumn(
            state = listState,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            if (turns.isEmpty()) {
                item {
                    EmptyTranslatorState(
                        onTryExample = { en -> tryTranslate(en, sourceIsFrench = false, clearInput = false) }
                    )
                }
            } else {
                items(turns, key = { it.id }) { turn ->
                    LiveTurnBubble(
                        turn = turn,
                        onReplayNormal = { viewModel.replayFrenchForTurn(turn, slow = false) },
                        onReplaySlow = { viewModel.replayFrenchForTurn(turn, slow = true) },
                        onBookmark = { viewModel.toggleBookmarkTurn(turn) }
                    )
                }
            }
        }

        // Optional Keyboard Input Bar
        AnimatedVisibility(visible = showKeyboard) {
            Surface(
                color = CreamCard,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp)) {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        FilterChip(
                            selected = !activeSourceIsFrench,
                            onClick = { viewModel.setActiveDirection(false) },
                            label = { Text("EN → FR") },
                            modifier = Modifier.height(48.dp)
                        )
                        FilterChip(
                            selected = activeSourceIsFrench,
                            onClick = { viewModel.setActiveDirection(true) },
                            label = { Text("FR → EN") },
                            modifier = Modifier.height(48.dp)
                        )
                    }
                    Spacer(Modifier.height(6.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        OutlinedTextField(
                            value = typedInput,
                            onValueChange = { typedInput = it },
                            placeholder = {
                                Text(
                                    if (activeSourceIsFrench) "Écrivez en français..."
                                    else "Type in English..."
                                )
                            },
                            singleLine = true,
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier
                                .weight(1f)
                                .testTag("live_translator_text_input")
                        )
                        Spacer(Modifier.width(8.dp))
                        Button(
                            onClick = {
                                val txt = typedInput.trim()
                                if (txt.isNotEmpty()) {
                                    tryTranslate(txt, activeSourceIsFrench, clearInput = true)
                                }
                            },
                            enabled = !isTranslating && typedInput.isNotBlank(),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .height(54.dp)
                                .testTag("live_translator_send_button")
                        ) {
                            Icon(Icons.AutoMirrored.Rounded.Send, contentDescription = "Translate text")
                        }
                    }
                }
            }
        }

        // Dual Microphone Voice Dock
        Surface(
            color = CreamCard,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = { triggerVoice(sourceIsFrench = false) },
                    enabled = !isTranslating,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isListening && !activeSourceIsFrench) MaterialTheme.colorScheme.error else SageDeep
                    ),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(52.dp)
                        .testTag("speak_english_button")
                ) {
                    Icon(
                        imageVector = if (isListening && !activeSourceIsFrench) Icons.Rounded.Stop else Icons.Rounded.Mic,
                        contentDescription = null
                    )
                    Spacer(Modifier.width(6.dp))
                    Text(
                        text = if (isListening && !activeSourceIsFrench) "Stop" else "Speak EN",
                        maxLines = 1
                    )
                }

                Button(
                    onClick = { triggerVoice(sourceIsFrench = true) },
                    enabled = !isTranslating,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isListening && activeSourceIsFrench) MaterialTheme.colorScheme.error else BordeauxPrimary
                    ),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(52.dp)
                        .testTag("speak_french_button")
                ) {
                    Icon(
                        imageVector = if (isListening && activeSourceIsFrench) Icons.Rounded.Stop else Icons.Rounded.Mic,
                        contentDescription = null
                    )
                    Spacer(Modifier.width(6.dp))
                    Text(
                        text = if (isListening && activeSourceIsFrench) "Stop" else "Parler FR",
                        maxLines = 1
                    )
                }

                IconButton(
                    onClick = { showKeyboard = !showKeyboard },
                    modifier = Modifier
                        .size(48.dp)
                        .testTag("toggle_translator_keyboard_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Keyboard,
                        contentDescription = "Toggle typed input",
                        tint = if (showKeyboard) BordeauxPrimary else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Composable
private fun EmptyTranslatorState(
    onTryExample: (String) -> Unit
) {
    val starterPhrases = listOf(
        "Could you recommend a quiet café nearby?",
        "I would like to schedule an appointment for tomorrow morning.",
        "How long have you lived in Montreal?"
    )
    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = CreamCard),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(
                text = "Bilingual Voice Coach",
                style = MaterialTheme.typography.titleLarge,
                color = BordeauxPrimary
            )
            Text(
                text = "Tap a mic below or try a starter phrase for translation, IPA & grammar notes.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            starterPhrases.forEach { phrase ->
                Surface(
                    onClick = { onTryExample(phrase) },
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "« $phrase »",
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.padding(14.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun LiveTurnBubble(
    turn: LiveTranslationTurn,
    onReplayNormal: () -> Unit,
    onReplaySlow: () -> Unit,
    onBookmark: () -> Unit
) {
    val isFrenchResult = !turn.isFromFrench
    val container = if (isFrenchResult) CreamCard else SageSoftTint.copy(alpha = 0.6f)

    Card(
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = container),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(start = 16.dp, top = 14.dp, end = 12.dp, bottom = 8.dp)) {
            Surface(
                color = if (isFrenchResult) BordeauxSoftTint else CreamCard,
                shape = RoundedCornerShape(50)
            ) {
                Text(
                    text = if (turn.isFromFrench) "FR → EN • ${turn.formality}" else "EN → FR • ${turn.formality}",
                    style = MaterialTheme.typography.labelSmall,
                    color = BordeauxDeep,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                )
            }

            Spacer(Modifier.height(8.dp))
            Text(
                text = turn.originalText,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = turn.translatedText,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )

            if (turn.ipaGuide.isNotBlank()) {
                Spacer(Modifier.height(4.dp))
                Text(
                    text = turn.ipaGuide,
                    style = MaterialTheme.typography.bodySmall,
                    color = SageDeep
                )
            }

            if (turn.grammarNote.isNotBlank()) {
                Spacer(Modifier.height(8.dp))
                Surface(
                    color = GoldSoftTint,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = turn.grammarNote,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.padding(10.dp)
                    )
                }
            }

            Spacer(Modifier.height(4.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onReplayNormal) {
                    Icon(
                        Icons.AutoMirrored.Rounded.VolumeUp,
                        contentDescription = "Listen at normal speed",
                        tint = BordeauxPrimary,
                        modifier = Modifier.size(20.dp)
                    )
                }
                IconButton(onClick = onReplaySlow) {
                    Icon(
                        Icons.Rounded.SlowMotionVideo,
                        contentDescription = "Listen slowly",
                        tint = SageDeep,
                        modifier = Modifier.size(20.dp)
                    )
                }
                Spacer(Modifier.weight(1f))
                IconButton(onClick = onBookmark) {
                    Icon(
                        imageVector = if (turn.saved) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                        contentDescription = "Save phrase to phrasebook",
                        tint = BordeauxPrimary,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }
    }
}

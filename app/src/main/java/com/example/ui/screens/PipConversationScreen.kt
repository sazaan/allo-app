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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.SlowMotionVideo
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.Translate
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
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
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
import com.example.model.LearnerProfile
import com.example.model.PipChatMessage
import com.example.model.PipConversationScenario
import com.example.ui.components.PipMascot
import com.example.ui.components.PipMood
import com.example.ui.theme.BordeauxDeep
import com.example.ui.theme.BordeauxPrimary
import com.example.ui.theme.BordeauxSoftTint
import com.example.ui.theme.CreamCard
import com.example.ui.theme.GoldSoftTint
import com.example.ui.theme.GoldTertiary
import com.example.ui.theme.SageDeep
import com.example.ui.theme.SageSoftTint
import com.example.ui.viewmodel.PipChatViewModel

@Composable
fun PipConversationView(
    viewModel: PipChatViewModel,
    profile: LearnerProfile,
    isListening: Boolean,
    isPipSpeaking: Boolean,
    partialTranscript: String,
    audioError: String?,
    onPlayFrench: (String, Boolean) -> Unit
) {
    val context = LocalContext.current
    val scenario by viewModel.scenario.collectAsStateWithLifecycle()
    val cefrBand by viewModel.cefrBand.collectAsStateWithLifecycle()
    val autoSpeak by viewModel.autoSpeak.collectAsStateWithLifecycle()
    val messages by viewModel.messages.collectAsStateWithLifecycle()
    val isSending by viewModel.isSending.collectAsStateWithLifecycle()
    val vmError by viewModel.errorMessage.collectAsStateWithLifecycle()

    var draft by remember { mutableStateOf("") }
    val listState = rememberLazyListState()

    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) {
            listState.animateScrollToItem(messages.lastIndex)
        }
    }

    val micPermLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) viewModel.startVoiceTurn()
    }

    fun onMicPressed() {
        if (isListening) {
            viewModel.stopVoiceTurn()
            return
        }
        val hasPerm = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.RECORD_AUDIO
        ) == PackageManager.PERMISSION_GRANTED
        if (hasPerm) viewModel.startVoiceTurn() else micPermLauncher.launch(Manifest.permission.RECORD_AUDIO)
    }

    val latestSuggestions = remember(messages) {
        messages.lastOrNull { it.isFromPip }?.suggestedReplies ?: emptyList()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .imePadding()
    ) {
        // Scenario & Level Header
        Surface(
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)),
            shape = RoundedCornerShape(20.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        ) {
            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    PipMascot(
                        size = 54.dp,
                        mood = when {
                            isListening -> PipMood.LISTENING
                            isPipSpeaking -> PipMood.SPEAKING
                            else -> PipMood.IDLE
                        },
                        equippedHatId = profile.equippedHatId,
                        equippedScarfStyle = profile.equippedScarfStyle
                    )
                    Spacer(Modifier.width(10.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Parlez avec Pip ($cefrBand)",
                            style = MaterialTheme.typography.titleMedium,
                            color = BordeauxPrimary
                        )
                        Text(
                            text = if (isSending) "Pip is thinking..." else scenario.description,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Switch(checked = autoSpeak, onCheckedChange = viewModel::setAutoSpeak)
                        Text("Voice", style = MaterialTheme.typography.labelSmall)
                    }
                    IconButton(onClick = viewModel::resetConversation) {
                        Icon(Icons.Rounded.Refresh, contentDescription = "Restart conversation")
                    }
                }

                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(PipConversationScenario.entries) { item ->
                        FilterChip(
                            selected = item == scenario,
                            onClick = { viewModel.selectScenario(item) },
                            label = { Text(item.title, maxLines = 1) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = BordeauxPrimary,
                                selectedLabelColor = CreamCard
                            ),
                            modifier = Modifier
                                .height(48.dp)
                                .testTag("pip_scenario_${item.id}")
                        )
                    }
                }

                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(listOf("A1–A2", "B1", "B2", "C1")) { band ->
                        FilterChip(
                            selected = cefrBand == band,
                            onClick = { viewModel.selectCefrBand(band) },
                            label = { Text("Level: $band", fontWeight = FontWeight.SemiBold) },
                            modifier = Modifier.height(48.dp)
                        )
                    }
                }
            }
        }

        val err = vmError ?: audioError
        AnimatedVisibility(visible = err != null) {
            Surface(
                color = MaterialTheme.colorScheme.errorContainer,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 6.dp)
            ) {
                Row(
                    modifier = Modifier.padding(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        err.orEmpty(),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onErrorContainer,
                        modifier = Modifier.weight(1f)
                    )
                    OutlinedButton(onClick = viewModel::clearError) { Text("OK") }
                }
            }
        }

        AnimatedVisibility(visible = isListening || partialTranscript.isNotBlank()) {
            Surface(
                color = SageSoftTint,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 6.dp)
            ) {
                Row(
                    modifier = Modifier.padding(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Rounded.Mic, contentDescription = null, tint = SageDeep)
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = partialTranscript.ifBlank { "Parlez français maintenant..." },
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }

        // Conversation Messages
        LazyColumn(
            state = listState,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(messages, key = { it.id }) { msg ->
                PipChatBubble(
                    message = msg,
                    onPlayNormal = { onPlayFrench(msg.text, false) },
                    onPlaySlow = { onPlayFrench(msg.text, true) },
                    onBookmark = { viewModel.bookmarkPipMessage(msg) }
                )
            }
            if (isSending) {
                item {
                    Row(
                        modifier = Modifier.padding(vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp)
                        Spacer(Modifier.width(8.dp))
                        Text("Pip est en train d'écrire...", style = MaterialTheme.typography.bodySmall, color = SageDeep)
                    }
                }
            }
        }

        // Suggested Replies Bar
        if (latestSuggestions.isNotEmpty() && !isSending) {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.padding(bottom = 6.dp)
            ) {
                items(latestSuggestions) { suggestion ->
                    OutlinedButton(
                        onClick = { viewModel.sendUserMessage(suggestion) },
                        shape = RoundedCornerShape(50),
                        modifier = Modifier.height(48.dp)
                    ) {
                        Text(suggestion, maxLines = 1, style = MaterialTheme.typography.labelMedium)
                    }
                }
            }
        }

        // Composer Bar (Voice + French/English Text)
        Surface(
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 4.dp,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                IconButton(
                    onClick = ::onMicPressed,
                    enabled = !isSending,
                    modifier = Modifier
                        .size(48.dp)
                        .testTag("pip_chat_mic_button")
                ) {
                    Icon(
                        imageVector = if (isListening) Icons.Rounded.Stop else Icons.Rounded.Mic,
                        contentDescription = if (isListening) "Stop listening" else "Speak in French",
                        tint = if (isListening) MaterialTheme.colorScheme.error else SageDeep
                    )
                }

                OutlinedTextField(
                    value = draft,
                    onValueChange = { draft = it },
                    placeholder = { Text("Réponds en français (or ask in English)...") },
                    singleLine = true,
                    modifier = Modifier
                        .weight(1f)
                        .testTag("pip_chat_input")
                )

                Button(
                    onClick = {
                        val txt = draft.trim()
                        if (txt.isNotEmpty()) {
                            viewModel.sendUserMessage(txt)
                            draft = ""
                        }
                    },
                    enabled = !isSending && draft.isNotBlank(),
                    colors = ButtonDefaults.buttonColors(containerColor = BordeauxPrimary),
                    modifier = Modifier
                        .height(50.dp)
                        .testTag("pip_chat_send_button")
                ) {
                    Icon(Icons.AutoMirrored.Rounded.Send, contentDescription = "Send message")
                }
            }
        }
    }
}

@Composable
private fun PipChatBubble(
    message: PipChatMessage,
    onPlayNormal: () -> Unit,
    onPlaySlow: () -> Unit,
    onBookmark: () -> Unit
) {
    var showTranslation by remember(message.id) { mutableStateOf(false) }

    val bg = if (message.isFromPip) BordeauxSoftTint.copy(alpha = 0.55f) else SageSoftTint.copy(alpha = 0.7f)
    val border = if (message.isFromPip) BordeauxPrimary.copy(alpha = 0.4f) else SageDeep.copy(alpha = 0.45f)

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (message.isFromPip) Arrangement.Start else Arrangement.End
    ) {
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = bg),
            border = BorderStroke(1.dp, border),
            modifier = Modifier.fillMaxWidth(0.92f)
        ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (message.isFromPip) "Pip • Français" else "You",
                        style = MaterialTheme.typography.labelMedium,
                        color = if (message.isFromPip) BordeauxDeep else SageDeep,
                        fontWeight = FontWeight.Bold
                    )
                    if (message.isFromPip) {
                        IconButton(onClick = onBookmark) {
                            Icon(
                                imageVector = if (message.bookmarked) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                                contentDescription = "Save Pip reply to phrasebook",
                                tint = BordeauxPrimary
                            )
                        }
                    }
                }

                Text(
                    text = message.text,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )

                if (message.ipaFocus.isNotBlank()) {
                    Text(
                        text = "IPA: ${message.ipaFocus}",
                        style = MaterialTheme.typography.labelSmall,
                        color = SageDeep
                    )
                }

                if (message.gentleCorrection.isNotBlank()) {
                    Surface(
                        color = GoldSoftTint,
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.dp, GoldTertiary.copy(alpha = 0.6f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "Coach Note: ${message.gentleCorrection}",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFF634817),
                            modifier = Modifier.padding(10.dp)
                        )
                    }
                }

                AnimatedVisibility(visible = showTranslation && message.englishTranslation.isNotBlank()) {
                    Text(
                        text = "EN: ${message.englishTranslation}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                if (message.isFromPip) {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedButton(onClick = onPlayNormal, modifier = Modifier.height(48.dp)) {
                            Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(4.dp))
                            Text("Listen")
                        }
                        OutlinedButton(onClick = onPlaySlow, modifier = Modifier.height(48.dp)) {
                            Icon(Icons.Rounded.SlowMotionVideo, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(4.dp))
                            Text("0.65x")
                        }
                        if (message.englishTranslation.isNotBlank()) {
                            OutlinedButton(
                                onClick = { showTranslation = !showTranslation },
                                modifier = Modifier.height(48.dp)
                            ) {
                                Icon(Icons.Rounded.Translate, contentDescription = null, modifier = Modifier.size(16.dp))
                            }
                        }
                    }
                }
            }
        }
    }
}

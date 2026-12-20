package com.example.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.material.icons.automirrored.rounded.VolumeOff
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.SlowMotionVideo
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.Translate
import androidx.compose.material.icons.rounded.Tune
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
import com.example.model.DailyAiQuotaStatus
import com.example.model.LearnerProfile
import com.example.model.PipChatMessage
import com.example.model.PipConversationScenario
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
import com.example.ui.viewmodel.PipChatViewModel

@Composable
fun PipConversationView(
    viewModel: PipChatViewModel,
    profile: LearnerProfile,
    isListening: Boolean,
    isPipSpeaking: Boolean,
    partialTranscript: String,
    audioError: String?,
    onPlayFrench: (String, Boolean) -> Unit,
    quotaStatus: DailyAiQuotaStatus? = null,
    onQuotaConsumed: () -> Unit = {},
    onUpgradeClick: () -> Unit = {}
) {
    val context = LocalContext.current
    val scenario by viewModel.scenario.collectAsStateWithLifecycle()
    val cefrBand by viewModel.cefrBand.collectAsStateWithLifecycle()
    val autoSpeak by viewModel.autoSpeak.collectAsStateWithLifecycle()
    val messages by viewModel.messages.collectAsStateWithLifecycle()
    val isSending by viewModel.isSending.collectAsStateWithLifecycle()
    val vmError by viewModel.errorMessage.collectAsStateWithLifecycle()

    var draft by remember { mutableStateOf("") }
    var showTopicDrawer by remember { mutableStateOf(false) }
    val listState = rememberLazyListState()

    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) {
            listState.animateScrollToItem(messages.lastIndex)
        }
    }

    fun trySendMessage(raw: String, clearDraft: Boolean = false) {
        if (quotaStatus != null && !quotaStatus.isAllowed) {
            onUpgradeClick()
            return
        }
        viewModel.sendUserMessage(raw)
        onQuotaConsumed()
        if (clearDraft) draft = ""
    }

    val micPermLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            onQuotaConsumed()
            viewModel.startVoiceTurn()
        }
    }

    fun onMicPressed() {
        if (isListening) {
            viewModel.stopVoiceTurn()
            return
        }
        if (quotaStatus != null && !quotaStatus.isAllowed) {
            onUpgradeClick()
            return
        }
        val hasPerm = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.RECORD_AUDIO
        ) == PackageManager.PERMISSION_GRANTED
        if (hasPerm) {
            onQuotaConsumed()
            viewModel.startVoiceTurn()
        } else {
            micPermLauncher.launch(Manifest.permission.RECORD_AUDIO)
        }
    }

    val latestSuggestions = remember(messages) {
        messages.lastOrNull { it.isFromPip }?.suggestedReplies ?: emptyList()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .imePadding()
    ) {
        // Compact 1-Row Conversation Context Strip (Expandable Topic & Level Drawer)
        Surface(
            color = CreamCard,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
            shape = RoundedCornerShape(18.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
        ) {
            Column(modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    PipMascot(
                        size = 44.dp,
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
                            text = "${scenario.title} • $cefrBand",
                            style = MaterialTheme.typography.titleSmall,
                            color = BordeauxPrimary,
                            maxLines = 1
                        )
                        Text(
                            text = if (isSending) "Pip is typing..." else scenario.description,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1
                        )
                    }
                    IconButton(onClick = { showTopicDrawer = !showTopicDrawer }) {
                        Icon(
                            imageVector = Icons.Rounded.Tune,
                            contentDescription = "Change scenario or CEFR level",
                            tint = if (showTopicDrawer) BordeauxPrimary else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    IconButton(onClick = { viewModel.setAutoSpeak(!autoSpeak) }) {
                        Icon(
                            imageVector = if (autoSpeak) Icons.AutoMirrored.Rounded.VolumeUp else Icons.AutoMirrored.Rounded.VolumeOff,
                            contentDescription = if (autoSpeak) "Auto-voice on" else "Auto-voice off",
                            tint = if (autoSpeak) SageDeep else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    IconButton(onClick = viewModel::resetConversation) {
                        Icon(Icons.Rounded.Refresh, contentDescription = "Restart conversation")
                    }
                }

                AnimatedVisibility(visible = showTopicDrawer) {
                    Column(
                        modifier = Modifier.padding(top = 8.dp, bottom = 4.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(PipConversationScenario.entries) { item ->
                                FilterChip(
                                    selected = item == scenario,
                                    onClick = {
                                        viewModel.selectScenario(item)
                                        showTopicDrawer = false
                                    },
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
                                    onClick = {
                                        viewModel.selectCefrBand(band)
                                        showTopicDrawer = false
                                    },
                                    label = { Text("Level: $band", fontWeight = FontWeight.SemiBold) },
                                    modifier = Modifier.height(48.dp)
                                )
                            }
                        }
                    }
                }
            }
        }

        if (quotaStatus != null && !quotaStatus.isPro) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.End
            ) {
                QuotaRemainingPill(
                    status = quotaStatus,
                    onUpgradeClick = onUpgradeClick,
                    testTag = "pip_chat_quota_pill"
                )
            }
        }

        val err = vmError ?: audioError
        AnimatedVisibility(visible = err != null) {
            Surface(
                color = MaterialTheme.colorScheme.errorContainer,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 6.dp)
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
                    .padding(horizontal = 20.dp, vertical = 6.dp)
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

        // Spacious Conversation Feed
        LazyColumn(
            state = listState,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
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
                contentPadding = PaddingValues(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.padding(bottom = 8.dp)
            ) {
                items(latestSuggestions) { suggestion ->
                    Surface(
                        onClick = { trySendMessage(suggestion, clearDraft = false) },
                        shape = RoundedCornerShape(50),
                        color = CreamCard,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                        modifier = Modifier.height(48.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(suggestion, maxLines = 1, style = MaterialTheme.typography.labelMedium)
                        }
                    }
                }
            }
        }

        // Clean Composer Dock
        Surface(
            color = CreamCard,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 8.dp),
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
                    placeholder = { Text("Reply in French or English...") },
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("pip_chat_input")
                )

                Button(
                    onClick = {
                        val txt = draft.trim()
                        if (txt.isNotEmpty()) {
                            trySendMessage(txt, clearDraft = true)
                        }
                    },
                    enabled = !isSending && draft.isNotBlank(),
                    colors = ButtonDefaults.buttonColors(containerColor = BordeauxPrimary),
                    shape = RoundedCornerShape(14.dp),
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

    val bg = if (message.isFromPip) CreamCard else SageSoftTint
    val border = if (message.isFromPip) BorderStroke(1.dp, MaterialTheme.colorScheme.outline) else null

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (message.isFromPip) Arrangement.Start else Arrangement.End
    ) {
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = bg),
            border = border,
            modifier = Modifier.fillMaxWidth(0.9f)
        ) {
            Column(modifier = Modifier.padding(start = 16.dp, top = 12.dp, end = 12.dp, bottom = 8.dp)) {
                Text(
                    text = if (message.isFromPip) "Pip" else "You",
                    style = MaterialTheme.typography.labelMedium,
                    color = if (message.isFromPip) BordeauxPrimary else SageDeep,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = message.text,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )

                if (message.ipaFocus.isNotBlank()) {
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = message.ipaFocus,
                        style = MaterialTheme.typography.labelSmall,
                        color = SageDeep
                    )
                }

                if (message.gentleCorrection.isNotBlank()) {
                    Spacer(Modifier.height(8.dp))
                    Surface(
                        color = GoldSoftTint,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "Tip: ${message.gentleCorrection}",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFF634817),
                            modifier = Modifier.padding(10.dp)
                        )
                    }
                }

                AnimatedVisibility(visible = showTranslation && message.englishTranslation.isNotBlank()) {
                    Text(
                        text = message.englishTranslation,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }

                if (message.isFromPip) {
                    Spacer(Modifier.height(4.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(onClick = onPlayNormal) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                                contentDescription = "Listen",
                                tint = BordeauxPrimary,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        IconButton(onClick = onPlaySlow) {
                            Icon(
                                imageVector = Icons.Rounded.SlowMotionVideo,
                                contentDescription = "Listen slowly",
                                tint = SageDeep,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        if (message.englishTranslation.isNotBlank()) {
                            IconButton(onClick = { showTranslation = !showTranslation }) {
                                Icon(
                                    imageVector = Icons.Rounded.Translate,
                                    contentDescription = "Toggle translation",
                                    tint = if (showTranslation) BordeauxPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                        Spacer(Modifier.weight(1f))
                        IconButton(onClick = onBookmark) {
                            Icon(
                                imageVector = if (message.bookmarked) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                                contentDescription = "Save Pip reply to phrasebook",
                                tint = BordeauxPrimary,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

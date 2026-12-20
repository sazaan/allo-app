package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.EditNote
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import com.example.data.DictationCatalog
import com.example.data.DictationGradeResult
import com.example.model.CefrLevel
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

@Composable
fun FrenchAccentBar(
    value: TextFieldValue,
    onValueChange: (TextFieldValue) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyRow(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        items(DictationCatalog.frenchAccents) { ch ->
            Surface(
                onClick = {
                    val start = value.selection.min.coerceIn(0, value.text.length)
                    val end = value.selection.max.coerceIn(start, value.text.length)
                    val nextText = value.text.substring(0, start) + ch + value.text.substring(end)
                    val nextCursor = start + ch.length
                    onValueChange(
                        TextFieldValue(
                            text = nextText,
                            selection = TextRange(nextCursor)
                        )
                    )
                },
                shape = RoundedCornerShape(10.dp),
                color = CreamCard,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .testTag("accent_key_$ch")
            ) {
                Text(
                    text = ch,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = BordeauxPrimary,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)
                )
            }
        }
    }
}

@Composable
fun RegionalFrenchVoiceSelector(
    currentLocaleTag: String,
    onSelectLocale: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = SageSoftTint.copy(alpha = 0.65f),
        border = BorderStroke(1.dp, SageSecondary.copy(alpha = 0.45f)),
        modifier = modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                Icon(Icons.Rounded.Public, contentDescription = null, tint = SageDeep, modifier = Modifier.size(16.dp))
                Text(
                    text = "French Listening Accent",
                    style = MaterialTheme.typography.labelLarge,
                    color = SageDeep
                )
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("fr-FR" to "Paris (fr-FR)", "fr-CA" to "Québec (fr-CA)").forEach { (tag, label) ->
                    FilterChip(
                        selected = currentLocaleTag == tag,
                        onClick = { onSelectLocale(tag) },
                        label = { Text(label, fontWeight = FontWeight.SemiBold) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = BordeauxPrimary,
                            selectedLabelColor = CreamCard
                        ),
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("voice_locale_$tag")
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun DictationPracticeSection(
    isPro: Boolean = true,
    onRequirePro: (CefrLevel?) -> Unit = {},
    currentLocaleTag: String,
    onSelectLocale: (String) -> Unit,
    onPlayFrench: (String, Boolean) -> Unit,
    onLogMistake: (cefr: String, sourceTitle: String, prompt: String, correctAnswer: String, explanation: String) -> Unit,
    onRoundCompleted: (title: String, cefr: String, avgScore: Int) -> Unit
) {
    var selectedCefr by remember(isPro) { mutableStateOf<CefrLevel?>(if (isPro) null else CefrLevel.A1) }
    val deck = remember(selectedCefr, isPro) {
        DictationCatalog.itemsForLevel(if (isPro) selectedCefr else CefrLevel.A1)
    }
    var index by remember(selectedCefr) { mutableIntStateOf(0) }
    var typedValue by remember(selectedCefr, index) { mutableStateOf(TextFieldValue("")) }
    var gradeResult by remember(selectedCefr, index) { mutableStateOf<DictationGradeResult?>(null) }
    var completedInSession by remember(selectedCefr) { mutableIntStateOf(0) }
    var scoreSum by remember(selectedCefr) { mutableIntStateOf(0) }
    var roundDone by remember(selectedCefr) { mutableStateOf(false) }

    val activeItem = deck.getOrNull(index)

    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        RegionalFrenchVoiceSelector(
            currentLocaleTag = currentLocaleTag,
            onSelectLocale = onSelectLocale
        )

        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            item {
                FilterChip(
                    selected = isPro && selectedCefr == null,
                    onClick = {
                        if (isPro) {
                            selectedCefr = null
                            index = 0
                            roundDone = false
                        } else {
                            onRequirePro(null)
                        }
                    },
                    label = { Text("All Levels") },
                    leadingIcon = if (!isPro) {
                        { Icon(Icons.Rounded.Lock, contentDescription = "Pro dictation sets", modifier = Modifier.size(14.dp)) }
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
                    selected = selectedCefr == level,
                    onClick = {
                        if (allowed) {
                            selectedCefr = if (isPro && selectedCefr == level) null else level
                            index = 0
                            roundDone = false
                        } else {
                            onRequirePro(level)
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

        if (roundDone) {
            val avg = if (completedInSession > 0) scoreSum / completedInSession else 0
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = CreamCard),
                border = BorderStroke(1.3.dp, SuccessSage.copy(alpha = 0.7f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = SuccessSage, modifier = Modifier.size(38.dp))
                    Text("Dictée Session Complete!", style = MaterialTheme.typography.titleLarge, color = BordeauxPrimary)
                    Text(
                        text = "Average word & accent accuracy: $avg% across $completedInSession sentences.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Button(
                        onClick = {
                            index = 0
                            completedInSession = 0
                            scoreSum = 0
                            roundDone = false
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = BordeauxPrimary),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                    ) {
                        Icon(Icons.Rounded.Refresh, contentDescription = null)
                        Spacer(Modifier.width(8.dp))
                        Text("Start Another Dictée Set")
                    }
                }
            }
        } else if (activeItem != null) {
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = CreamCard),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("dictation_card_${activeItem.id}")
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(Icons.Rounded.EditNote, contentDescription = null, tint = BordeauxPrimary, modifier = Modifier.size(20.dp))
                            Text(
                                text = "La Dictée • ${activeItem.title}",
                                style = MaterialTheme.typography.titleSmall,
                                color = BordeauxPrimary
                            )
                        }
                        Surface(color = BordeauxSoftTint, shape = RoundedCornerShape(50)) {
                            Text(
                                text = "${activeItem.cefr.code} • ${index + 1}/${deck.size}",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = BordeauxDeep,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                    }

                    LinearProgressIndicator(
                        progress = { (index + 1).toFloat() / deck.size.coerceAtLeast(1).toFloat() },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(6.dp)
                            .clip(RoundedCornerShape(50)),
                        color = BordeauxPrimary,
                        trackColor = MaterialTheme.colorScheme.surfaceVariant
                    )

                    Text(
                        text = "Listen carefully and type the exact French sentence (including accents).",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    AudioPlayButtonRow(
                        frenchText = activeItem.frenchText,
                        onPlayNormal = { onPlayFrench(activeItem.frenchText, false) },
                        onPlaySlow = { onPlayFrench(activeItem.frenchText, true) }
                    )

                    OutlinedTextField(
                        value = typedValue,
                        onValueChange = { if (gradeResult == null) typedValue = it },
                        placeholder = { Text("Écrivez ce que vous entendez...") },
                        minLines = 2,
                        maxLines = 4,
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("dictation_input")
                    )

                    if (gradeResult == null) {
                        FrenchAccentBar(
                            value = typedValue,
                            onValueChange = { typedValue = it }
                        )
                    }

                    AnimatedVisibility(visible = gradeResult != null) {
                        gradeResult?.let { result ->
                            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                Surface(
                                    shape = RoundedCornerShape(14.dp),
                                    color = if (result.isPass) SageSoftTint else GoldSoftTint,
                                    border = BorderStroke(1.dp, if (result.isPass) SuccessSage else GoldTertiary),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(
                                        modifier = Modifier.padding(12.dp),
                                        verticalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Text(
                                            text = if (result.isPass) "Très bien ! ${result.accuracyPercent}% exact" else "Accuracy: ${result.accuracyPercent}% — check accents & agreements",
                                            style = MaterialTheme.typography.titleSmall,
                                            color = if (result.isPass) SageDeep else Color(0xFF634817)
                                        )
                                        FlowRow(
                                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                                            verticalArrangement = Arrangement.spacedBy(6.dp)
                                        ) {
                                            result.wordMatches.forEach { (word, matched) ->
                                                Surface(
                                                    color = if (matched) CreamCard else MaterialTheme.colorScheme.errorContainer,
                                                    shape = RoundedCornerShape(8.dp),
                                                    border = BorderStroke(1.dp, if (matched) SuccessSage else ErrorCrimson)
                                                ) {
                                                    Text(
                                                        text = word,
                                                        style = MaterialTheme.typography.labelMedium,
                                                        color = if (matched) SageDeep else MaterialTheme.colorScheme.onErrorContainer,
                                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                                    )
                                                }
                                            }
                                        }
                                        Text(
                                            text = "Meaning: ${activeItem.englishMeaning}",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                        Text(
                                            text = activeItem.focusNote,
                                            style = MaterialTheme.typography.bodySmall,
                                            fontWeight = FontWeight.SemiBold,
                                            color = BordeauxPrimary
                                        )
                                    }
                                }
                            }
                        }
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        if (gradeResult == null) {
                            Button(
                                onClick = {
                                    val res = DictationCatalog.gradeDictation(activeItem.frenchText, typedValue.text)
                                    gradeResult = res
                                    completedInSession += 1
                                    scoreSum += res.accuracyPercent
                                    if (!res.isPass) {
                                        onLogMistake(
                                            activeItem.cefr.code,
                                            "Dictée • ${activeItem.title}",
                                            "Dictation: ${activeItem.englishMeaning}",
                                            activeItem.frenchText,
                                            activeItem.focusNote
                                        )
                                    }
                                },
                                enabled = typedValue.text.trim().isNotEmpty(),
                                colors = ButtonDefaults.buttonColors(containerColor = BordeauxPrimary),
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(50.dp)
                                    .testTag("dictation_check_button")
                            ) {
                                Text("Check Dictée")
                            }
                        } else {
                            OutlinedButton(
                                onClick = {
                                    typedValue = TextFieldValue("")
                                    gradeResult = null
                                },
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier.height(50.dp)
                            ) {
                                Text("Retry")
                            }
                            Button(
                                onClick = {
                                    val roundTarget = minOf(deck.size, 4)
                                    if (completedInSession >= roundTarget || index + 1 >= deck.size) {
                                        val avg = if (completedInSession > 0) scoreSum / completedInSession else 0
                                        onRoundCompleted(
                                            "Dictée (${selectedCefr?.code ?: "Mix"})",
                                            selectedCefr?.code ?: activeItem.cefr.code,
                                            avg
                                        )
                                        roundDone = true
                                    } else {
                                        index += 1
                                        typedValue = TextFieldValue("")
                                        gradeResult = null
                                    }
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = SuccessSage),
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(50.dp)
                                    .testTag("dictation_next_button")
                            ) {
                                Text(if (completedInSession >= minOf(deck.size, 4) || index + 1 >= deck.size) "Finish Set" else "Next Sentence")
                            }
                        }
                    }
                }
            }
        }
    }
}

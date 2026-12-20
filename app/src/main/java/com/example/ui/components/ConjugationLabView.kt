package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import com.example.data.FrenchTense
import com.example.data.VerbConjugationCatalog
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
fun ConjugationLabSection(
    isPro: Boolean = true,
    onRequirePro: (FrenchTense?) -> Unit = {},
    onPlayFrench: (String, Boolean) -> Unit,
    onLogMistake: (cefr: String, sourceTitle: String, prompt: String, correctAnswer: String, explanation: String) -> Unit,
    onDrillCompleted: (title: String, cefr: String, scorePercent: Int) -> Unit
) {
    var mode by remember { mutableIntStateOf(0) } // 0 = Reference Tables, 1 = Sprint Drill
    var selectedVerb by remember { mutableStateOf(VerbConjugationCatalog.verbs.first()) }
    var selectedTense by remember { mutableStateOf(FrenchTense.PRESENT) }

    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
            SegmentedButton(
                selected = mode == 0,
                onClick = { mode = 0 },
                shape = SegmentedButtonDefaults.itemShape(0, 2),
                modifier = Modifier.testTag("verbs_mode_reference")
            ) {
                Text("Verb Tables")
            }
            SegmentedButton(
                selected = mode == 1,
                onClick = { mode = 1 },
                shape = SegmentedButtonDefaults.itemShape(1, 2),
                modifier = Modifier.testTag("verbs_mode_drill")
            ) {
                Text("Conjugation Sprint")
            }
        }

        if (mode == 0) {
            // Tense Selector
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(FrenchTense.entries) { tense ->
                    val tenseAllowed = isPro || tense == FrenchTense.PRESENT
                    FilterChip(
                        selected = selectedTense == tense,
                        onClick = {
                            if (tenseAllowed) selectedTense = tense
                            else onRequirePro(tense)
                        },
                        label = { Text("${tense.label} (${tense.cefr})", fontWeight = FontWeight.SemiBold) },
                        leadingIcon = if (!tenseAllowed) {
                            { Icon(Icons.Rounded.Lock, contentDescription = "Pro tense", modifier = Modifier.size(14.dp)) }
                        } else null,
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = BordeauxPrimary,
                            selectedLabelColor = CreamCard
                        ),
                        modifier = Modifier.height(48.dp)
                    )
                }
            }

            // Verb Selector
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(VerbConjugationCatalog.verbs, key = { it.id }) { verb ->
                    FilterChip(
                        selected = selectedVerb.id == verb.id,
                        onClick = { selectedVerb = verb },
                        label = { Text(verb.infinitive, fontWeight = FontWeight.Bold) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = SageDeep,
                            selectedLabelColor = CreamCard
                        ),
                        modifier = Modifier.height(48.dp)
                    )
                }
            }

            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = CreamCard),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("conjugation_table_card")
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "${selectedVerb.infinitive} — ${selectedVerb.english}",
                                style = MaterialTheme.typography.titleLarge,
                                color = BordeauxPrimary
                            )
                            Text(
                                text = "${selectedVerb.groupLabel} • Aux: ${selectedVerb.auxiliary}",
                                style = MaterialTheme.typography.labelMedium,
                                color = SageDeep
                            )
                        }
                        Surface(color = BordeauxSoftTint, shape = RoundedCornerShape(50)) {
                            Text(
                                text = selectedTense.label,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = BordeauxDeep,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                    }

                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = GoldSoftTint,
                        border = BorderStroke(1.dp, GoldTertiary.copy(alpha = 0.6f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                            Text(selectedTense.usageTip, style = MaterialTheme.typography.bodySmall, color = Color(0xFF634817))
                            Text(selectedVerb.usageNote, style = MaterialTheme.typography.labelSmall, color = Color(0xFF634817))
                        }
                    }

                    val forms = selectedVerb.formsByTense[selectedTense].orEmpty()
                    forms.forEachIndexed { idx, conjugated ->
                        val pronoun = VerbConjugationCatalog.pronounLabels.getOrElse(idx) { "" }
                        val speakable = buildSpeakablePhrase(pronoun, conjugated)
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = pronoun,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.width(104.dp)
                            )
                            Text(
                                text = conjugated,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = BordeauxPrimary,
                                modifier = Modifier.weight(1f)
                            )
                            IconButton(onClick = { onPlayFrench(speakable, false) }) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                                    contentDescription = "Listen to $speakable",
                                    tint = BordeauxPrimary,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                        if (idx < forms.lastIndex) {
                            HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f))
                        }
                    }
                }
            }
        } else {
            ConjugationSprintDrill(
                isPro = isPro,
                onRequirePro = onRequirePro,
                selectedTenseFilter = selectedTense,
                onSelectTenseFilter = { selectedTense = it },
                onPlayFrench = onPlayFrench,
                onLogMistake = onLogMistake,
                onDrillCompleted = onDrillCompleted
            )
        }
    }
}

@Composable
private fun ConjugationSprintDrill(
    isPro: Boolean,
    onRequirePro: (FrenchTense?) -> Unit,
    selectedTenseFilter: FrenchTense,
    onSelectTenseFilter: (FrenchTense) -> Unit,
    onPlayFrench: (String, Boolean) -> Unit,
    onLogMistake: (cefr: String, sourceTitle: String, prompt: String, correctAnswer: String, explanation: String) -> Unit,
    onDrillCompleted: (title: String, cefr: String, scorePercent: Int) -> Unit
) {
    var mixAllTenses by remember { mutableStateOf(false) }
    var roundKey by remember { mutableIntStateOf(0) }
    val drills = remember(selectedTenseFilter, mixAllTenses, roundKey) {
        VerbConjugationCatalog.generateDrillItems(
            tenseFilter = if (mixAllTenses && isPro) null else selectedTenseFilter,
            count = 6
        )
    }
    var idx by remember(drills) { mutableIntStateOf(0) }
    var typed by remember(drills, idx) { mutableStateOf(TextFieldValue("")) }
    var checked by remember(drills, idx) { mutableStateOf(false) }
    var wasCorrect by remember(drills, idx) { mutableStateOf(false) }
    var correctCount by remember(drills) { mutableIntStateOf(0) }
    var finished by remember(drills) { mutableStateOf(false) }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            item {
                FilterChip(
                    selected = mixAllTenses && isPro,
                    onClick = {
                        if (isPro) mixAllTenses = !mixAllTenses
                        else onRequirePro(null)
                    },
                    label = { Text("All Tenses Mix") },
                    leadingIcon = if (!isPro) {
                        { Icon(Icons.Rounded.Lock, contentDescription = "Pro feature", modifier = Modifier.size(14.dp)) }
                    } else null,
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = BordeauxPrimary,
                        selectedLabelColor = CreamCard
                    ),
                    modifier = Modifier.height(48.dp)
                )
            }
            items(FrenchTense.entries) { tense ->
                val tenseAllowed = isPro || tense == FrenchTense.PRESENT
                FilterChip(
                    selected = !(mixAllTenses && isPro) && selectedTenseFilter == tense,
                    onClick = {
                        if (tenseAllowed) {
                            mixAllTenses = false
                            onSelectTenseFilter(tense)
                        } else {
                            onRequirePro(tense)
                        }
                    },
                    label = { Text(tense.label) },
                    leadingIcon = if (!tenseAllowed) {
                        { Icon(Icons.Rounded.Lock, contentDescription = "Pro tense", modifier = Modifier.size(14.dp)) }
                    } else null,
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = SageDeep,
                        selectedLabelColor = CreamCard
                    ),
                    modifier = Modifier.height(48.dp)
                )
            }
        }

        if (finished) {
            val pct = ((correctCount.toFloat() / drills.size.coerceAtLeast(1).toFloat()) * 100f).toInt()
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = CreamCard),
                border = BorderStroke(1.3.dp, SuccessSage.copy(alpha = 0.65f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = SuccessSage, modifier = Modifier.size(38.dp))
                    Text("Sprint Complete • $pct%", style = MaterialTheme.typography.titleLarge, color = BordeauxPrimary)
                    Text(
                        text = "You conjugated $correctCount out of ${drills.size} accurately!",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Button(
                        onClick = { roundKey += 1 },
                        colors = ButtonDefaults.buttonColors(containerColor = BordeauxPrimary),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                    ) {
                        Icon(Icons.Rounded.Refresh, contentDescription = null)
                        Spacer(Modifier.width(8.dp))
                        Text("New Conjugation Sprint")
                    }
                }
            }
        } else {
            val item = drills.getOrNull(idx) ?: return
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = CreamCard),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                modifier = Modifier.fillMaxWidth()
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
                        Surface(color = BordeauxSoftTint, shape = RoundedCornerShape(50)) {
                            Text(
                                text = "${item.tense.label} • ${idx + 1}/${drills.size}",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = BordeauxDeep,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Rounded.AutoAwesome, contentDescription = null, tint = GoldTertiary, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(4.dp))
                            Text("$correctCount/${drills.size}", style = MaterialTheme.typography.labelLarge)
                        }
                    }

                    Text(
                        text = "${item.verb.infinitive} (${item.verb.english})",
                        style = MaterialTheme.typography.titleLarge,
                        color = BordeauxPrimary
                    )
                    Text(
                        text = "Conjugate for « ${item.pronounLabel} »:",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    OutlinedTextField(
                        value = typed,
                        onValueChange = { if (!checked) typed = it },
                        placeholder = { Text("Type conjugated form (e.g. ${item.pronounLabel} ...)") },
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("conjugation_drill_input")
                    )

                    if (!checked) {
                        FrenchAccentBar(value = typed, onValueChange = { typed = it })
                    }

                    AnimatedVisibility(visible = checked) {
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = if (wasCorrect) SageSoftTint else GoldSoftTint,
                            border = BorderStroke(1.dp, if (wasCorrect) SuccessSage else GoldTertiary),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Text(
                                        text = if (wasCorrect) "Bravo ! ${item.pronounLabel} ${item.expectedForm}" else "Correct form: ${item.pronounLabel} ${item.expectedForm}",
                                        style = MaterialTheme.typography.titleSmall,
                                        color = if (wasCorrect) SageDeep else Color(0xFF634817)
                                    )
                                    Text(item.ruleExplanation, style = MaterialTheme.typography.bodySmall)
                                }
                                IconButton(onClick = { onPlayFrench("${item.pronounLabel} ${item.expectedForm}", false) }) {
                                    Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = "Listen", tint = BordeauxPrimary)
                                }
                            }
                        }
                    }

                    Button(
                        onClick = {
                            if (!checked) {
                                val normalizedTyped = VerbConjugationCatalog.normalizeForm(typed.text)
                                val normalizedExpected = VerbConjugationCatalog.normalizeForm(item.expectedForm)
                                val withPronoun = VerbConjugationCatalog.normalizeForm("${item.pronounLabel} ${item.expectedForm}")
                                val ok = normalizedTyped == normalizedExpected || normalizedTyped == withPronoun
                                wasCorrect = ok
                                checked = true
                                if (ok) {
                                    correctCount += 1
                                } else {
                                    onLogMistake(
                                        item.tense.cefr,
                                        "Verb Lab • ${item.verb.infinitive}",
                                        "Conjugate « ${item.verb.infinitive} » (${item.tense.label}) for « ${item.pronounLabel} »",
                                        item.expectedForm,
                                        item.ruleExplanation
                                    )
                                }
                            } else if (idx + 1 < drills.size) {
                                idx += 1
                            } else {
                                val pct = ((correctCount.toFloat() / drills.size.coerceAtLeast(1).toFloat()) * 100f).toInt()
                                onDrillCompleted(
                                    "Verb Sprint • ${if (mixAllTenses) "All Tenses" else selectedTenseFilter.label}",
                                    if (mixAllTenses) "B1" else selectedTenseFilter.cefr,
                                    pct
                                )
                                finished = true
                            }
                        },
                        enabled = typed.text.isNotBlank() || checked,
                        colors = ButtonDefaults.buttonColors(containerColor = if (checked) SuccessSage else BordeauxPrimary),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .testTag("conjugation_drill_action_button")
                    ) {
                        Text(
                            if (!checked) "Check Conjugation"
                            else if (idx + 1 < drills.size) "Next Verb"
                            else "See Sprint Score"
                        )
                    }
                }
            }
        }
    }
}

private fun buildSpeakablePhrase(pronounLabel: String, form: String): String {
    val cleanForm = form.replace("(e)s", "").replace("(e)", "").replace("(s)", "")
    val basePronoun = when {
        pronounLabel.startsWith("je") -> if (cleanForm.firstOrNull()?.lowercaseChar() in listOf('a', 'e', 'é', 'i', 'o', 'u', 'h')) "j'" else "je "
        pronounLabel.startsWith("il") -> "il "
        pronounLabel.startsWith("ils") -> "ils "
        else -> "$pronounLabel "
    }
    return "$basePronoun$cleanForm".replace("  ", " ")
}

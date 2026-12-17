package com.example.ui.screens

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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Logout
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.CloudDone
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.FrenchCurriculumCatalog
import com.example.model.BoutiqueItem
import com.example.model.DailyLog
import com.example.model.ExamAttempt
import com.example.model.LearnerProfile
import com.example.model.SavedPhrase
import com.example.ui.components.PipMascot
import com.example.ui.components.PipMood
import com.example.ui.theme.BordeauxPrimary
import com.example.ui.theme.BordeauxSoftTint
import com.example.ui.theme.CreamCard
import com.example.ui.theme.GoldSoftTint
import com.example.ui.theme.GoldTertiary
import com.example.ui.theme.SageDeep
import com.example.ui.theme.SageSoftTint
import com.example.ui.theme.StreakFlame
import com.example.ui.theme.SuccessSage
import com.example.ui.viewmodel.AlloMainViewModel

@Composable
fun ProgressAndShopScreen(
    viewModel: AlloMainViewModel,
    profile: LearnerProfile,
    dailyLogs: List<DailyLog>,
    savedPhrases: List<SavedPhrase>,
    examAttempts: List<ExamAttempt>,
    onPlayFrench: (String, Boolean) -> Unit,
    onSignOut: () -> Unit
) {
    val todayKey = remember { java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.US).format(java.util.Date()) }
    val todayLog = dailyLogs.find { it.dateKey == todayKey }
    val quests = remember(todayLog) { FrenchCurriculumCatalog.dailyQuestsFor(todayLog) }
    val rankTitle = FrenchCurriculumCatalog.rankTitleForXp(profile.weeklyXp)

    var phraseQuery by remember { mutableStateOf("") }
    val filteredPhrases = remember(savedPhrases, phraseQuery) {
        if (phraseQuery.isBlank()) savedPhrases
        else savedPhrases.filter {
            it.frenchText.contains(phraseQuery, ignoreCase = true) ||
                it.sourceText.contains(phraseQuery, ignoreCase = true)
        }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(start = 18.dp, top = 14.dp, end = 18.dp, bottom = 32.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Profile & Sync Header
        item {
            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
            ) {
                Row(
                    modifier = Modifier.padding(18.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    PipMascot(
                        size = 96.dp,
                        mood = PipMood.CELEBRATING,
                        equippedHatId = profile.equippedHatId,
                        equippedScarfStyle = profile.equippedScarfStyle
                    )
                    Spacer(Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(profile.displayName, style = MaterialTheme.typography.headlineSmall, color = BordeauxPrimary)
                        Text(
                            text = "$rankTitle • ${profile.totalXp} Total XP",
                            style = MaterialTheme.typography.titleSmall
                        )
                        Spacer(Modifier.height(6.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Surface(color = GoldSoftTint, shape = RoundedCornerShape(50)) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(Icons.Rounded.AutoAwesome, contentDescription = null, tint = GoldTertiary, modifier = Modifier.size(14.dp))
                                    Spacer(Modifier.width(4.dp))
                                    Text("${profile.goldPlumes} Plumes", style = MaterialTheme.typography.labelSmall, color = Color(0xFF634817))
                                }
                            }
                            Surface(color = SageSoftTint, shape = RoundedCornerShape(50)) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(Icons.Rounded.CloudDone, contentDescription = null, tint = SageDeep, modifier = Modifier.size(14.dp))
                                    Spacer(Modifier.width(4.dp))
                                    Text("Synced", style = MaterialTheme.typography.labelSmall, color = SageDeep)
                                }
                            }
                        }
                    }
                }
            }
        }

        // Daily Streak & 7-Day Activity Bar Chart
        item {
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Rounded.LocalFireDepartment, contentDescription = null, tint = StreakFlame)
                        Spacer(Modifier.width(6.dp))
                        Text(
                            text = "${profile.currentStreak}-Day Streak (Best: ${profile.longestStreak}d)",
                            style = MaterialTheme.typography.titleMedium
                        )
                    }
                    Spacer(Modifier.height(12.dp))
                    val recent7 = dailyLogs.take(7).reversed()
                    if (recent7.isEmpty()) {
                        Text(
                            text = "Complete your first lesson or translation today to light up your weekly chart!",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    } else {
                        val maxXp = recent7.maxOfOrNull { it.xpEarned.toInt() }?.coerceAtLeast(50) ?: 50
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(110.dp),
                            horizontalArrangement = Arrangement.SpaceEvenly,
                            verticalAlignment = Alignment.Bottom
                        ) {
                            recent7.forEach { log ->
                                val ratio = (log.xpEarned.toFloat() / maxXp.toFloat()).coerceIn(0.08f, 1f)
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text("${log.xpEarned}", style = MaterialTheme.typography.labelSmall)
                                    Spacer(Modifier.height(4.dp))
                                    Box(
                                        modifier = Modifier
                                            .width(24.dp)
                                            .height((70f * ratio).dp)
                                            .clip(RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp))
                                            .background(BordeauxPrimary)
                                    )
                                    Spacer(Modifier.height(4.dp))
                                    Text(log.dateKey.takeLast(2), style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                        }
                    }
                }
            }
        }

        // Daily Quests
        item {
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
            ) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("Daily Quests", style = MaterialTheme.typography.titleLarge, color = BordeauxPrimary)
                    quests.forEach { quest ->
                        val ready = quest.currentProgress >= quest.targetProgress && !quest.claimed
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = if (quest.claimed) SageSoftTint.copy(alpha = 0.5f) else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(quest.title, style = MaterialTheme.typography.titleSmall)
                                        Text(quest.subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                    if (quest.claimed) {
                                        Icon(Icons.Rounded.CheckCircle, contentDescription = "Claimed", tint = SuccessSage)
                                    } else if (ready) {
                                        Button(
                                            onClick = { viewModel.claimQuest(quest.id, quest.plumeReward) },
                                            colors = ButtonDefaults.buttonColors(containerColor = GoldTertiary),
                                            modifier = Modifier
                                                .height(48.dp)
                                                .testTag("claim_quest_${quest.id}")
                                        ) {
                                            Text("Claim +${quest.plumeReward}", color = MaterialTheme.colorScheme.onTertiary)
                                        }
                                    } else {
                                        Text("${quest.currentProgress}/${quest.targetProgress}", style = MaterialTheme.typography.labelLarge)
                                    }
                                }
                                Spacer(Modifier.height(6.dp))
                                LinearProgressIndicator(
                                    progress = { (quest.currentProgress.toFloat() / quest.targetProgress.coerceAtLeast(1).toFloat()).coerceIn(0f, 1f) },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(6.dp)
                                        .clip(RoundedCornerShape(50)),
                                    color = if (quest.claimed) SuccessSage else GoldTertiary
                                )
                            }
                        }
                    }
                }
            }
        }

        // Pip's Boutique Reward Shop
        item {
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
            ) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("Pip's Boutique", style = MaterialTheme.typography.titleLarge, color = BordeauxPrimary)
                    Text(
                        text = "Spend earned Gold Plumes to customize Pip across every screen!",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        items(FrenchCurriculumCatalog.boutiqueItems, key = { it.id }) { item ->
                            BoutiqueItemCard(
                                item = item,
                                isOwned = item.id in profile.ownedAccessoryIds || item.costPlumes == 0,
                                isEquipped = profile.equippedHatId == item.id || profile.equippedScarfStyle == item.id,
                                canAfford = profile.goldPlumes >= item.costPlumes,
                                onAction = { viewModel.buyOrEquipAccessory(item.id, item.category, item.costPlumes) }
                            )
                        }
                    }
                }
            }
        }

        // 4-Skill TEF/TCF NCLC Readiness + Trophies
        item {
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
            ) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("${profile.targetExam} Readiness & Trophies", style = MaterialTheme.typography.titleLarge, color = BordeauxPrimary)
                    SkillRow("Reading (CE)", profile.readingScore.toInt())
                    SkillRow("Listening (CO)", profile.listeningScore.toInt())
                    SkillRow("Writing (EE)", profile.writingScore.toInt())
                    SkillRow("Speaking (EO)", profile.speakingScore.toInt())

                    if (profile.passedUnitRevisionIds.isNotEmpty()) {
                        Spacer(Modifier.height(4.dp))
                        Text("Unit Revision Trophies Earned (${profile.passedUnitRevisionIds.size})", style = MaterialTheme.typography.titleSmall)
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(profile.passedUnitRevisionIds) { unitId ->
                                val unit = FrenchCurriculumCatalog.allUnits.find { it.id == unitId }
                                Surface(color = GoldSoftTint, shape = RoundedCornerShape(14.dp)) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(Icons.Rounded.EmojiEvents, contentDescription = null, tint = GoldTertiary, modifier = Modifier.size(18.dp))
                                        Spacer(Modifier.width(6.dp))
                                        Text(unit?.trophyTitle ?: unitId, style = MaterialTheme.typography.labelMedium)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        // Cloud-Synced Saved Phrasebook
        item {
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
            ) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("Cloud Phrasebook (${savedPhrases.size})", style = MaterialTheme.typography.titleLarge, color = BordeauxPrimary)
                    OutlinedTextField(
                        value = phraseQuery,
                        onValueChange = { phraseQuery = it },
                        placeholder = { Text("Search saved French phrases...") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    if (filteredPhrases.isEmpty()) {
                        Text(
                            text = "Bookmark phrases from Live Translation or Home to review them across all your devices.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    } else {
                        filteredPhrases.take(15).forEach { phrase ->
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = if (phrase.mastered) SageSoftTint.copy(alpha = 0.45f) else BordeauxSoftTint.copy(alpha = 0.35f),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(phrase.frenchText, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                        Text(phrase.sourceText, style = MaterialTheme.typography.bodySmall)
                                        if (phrase.ipaText.isNotBlank()) {
                                            Text(phrase.ipaText, style = MaterialTheme.typography.labelSmall, color = SageDeep)
                                        }
                                    }
                                    IconButton(onClick = { onPlayFrench(phrase.frenchText, false) }) {
                                        Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = "Listen", tint = BordeauxPrimary)
                                    }
                                    IconButton(onClick = { viewModel.togglePhraseMastered(phrase.id, !phrase.mastered) }) {
                                        Icon(
                                            Icons.Rounded.CheckCircle,
                                            contentDescription = "Mark mastered",
                                            tint = if (phrase.mastered) SuccessSage else MaterialTheme.colorScheme.outline
                                        )
                                    }
                                    IconButton(onClick = { viewModel.deletePhrase(phrase.id) }) {
                                        Icon(Icons.Rounded.DeleteOutline, contentDescription = "Delete phrase")
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        // Recent Exam & Quiz History
        if (examAttempts.isNotEmpty()) {
            item {
                Card(
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                ) {
                    Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Recent Assessments (${examAttempts.size})", style = MaterialTheme.typography.titleMedium)
                        examAttempts.take(6).forEach { att ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(att.title, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
                                    Text("${att.attemptType} • ${att.cefrLevel} ${att.nclcBand}".trim(), style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                                Text(
                                    "${att.scorePercent}%",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = if (att.passed) SuccessSage else BordeauxPrimary
                                )
                            }
                        }
                    }
                }
            }
        }

        // Study Preferences & Sign Out
        item {
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
            ) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("Synced Study Preferences", style = MaterialTheme.typography.titleMedium)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf("TEF", "TCF").forEach { exam ->
                            FilterChip(
                                selected = profile.targetExam == exam,
                                onClick = { viewModel.updatePreferences(exam, profile.targetCefr, profile.dailyXpGoal) },
                                label = { Text("Target: $exam") },
                                modifier = Modifier.height(48.dp)
                            )
                        }
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf(30L, 50L, 100L).forEach { goal ->
                            FilterChip(
                                selected = profile.dailyXpGoal == goal,
                                onClick = { viewModel.updatePreferences(profile.targetExam, profile.targetCefr, goal) },
                                label = { Text("$goal XP/day") },
                                modifier = Modifier.height(48.dp)
                            )
                        }
                    }
                    Spacer(Modifier.height(6.dp))
                    OutlinedButton(
                        onClick = onSignOut,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .testTag("sign_out_button")
                    ) {
                        Icon(Icons.AutoMirrored.Rounded.Logout, contentDescription = null)
                        Spacer(Modifier.width(8.dp))
                        Text("Sign Out")
                    }
                }
            }
        }
    }
}

@Composable
private fun BoutiqueItemCard(
    item: BoutiqueItem,
    isOwned: Boolean,
    isEquipped: Boolean,
    canAfford: Boolean,
    onAction: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = if (isEquipped) BordeauxSoftTint else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
        border = BorderStroke(if (isEquipped) 2.dp else 1.dp, if (isEquipped) BordeauxPrimary else MaterialTheme.colorScheme.outline),
        modifier = Modifier.width(172.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(item.name, style = MaterialTheme.typography.titleSmall, maxLines = 1)
            Text(item.description, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, minLines = 2, maxLines = 2)
            Button(
                onClick = onAction,
                enabled = isOwned || canAfford,
                colors = ButtonDefaults.buttonColors(
                    containerColor = when {
                        isEquipped -> SuccessSage
                        isOwned -> SageDeep
                        else -> BordeauxPrimary
                    }
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("boutique_btn_${item.id}")
            ) {
                Text(
                    when {
                        isEquipped -> "Equipped"
                        isOwned -> "Equip"
                        else -> "${item.costPlumes} Plumes"
                    },
                    color = CreamCard,
                    style = MaterialTheme.typography.labelMedium
                )
            }
        }
    }
}

@Composable
private fun SkillRow(label: String, score: Int) {
    Column {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(label, style = MaterialTheme.typography.bodyMedium)
            Text("$score%", style = MaterialTheme.typography.labelLarge, color = BordeauxPrimary)
        }
        Spacer(Modifier.height(4.dp))
        LinearProgressIndicator(
            progress = { (score / 100f).coerceIn(0f, 1f) },
            modifier = Modifier
                .fillMaxWidth()
                .height(7.dp)
                .clip(RoundedCornerShape(50)),
            color = SageDeep
        )
    }
}

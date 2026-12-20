package com.example.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.NotificationsActive
import androidx.compose.material.icons.rounded.School
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.example.data.FrenchCurriculumCatalog
import com.example.data.MistakeBookEngine
import com.example.model.BoutiqueItem
import com.example.model.DailyLog
import com.example.model.ExamAttempt
import com.example.model.LearnerProfile
import com.example.model.PaymentReceipt
import com.example.model.SavedPhrase
import com.example.model.UserEntitlement
import com.example.notifications.StudyReminderScheduler
import com.example.ui.components.PipMascot
import com.example.ui.components.PipMood
import com.example.ui.components.PlanAndBillingCard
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
    onRetakeOnboarding: () -> Unit = {},
    onSignOut: () -> Unit,
    entitlement: UserEntitlement = UserEntitlement(),
    receipts: List<PaymentReceipt> = emptyList(),
    isSandboxMode: Boolean = true,
    onOpenPaywall: () -> Unit = {},
    onResetSandboxToFree: () -> Unit = {}
) {
    val context = LocalContext.current
    val todayKey = remember { java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.US).format(java.util.Date()) }
    val todayLog = dailyLogs.find { it.dateKey == todayKey }
    val quests = remember(todayLog) { FrenchCurriculumCatalog.dailyQuestsFor(todayLog) }
    val rankTitle = FrenchCurriculumCatalog.rankTitleForXp(profile.weeklyXp)

    var reminderConfig by remember { mutableStateOf(StudyReminderScheduler.readConfig(context)) }
    var reminderNotice by remember { mutableStateOf<String?>(null) }
    val notificationPermLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            StudyReminderScheduler.saveAndApply(context, true, reminderConfig.hour, reminderConfig.minute)
            reminderConfig = reminderConfig.copy(enabled = true)
            reminderNotice = "Daily reminder scheduled for %02d:%02d.".format(reminderConfig.hour, reminderConfig.minute)
        } else {
            reminderNotice = "Allow notification permission in Settings to receive daily reminders."
        }
    }

    val visibleAttempts = remember(examAttempts) {
        examAttempts.filter {
            it.sectionCode != "SRS_REVIEW" && it.sectionCode != MistakeBookEngine.MISTAKE_SECTION_CODE
        }
    }

    var subTab by remember { mutableIntStateOf(0) } // 0 = Overview, 1 = Phrasebook, 2 = Boutique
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
        contentPadding = PaddingValues(start = 20.dp, top = 14.dp, end = 20.dp, bottom = 36.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        // Airy Profile Header
        item {
            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = CreamCard),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
            ) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        PipMascot(
                            size = 80.dp,
                            mood = PipMood.CELEBRATING,
                            equippedHatId = profile.equippedHatId,
                            equippedScarfStyle = profile.equippedScarfStyle
                        )
                        Spacer(Modifier.width(14.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(profile.displayName, style = MaterialTheme.typography.headlineMedium, color = BordeauxPrimary)
                            Text(
                                text = "$rankTitle • ${profile.totalXp} XP",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        ProfileStatBadge(
                            label = "Streak",
                            value = "${profile.currentStreak}d",
                            container = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
                            accent = StreakFlame,
                            modifier = Modifier.weight(1f)
                        )
                        ProfileStatBadge(
                            label = "Plumes",
                            value = "${profile.goldPlumes}",
                            container = GoldSoftTint,
                            accent = Color(0xFF634817),
                            modifier = Modifier.weight(1f)
                        )
                        ProfileStatBadge(
                            label = "Lessons",
                            value = "${profile.completedLessonIds.size}",
                            container = SageSoftTint,
                            accent = SageDeep,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }

        // Clean Sub-Section Switcher so nothing crowds one giant wall
        item {
            SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                SegmentedButton(
                    selected = subTab == 0,
                    onClick = { subTab = 0 },
                    shape = SegmentedButtonDefaults.itemShape(0, 3)
                ) { Text("Overview", maxLines = 1) }
                SegmentedButton(
                    selected = subTab == 1,
                    onClick = { subTab = 1 },
                    shape = SegmentedButtonDefaults.itemShape(1, 3)
                ) { Text("Phrases (${savedPhrases.size})", maxLines = 1) }
                SegmentedButton(
                    selected = subTab == 2,
                    onClick = { subTab = 2 },
                    shape = SegmentedButtonDefaults.itemShape(2, 3)
                ) { Text("Boutique", maxLines = 1) }
            }
        }

        when (subTab) {
            0 -> {
                // Subscription Plan, Expiry & Wallet Receipts
                item {
                    PlanAndBillingCard(
                        entitlement = entitlement,
                        receipts = receipts,
                        isSandboxMode = isSandboxMode,
                        onOpenPaywall = onOpenPaywall,
                        onResetSandboxToFree = onResetSandboxToFree
                    )
                }

                // Daily Streak & 7-Day Activity Bar Chart
                item {
                    Card(
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(containerColor = CreamCard),
                        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                    ) {
                        Column(modifier = Modifier.padding(18.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Rounded.LocalFireDepartment, contentDescription = null, tint = StreakFlame)
                                Spacer(Modifier.width(6.dp))
                                Text(
                                    text = "7-Day Activity (Best: ${profile.longestStreak}d)",
                                    style = MaterialTheme.typography.titleMedium
                                )
                            }
                            Spacer(Modifier.height(14.dp))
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
                                        .height(104.dp),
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
                                                    .width(22.dp)
                                                    .height((64f * ratio).dp)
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
                        colors = CardDefaults.cardColors(containerColor = CreamCard),
                        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                    ) {
                        Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            Text("Daily Quests", style = MaterialTheme.typography.titleLarge, color = BordeauxPrimary)
                            quests.forEach { quest ->
                                val ready = quest.currentProgress >= quest.targetProgress && !quest.claimed
                                Surface(
                                    shape = RoundedCornerShape(14.dp),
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

                // 4-Skill Readiness & Trophies
                item {
                    Card(
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(containerColor = CreamCard),
                        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                    ) {
                        Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Text("${profile.targetExam} Skill Breakdown", style = MaterialTheme.typography.titleLarge, color = BordeauxPrimary)
                            SkillRow("Reading (CE)", profile.readingScore.toInt())
                            SkillRow("Listening (CO)", profile.listeningScore.toInt())
                            SkillRow("Writing (EE)", profile.writingScore.toInt())
                            SkillRow("Speaking (EO)", profile.speakingScore.toInt())

                            if (profile.passedUnitRevisionIds.isNotEmpty()) {
                                Spacer(Modifier.height(4.dp))
                                Text("Earned Trophies (${profile.passedUnitRevisionIds.size})", style = MaterialTheme.typography.titleSmall)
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

                // Recent Exam & Quiz History
                if (visibleAttempts.isNotEmpty()) {
                    item {
                        Card(
                            shape = RoundedCornerShape(22.dp),
                            colors = CardDefaults.cardColors(containerColor = CreamCard),
                            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                        ) {
                            Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                Text("Recent Assessments (${visibleAttempts.size})", style = MaterialTheme.typography.titleMedium)
                                visibleAttempts.take(5).forEachIndexed { idx, att ->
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
                                    if (idx < visibleAttempts.take(5).lastIndex) {
                                        HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.6f))
                                    }
                                }
                            }
                        }
                    }
                }

                // Study Preferences, Daily Reminders & Sign Out
                item {
                    Card(
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(containerColor = CreamCard),
                        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                    ) {
                        Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Text("Study Preferences", style = MaterialTheme.typography.titleMedium)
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
                                listOf("B1", "B2", "C1", "C2").forEach { goalCefr ->
                                    FilterChip(
                                        selected = profile.targetCefr == goalCefr,
                                        onClick = { viewModel.updatePreferences(profile.targetExam, goalCefr, profile.dailyXpGoal) },
                                        label = { Text("Goal: $goalCefr") },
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

                            HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.6f))

                            // Daily Study Reminder Controls
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                                    Icon(Icons.Rounded.NotificationsActive, contentDescription = null, tint = BordeauxPrimary, modifier = Modifier.size(20.dp))
                                    Spacer(Modifier.width(8.dp))
                                    Column {
                                        Text("Daily Study Reminder", style = MaterialTheme.typography.titleSmall)
                                        Text(
                                            text = if (reminderConfig.enabled) {
                                                "Scheduled daily at %02d:%02d".format(reminderConfig.hour, reminderConfig.minute)
                                            } else "Off — keep your streak on track",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                                Switch(
                                    checked = reminderConfig.enabled,
                                    onCheckedChange = { enabled ->
                                        if (!enabled) {
                                            StudyReminderScheduler.saveAndApply(context, false, reminderConfig.hour, reminderConfig.minute)
                                            reminderConfig = reminderConfig.copy(enabled = false)
                                            reminderNotice = "Daily study reminder turned off."
                                        } else {
                                            val needsPerm = Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
                                                ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED
                                            if (needsPerm) {
                                                notificationPermLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                                            } else {
                                                StudyReminderScheduler.saveAndApply(context, true, reminderConfig.hour, reminderConfig.minute)
                                                reminderConfig = reminderConfig.copy(enabled = true)
                                                reminderNotice = "Daily reminder scheduled for %02d:%02d.".format(reminderConfig.hour, reminderConfig.minute)
                                            }
                                        }
                                    },
                                    modifier = Modifier.testTag("daily_reminder_switch")
                                )
                            }

                            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                val presets = listOf(8 to 30, 12 to 30, 19 to 0, 21 to 0)
                                items(presets) { (h, m) ->
                                    val active = reminderConfig.hour == h && reminderConfig.minute == m
                                    FilterChip(
                                        selected = active,
                                        onClick = {
                                            reminderConfig = reminderConfig.copy(hour = h, minute = m)
                                            if (reminderConfig.enabled) {
                                                StudyReminderScheduler.saveAndApply(context, true, h, m)
                                                reminderNotice = "Updated reminder time to %02d:%02d.".format(h, m)
                                            } else {
                                                StudyReminderScheduler.saveAndApply(context, false, h, m)
                                            }
                                        },
                                        label = { Text("%02d:%02d".format(h, m)) },
                                        modifier = Modifier.height(48.dp)
                                    )
                                }
                            }

                            if (reminderConfig.enabled) {
                                OutlinedButton(
                                    onClick = {
                                        val sent = StudyReminderScheduler.showReminderNotification(context)
                                        reminderNotice = if (sent) "Test reminder sent!" else "Notification permission required."
                                    },
                                    shape = RoundedCornerShape(14.dp),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(48.dp)
                                        .testTag("test_reminder_button")
                                ) {
                                    Text("Send Test Reminder")
                                }
                            }

                            reminderNotice?.let { note ->
                                Text(note, style = MaterialTheme.typography.bodySmall, color = SageDeep)
                            }

                            HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.6f))

                            OutlinedButton(
                                onClick = onRetakeOnboarding,
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(48.dp)
                                    .testTag("retake_onboarding_button")
                            ) {
                                Icon(Icons.Rounded.School, contentDescription = null)
                                Spacer(Modifier.width(8.dp))
                                Text("Retake Level Check & Goals")
                            }

                            Spacer(Modifier.height(2.dp))
                            OutlinedButton(
                                onClick = onSignOut,
                                shape = RoundedCornerShape(14.dp),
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

            1 -> {
                // Dedicated Spacious Cloud Phrasebook Tab
                item {
                    OutlinedTextField(
                        value = phraseQuery,
                        onValueChange = { phraseQuery = it },
                        placeholder = { Text("Search saved French phrases...") },
                        singleLine = true,
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.fillMaxWidth()
                    )
                }

                if (filteredPhrases.isEmpty()) {
                    item {
                        Card(
                            shape = RoundedCornerShape(22.dp),
                            colors = CardDefaults.cardColors(containerColor = CreamCard),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text("No Saved Phrases Yet", style = MaterialTheme.typography.titleMedium, color = BordeauxPrimary)
                                Text(
                                    text = "Bookmark phrases from Live Translator, Pip Chat, or the Home card to review them anytime.",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                } else {
                    items(filteredPhrases, key = { it.id }) { phrase ->
                        Card(
                            shape = RoundedCornerShape(18.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = if (phrase.mastered) SageSoftTint.copy(alpha = 0.45f) else CreamCard
                            ),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(start = 14.dp, top = 12.dp, end = 6.dp, bottom = 12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                    Text(phrase.frenchText, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                    Text(phrase.sourceText, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    if (phrase.ipaText.isNotBlank()) {
                                        Text(phrase.ipaText, style = MaterialTheme.typography.labelSmall, color = SageDeep)
                                    }
                                }
                                IconButton(onClick = { onPlayFrench(phrase.frenchText, false) }) {
                                    Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = "Listen", tint = BordeauxPrimary, modifier = Modifier.size(20.dp))
                                }
                                IconButton(onClick = { viewModel.togglePhraseMastered(phrase.id, !phrase.mastered) }) {
                                    Icon(
                                        Icons.Rounded.CheckCircle,
                                        contentDescription = "Mark mastered",
                                        tint = if (phrase.mastered) SuccessSage else MaterialTheme.colorScheme.outline,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                                IconButton(onClick = { viewModel.deletePhrase(phrase.id) }) {
                                    Icon(Icons.Rounded.DeleteOutline, contentDescription = "Delete phrase", modifier = Modifier.size(20.dp))
                                }
                            }
                        }
                    }
                }
            }

            else -> {
                // Dedicated Spacious Pip's Boutique Tab (2-Column Grid)
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text("Pip's Boutique", style = MaterialTheme.typography.titleLarge, color = BordeauxPrimary)
                            Text("Customize Pip's hat & scarf", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Surface(color = GoldSoftTint, shape = RoundedCornerShape(50)) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(Icons.Rounded.AutoAwesome, contentDescription = null, tint = GoldTertiary, modifier = Modifier.size(16.dp))
                                Spacer(Modifier.width(4.dp))
                                Text("${profile.goldPlumes} Plumes", style = MaterialTheme.typography.labelLarge, color = Color(0xFF634817))
                            }
                        }
                    }
                }

                items(FrenchCurriculumCatalog.boutiqueItems.chunked(2)) { pair ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        pair.forEach { item ->
                            BoutiqueItemCard(
                                item = item,
                                isOwned = item.id in profile.ownedAccessoryIds || item.costPlumes == 0,
                                isEquipped = profile.equippedHatId == item.id || profile.equippedScarfStyle == item.id,
                                canAfford = profile.goldPlumes >= item.costPlumes,
                                onAction = { viewModel.buyOrEquipAccessory(item.id, item.category, item.costPlumes) },
                                modifier = Modifier.weight(1f)
                            )
                        }
                        if (pair.size == 1) {
                            Spacer(Modifier.weight(1f))
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ProfileStatBadge(
    label: String,
    value: String,
    container: Color,
    accent: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = container,
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.padding(vertical = 10.dp, horizontal = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(value, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = accent)
            Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
private fun BoutiqueItemCard(
    item: BoutiqueItem,
    isOwned: Boolean,
    isEquipped: Boolean,
    canAfford: Boolean,
    onAction: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isEquipped) BordeauxSoftTint.copy(alpha = 0.65f) else CreamCard
        ),
        border = BorderStroke(if (isEquipped) 1.5.dp else 1.dp, if (isEquipped) BordeauxPrimary else MaterialTheme.colorScheme.outline),
        modifier = modifier
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(item.name, style = MaterialTheme.typography.titleSmall, maxLines = 1)
            Text(item.description, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, minLines = 2, maxLines = 2)
            Button(
                onClick = onAction,
                enabled = isOwned || canAfford,
                shape = RoundedCornerShape(14.dp),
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

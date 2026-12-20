package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.WorkspacePremium
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.model.DailyAiQuotaStatus
import com.example.ui.theme.BordeauxDeep
import com.example.ui.theme.BordeauxSoftTint
import com.example.ui.theme.GoldSoftTint
import com.example.ui.theme.GoldTertiary
import com.example.ui.theme.SageDeep
import com.example.ui.theme.SageSoftTint

@Composable
fun ProCrestBadge(
    label: String = "PRO",
    modifier: Modifier = Modifier
) {
    Surface(
        color = GoldSoftTint,
        shape = RoundedCornerShape(50),
        border = BorderStroke(1.dp, GoldTertiary.copy(alpha = 0.8f)),
        modifier = modifier
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(3.dp)
        ) {
            Icon(
                imageVector = Icons.Rounded.WorkspacePremium,
                contentDescription = "Allo Pro",
                tint = Color(0xFF634817),
                modifier = Modifier.size(12.dp)
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF634817)
            )
        }
    }
}

@Composable
fun QuotaRemainingPill(
    status: DailyAiQuotaStatus,
    onUpgradeClick: () -> Unit,
    modifier: Modifier = Modifier,
    testTag: String = "quota_remaining_pill"
) {
    if (status.isPro) return
    val exhausted = !status.isAllowed
    Surface(
        onClick = onUpgradeClick,
        shape = RoundedCornerShape(50),
        color = if (exhausted) BordeauxSoftTint else SageSoftTint,
        border = BorderStroke(1.dp, if (exhausted) BordeauxDeep.copy(alpha = 0.45f) else SageDeep.copy(alpha = 0.35f)),
        modifier = modifier
            .minimumInteractiveComponentSize()
            .testTag(testTag)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = if (exhausted) Icons.Rounded.WorkspacePremium else Icons.Rounded.AutoAwesome,
                contentDescription = null,
                tint = if (exhausted) BordeauxDeep else SageDeep,
                modifier = Modifier.size(14.dp)
            )
            Spacer(Modifier.width(4.dp))
            Text(
                text = if (exhausted) "0/${status.limit} left • Upgrade" else "${status.remaining}/${status.limit} left today",
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.SemiBold,
                color = if (exhausted) BordeauxDeep else SageDeep
            )
        }
    }
}

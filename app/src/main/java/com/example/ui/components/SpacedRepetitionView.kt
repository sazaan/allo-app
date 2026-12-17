package com.example.ui.components

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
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
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Psychology
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.model.SrsDeckCard
import com.example.model.SrsRating
import com.example.ui.theme.BordeauxPrimary
import com.example.ui.theme.BordeauxSoftTint
import com.example.ui.theme.CreamCard
import com.example.ui.theme.ErrorCrimson
import com.example.ui.theme.GoldSoftTint
import com.example.ui.theme.GoldTertiary
import com.example.ui.theme.SageDeep
import com.example.ui.theme.SageSoftTint
import com.example.ui.theme.SuccessSage

@Composable
fun SpacedRepetitionReviewView(
    cards: List<SrsDeckCard>,
    currentIndex: Int,
    revealed: Boolean,
    reviewedCount: Int,
    completed: Boolean,
    earnedXp: Int,
    earnedPlumes: Int,
    equippedHatId: String,
    equippedScarfStyle: String,
    isPipSpeaking: Boolean,
    onReveal: () -> Unit,
    onRate: (SrsRating) -> Unit,
    onPlayAudio: (String, Boolean) -> Unit,
    onClose: () -> Unit
) {
    BackHandler(onBack = onClose)

    if (completed || cards.isEmpty()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {
            Spacer(Modifier.height(16.dp))
            PipMascot(
                size = 156.dp,
                mood = PipMood.CELEBRATING,
                equippedHatId = equippedHatId,
                equippedScarfStyle = equippedScarfStyle
            )
            Spacer(Modifier.height(16.dp))
            Text(
                text = if (cards.isEmpty()) "All Caught Up!" else "Memory Strengthened!",
                style = MaterialTheme.typography.displayMedium,
                color = BordeauxPrimary,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = if (cards.isEmpty()) {
                    "Complete more lessons or bookmark phrases from Live Translation to grow your review deck."
                } else {
                    "You reviewed $reviewedCount vocabulary cards (+$earnedXp XP, +$earnedPlumes Plumes). Pip scheduled each card using SM-2 intervals across all your devices."
                },
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(28.dp))
            Button(
                onClick = onClose,
                colors = ButtonDefaults.buttonColors(containerColor = BordeauxPrimary),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .testTag("srs_done_button")
            ) {
                Text("Back to Learning Path")
            }
        }
        return
    }

    val card = cards.getOrElse(currentIndex) { cards.last() }
    val progress = (currentIndex + 1).toFloat() / cards.size.coerceAtLeast(1).toFloat()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 20.dp, vertical = 14.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onClose, modifier = Modifier.testTag("close_srs_button")) {
                Icon(Icons.Rounded.Close, contentDescription = "Close memory review")
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Spaced Repetition • Card ${currentIndex + 1}/${cards.size}",
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.height(4.dp))
                LinearProgressIndicator(
                    progress = { progress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .clip(RoundedCornerShape(50)),
                    color = SageDeep
                )
            }
            Spacer(Modifier.width(10.dp))
            Surface(color = GoldSoftTint, shape = RoundedCornerShape(50)) {
                Text(
                    text = "Box ${card.state.box}",
                    style = MaterialTheme.typography.labelLarge,
                    color = Color(0xFF634817),
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                )
            }
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Spacer(Modifier.height(8.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                PipMascot(
                    size = 76.dp,
                    mood = if (isPipSpeaking) PipMood.SPEAKING else PipMood.IDLE,
                    equippedHatId = equippedHatId,
                    equippedScarfStyle = equippedScarfStyle
                )
                Spacer(Modifier.width(10.dp))
                Column {
                    Text(card.originLabel, style = MaterialTheme.typography.labelMedium, color = SageDeep)
                    Text(
                        text = if (revealed) "How easily did you recall this?" else "Listen & try recalling the meaning first:",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.5.dp, BordeauxPrimary.copy(alpha = 0.4f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(22.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Rounded.Psychology, contentDescription = null, tint = BordeauxPrimary)
                        Spacer(Modifier.width(6.dp))
                        Text(card.cefrCode, style = MaterialTheme.typography.labelLarge, color = BordeauxPrimary)
                    }

                    Text(
                        text = card.french,
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold
                    )

                    AudioPlayButtonRow(
                        frenchText = card.french,
                        onPlayNormal = { onPlayAudio(it, false) },
                        onPlaySlow = { onPlayAudio(it, true) }
                    )

                    AnimatedVisibility(visible = revealed) {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Spacer(Modifier.height(4.dp))
                            Surface(
                                color = SageSoftTint,
                                shape = RoundedCornerShape(16.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Text(
                                        text = card.english,
                                        style = MaterialTheme.typography.titleLarge,
                                        fontWeight = FontWeight.Bold,
                                        color = SageDeep
                                    )
                                    if (card.ipa.isNotBlank()) {
                                        Text(
                                            text = card.ipa,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }
                            if (card.tip.isNotBlank()) {
                                Surface(
                                    color = GoldSoftTint,
                                    shape = RoundedCornerShape(14.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                                        Icon(Icons.Rounded.AutoAwesome, contentDescription = null, tint = GoldTertiary, modifier = Modifier.size(18.dp))
                                        Spacer(Modifier.width(8.dp))
                                        Text(card.tip, style = MaterialTheme.typography.bodySmall)
                                    }
                                }
                            }
                        }
                    }
                }
            }
            Spacer(Modifier.height(12.dp))
        }

        if (!revealed) {
            Button(
                onClick = onReveal,
                colors = ButtonDefaults.buttonColors(containerColor = BordeauxPrimary),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
                    .testTag("srs_reveal_button")
            ) {
                Icon(Icons.Rounded.Visibility, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text("Reveal Meaning & IPA")
            }
        } else {
            Text(
                text = "Rate your recall to schedule next review:",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                SrsRatingButton(
                    rating = SrsRating.AGAIN,
                    color = ErrorCrimson,
                    onClick = { onRate(SrsRating.AGAIN) },
                    modifier = Modifier.weight(1f)
                )
                SrsRatingButton(
                    rating = SrsRating.HARD,
                    color = GoldTertiary,
                    onClick = { onRate(SrsRating.HARD) },
                    modifier = Modifier.weight(1f)
                )
                SrsRatingButton(
                    rating = SrsRating.GOOD,
                    color = BordeauxPrimary,
                    onClick = { onRate(SrsRating.GOOD) },
                    modifier = Modifier.weight(1f)
                )
                SrsRatingButton(
                    rating = SrsRating.EASY,
                    color = SuccessSage,
                    onClick = { onRate(SrsRating.EASY) },
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
private fun SrsRatingButton(
    rating: SrsRating,
    color: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(containerColor = color),
        shape = RoundedCornerShape(14.dp),
        modifier = modifier
            .height(56.dp)
            .testTag("srs_rate_${rating.name.lowercase()}")
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(rating.label, style = MaterialTheme.typography.labelLarge, color = CreamCard, maxLines = 1)
            Text(rating.hint, style = MaterialTheme.typography.labelSmall, color = CreamCard.copy(alpha = 0.85f), maxLines = 1)
        }
    }
}

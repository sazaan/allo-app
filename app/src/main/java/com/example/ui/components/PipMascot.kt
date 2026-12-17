package com.example.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.ui.graphics.drawscope.withTransform
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.ui.theme.BordeauxDeep
import com.example.ui.theme.BordeauxPrimary
import com.example.ui.theme.BordeauxRose
import com.example.ui.theme.CreamBackground
import com.example.ui.theme.CreamCard
import com.example.ui.theme.EspressoInk
import com.example.ui.theme.GoldCrest
import com.example.ui.theme.GoldHoney
import com.example.ui.theme.GoldTertiary
import com.example.ui.theme.SageDeep
import com.example.ui.theme.SageSecondary
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

enum class PipMood {
    IDLE,
    LISTENING,
    SPEAKING,
    CELEBRATING,
    ENCOURAGING
}

/**
 * Polished animated Compose Canvas mascot of Pip, the Allo parrot.
 * Directly honors the user's SVG design (burgundy plumage, ivory chest, sage scarf,
 * golden swept crest, curved beak, blinking eye, waving wing) while adding rich gradients,
 * cheek blush, scarf texture, reactive voice/celebration animations, and unlockable boutique accessories.
 */
@Composable
fun PipMascot(
    modifier: Modifier = Modifier,
    size: Dp = 140.dp,
    mood: PipMood = PipMood.IDLE,
    equippedHatId: String = "none",
    equippedScarfStyle: String = "scarf_sage"
) {
    val infiniteTransition = rememberInfiniteTransition(label = "pip_motion")

    // 1. Subtle breathing & float rhythm
    val breathePhase by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = (2f * PI).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = when (mood) {
                    PipMood.CELEBRATING -> 900
                    PipMood.SPEAKING -> 1100
                    else -> 2800
                },
                easing = LinearEasing
            ),
            repeatMode = RepeatMode.Restart
        ),
        label = "breathe"
    )

    // 2. Natural double-blink cycle every 5.4s
    val blinkClock by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 5400, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "blink"
    )
    val eyeScaleY = when {
        mood == PipMood.CELEBRATING -> 0.85f
        blinkClock in 0.61f..0.64f -> 0.08f
        blinkClock in 0.88f..0.91f -> 0.08f
        else -> 1f
    }

    // 3. Wing wave cycle
    val wingClock by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = if (mood == PipMood.CELEBRATING) 700 else 5200,
                easing = LinearEasing
            ),
            repeatMode = RepeatMode.Restart
        ),
        label = "wing"
    )
    val wingAngle = when (mood) {
        PipMood.CELEBRATING -> -14f + sin(wingClock * 2f * PI).toFloat() * 14f
        PipMood.SPEAKING -> -4f + sin(wingClock * 6f * PI).toFloat() * 5f
        PipMood.LISTENING -> 2f
        else -> when {
            wingClock < 0.14f -> 0f
            wingClock < 0.24f -> -15f * ((wingClock - 0.14f) / 0.10f)
            wingClock < 0.34f -> -15f + 18f * ((wingClock - 0.24f) / 0.10f)
            wingClock < 0.44f -> 3f - 12f * ((wingClock - 0.34f) / 0.10f)
            wingClock < 0.56f -> -9f * (1f - (wingClock - 0.44f) / 0.12f)
            else -> 0f
        }
    }

    // 4. Beak chatter when speaking
    val speakPhase by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = (2f * PI).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 360, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "speak"
    )
    val lowerBeakDrop = if (mood == PipMood.SPEAKING) {
        (0.5f + 0.5f * sin(speakPhase)) * 5.5f
    } else 0f

    // 5. Listening sound rings pulse
    val listenPulse by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1500, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "listen_pulse"
    )

    val scarfPrimary = when (equippedScarfStyle) {
        "scarf_gold" -> Color(0xFFC0934A)
        "scarf_royal" -> Color(0xFF476A8A)
        "scarf_rose" -> Color(0xFFA85C6E)
        else -> SageSecondary
    }
    val scarfShadow = when (equippedScarfStyle) {
        "scarf_gold" -> Color(0xFF946E2E)
        "scarf_royal" -> Color(0xFF314D68)
        "scarf_rose" -> Color(0xFF834252)
        else -> SageDeep
    }

    val staticPaths = androidx.compose.runtime.remember {
        object {
            val outerTail = Path().apply {
                moveTo(144f, 182f)
                cubicTo(162f, 200f, 186f, 224f, 204f, 244f)
                cubicTo(192f, 251f, 169f, 236f, 150f, 214f)
                cubicTo(142f, 204f, 138f, 192f, 139f, 184f)
                close()
            }
            val innerTail = Path().apply {
                moveTo(152f, 192f)
                cubicTo(168f, 208f, 186f, 226f, 198f, 240f)
                cubicTo(190f, 244f, 172f, 232f, 156f, 214f)
                cubicTo(149f, 205f, 146f, 197f, 146f, 192f)
                close()
            }
            val rearCrest = Path().apply {
                moveTo(124f, 48f)
                cubicTo(138f, 36f, 152f, 28f, 168f, 26f)
                cubicTo(160f, 40f, 146f, 50f, 134f, 54f)
                close()
            }
            val frontCrest = Path().apply {
                moveTo(106f, 50f)
                cubicTo(108f, 38f, 114f, 28f, 122f, 20f)
                cubicTo(124f, 34f, 120f, 46f, 114f, 54f)
                close()
            }
            val heroCrest = Path().apply {
                moveTo(114f, 46f)
                cubicTo(122f, 28f, 136f, 12f, 152f, 4f)
                cubicTo(150f, 22f, 142f, 40f, 130f, 52f)
                close()
            }
            val lowerBeak = Path().apply {
                moveTo(85f, 93f)
                cubicTo(81f, 93f, 76f, 94f, 71f, 96f)
                cubicTo(70f, 102f, 70f, 108f, 72f, 113f)
                cubicTo(75f, 119f, 81f, 121f, 85f, 117f)
                cubicTo(88f, 113f, 88f, 104f, 87f, 99f)
                cubicTo(87f, 96f, 86f, 94f, 85f, 93f)
                close()
            }
            val upperBeak = Path().apply {
                moveTo(84f, 75f)
                cubicTo(73f, 75f, 63f, 79f, 57f, 86f)
                cubicTo(56f, 92f, 56f, 98f, 57f, 105f)
                cubicTo(59f, 111f, 63f, 115f, 69f, 114f)
                cubicTo(65f, 107f, 67f, 100f, 71f, 96f)
                cubicTo(76f, 94f, 81f, 93f, 85f, 93f)
                close()
            }
            val beakSeam = Path().apply {
                moveTo(85f, 94f)
                cubicTo(80f, 94f, 75f, 95f, 71f, 97f)
            }
            val scarfBand = Path().apply {
                moveTo(82f, 116f)
                cubicTo(96f, 132f, 140f, 142f, 156f, 128f)
                lineTo(160f, 144f)
                cubicTo(142f, 158f, 96f, 150f, 78f, 132f)
                close()
            }
            val scarfHighlight = Path().apply {
                moveTo(86f, 125f)
                cubicTo(104f, 139f, 136f, 145f, 152f, 136f)
            }
            val wingPath = Path().apply {
                moveTo(113f, 150f)
                cubicTo(116f, 136f, 126f, 120f, 142f, 108f)
                cubicTo(150f, 104f, 158f, 104f, 163f, 108f)
                cubicTo(168f, 120f, 168f, 136f, 162f, 148f)
                cubicTo(154f, 158f, 138f, 162f, 126f, 158f)
                cubicTo(118f, 156f, 113f, 154f, 113f, 150f)
                close()
            }
            val feather1 = Path().apply {
                moveTo(134f, 148f)
                cubicTo(140f, 136f, 148f, 124f, 156f, 116f)
            }
            val feather2 = Path().apply {
                moveTo(126f, 153f)
                cubicTo(130f, 143f, 136f, 133f, 143f, 125f)
            }
            val dynamicScarfTail = Path()
            val dynamicBrow = Path()
        }
    }

    Canvas(
        modifier = modifier
            .size(size)
            .semantics {
                contentDescription = "Pip, the Allo parrot mascot"
            }
    ) {
        // Map SVG viewBox (54, 0, 158, 256) cleanly into Canvas bounds
        val vbLeft = 46f
        val vbWidth = 174f
        val vbHeight = 256f
        val scaleFactor = minOf(this.size.width / vbWidth, this.size.height / vbHeight)
        val offsetX = (this.size.width - vbWidth * scaleFactor) / 2f - vbLeft * scaleFactor
        val offsetY = (this.size.height - vbHeight * scaleFactor) / 2f

        val bobY = when (mood) {
            PipMood.CELEBRATING -> sin(breathePhase) * 4.5f
            else -> sin(breathePhase) * 1.8f
        }
        val headTilt = when (mood) {
            PipMood.LISTENING -> -4.5f
            PipMood.ENCOURAGING -> 3.5f
            else -> 0f
        }

        // Listening ambient acoustic arcs behind Pip
        if (mood == PipMood.LISTENING) {
            val center = Offset(this.size.width * 0.44f, this.size.height * 0.34f)
            val baseR = this.size.minDimension * 0.30f
            for (ring in 0..1) {
                val progress = (listenPulse + ring * 0.45f) % 1f
                drawCircle(
                    color = SageSecondary.copy(alpha = (1f - progress) * 0.38f),
                    radius = baseR + progress * this.size.minDimension * 0.16f,
                    center = center,
                    style = Stroke(width = 3.dp.toPx())
                )
            }
        }

        withTransform({
            translate(left = offsetX, top = offsetY + bobY * scaleFactor)
            scale(scaleX = scaleFactor, scaleY = scaleFactor, pivot = Offset.Zero)
        }) {
            // Soft ground shadow beneath Pip's perch
            drawOval(
                color = BordeauxDeep.copy(alpha = 0.11f),
                topLeft = Offset(80f, 228f),
                size = Size(86f, 14f)
            )

            // 1. Long tail feathers (behind body)
            drawPath(
                path = staticPaths.outerTail,
                brush = Brush.linearGradient(
                    colors = listOf(BordeauxDeep, Color(0xFF431521)),
                    start = Offset(140f, 182f),
                    end = Offset(204f, 246f)
                )
            )

            drawPath(
                path = staticPaths.innerTail,
                brush = Brush.linearGradient(
                    colors = listOf(BordeauxPrimary, BordeauxDeep),
                    start = Offset(148f, 192f),
                    end = Offset(198f, 242f)
                )
            )

            // 2. Golden feet
            drawFoot(106f, 208f, 16f, hasBackToe = true)
            drawFoot(140f, 210f, 14f, hasBackToe = false)

            // 3. Torso with soft plumage gradient
            drawOval(
                brush = Brush.radialGradient(
                    colors = listOf(BordeauxRose.copy(alpha = 0.95f), BordeauxPrimary, BordeauxDeep),
                    center = Offset(112f, 146f),
                    radius = 78f
                ),
                topLeft = Offset(82f, 104f),
                size = Size(88f, 116f)
            )

            // 4. Ivory cream chest with subtle warm contour
            drawOval(
                brush = Brush.verticalGradient(
                    colors = listOf(CreamCard, CreamBackground, Color(0xFFF1E8D9)),
                    startY = 142f,
                    endY = 212f
                ),
                topLeft = Offset(85f, 142f),
                size = Size(50f, 68f)
            )

            // 5. Head, Crest, Eye, Beak & Hats (with optional listening/encouraging head tilt)
            rotate(degrees = headTilt, pivot = Offset(112f, 116f)) {
                // Crest feathers (swept back with luminous gold depth)
                drawPath(staticPaths.rearCrest, color = GoldTertiary)
                drawPath(staticPaths.frontCrest, color = GoldTertiary)
                drawPath(
                    path = staticPaths.heroCrest,
                    brush = Brush.linearGradient(
                        colors = listOf(GoldCrest, GoldHoney, GoldTertiary),
                        start = Offset(152f, 4f),
                        end = Offset(114f, 50f)
                    )
                )

                // Head circle
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(BordeauxRose, BordeauxPrimary, BordeauxDeep),
                        center = Offset(102f, 70f),
                        radius = 52f
                    ),
                    radius = 40f,
                    center = Offset(110f, 80f)
                )

                // Soft warm cheek blush
                drawOval(
                    color = Color(0xFFD96B78).copy(alpha = 0.42f),
                    topLeft = Offset(118f, 89f),
                    size = Size(16f, 10f)
                )

                // Expressive brow
                val browOffsetY = if (mood == PipMood.ENCOURAGING) -2.5f else 0f
                staticPaths.dynamicBrow.reset()
                staticPaths.dynamicBrow.moveTo(104f, 62f + browOffsetY)
                staticPaths.dynamicBrow.cubicTo(110f, 56.5f + browOffsetY, 119f, 56f + browOffsetY, 125f, 58f + browOffsetY)
                drawPath(
                    path = staticPaths.dynamicBrow,
                    color = BordeauxDeep,
                    style = Stroke(width = 3.6f, cap = StrokeCap.Round)
                )

                // Blinking eye
                withTransform({
                    scale(scaleX = 1f, scaleY = eyeScaleY, pivot = Offset(116f, 76f))
                }) {
                    drawOval(
                        color = CreamCard,
                        topLeft = Offset(104f, 63f),
                        size = Size(24f, 26f)
                    )
                    drawCircle(
                        color = EspressoInk,
                        radius = 6.8f,
                        center = Offset(114f, 78f)
                    )
                    drawCircle(
                        color = CreamCard,
                        radius = 2.4f,
                        center = Offset(116f, 74.5f)
                    )
                    drawCircle(
                        color = CreamCard.copy(alpha = 0.6f),
                        radius = 1.1f,
                        center = Offset(111.5f, 80.5f)
                    )
                }

                // Lower mandible (moves smoothly when Pip speaks)
                withTransform({
                    translate(top = lowerBeakDrop)
                }) {
                    drawPath(
                        path = staticPaths.lowerBeak,
                        brush = Brush.verticalGradient(
                            colors = listOf(GoldHoney, GoldTertiary),
                            startY = 93f,
                            endY = 120f
                        )
                    )
                }

                // Upper mandible with subtle highlight & nostril
                drawPath(
                    path = staticPaths.upperBeak,
                    brush = Brush.linearGradient(
                        colors = listOf(Color(0xFFF3DEAE), GoldCrest, GoldHoney),
                        start = Offset(62f, 76f),
                        end = Offset(82f, 114f)
                    )
                )
                drawPath(
                    path = staticPaths.beakSeam,
                    color = Color(0xFF8A6520),
                    style = Stroke(width = 2.5f, cap = StrokeCap.Round)
                )
                drawCircle(
                    color = Color(0xFF8A6520).copy(alpha = 0.7f),
                    radius = 2.1f,
                    center = Offset(76f, 84f)
                )

                // Equipped Head Accessories from Pip's Boutique
                when (equippedHatId) {
                    "hat_beret" -> drawParisianBeret()
                    "hat_crown" -> drawGoldenCrown()
                    "hat_glasses" -> drawCafeGlasses()
                }
            }

            // 6. Cozy Parisian Scarf (tail sway + knit texture)
            val scarfSway = sin(breathePhase + 0.8f) * 2.5f
            staticPaths.dynamicScarfTail.reset()
            staticPaths.dynamicScarfTail.moveTo(154f, 142f)
            staticPaths.dynamicScarfTail.lineTo(178f + scarfSway, 166f)
            staticPaths.dynamicScarfTail.lineTo(166f + scarfSway, 174f)
            staticPaths.dynamicScarfTail.lineTo(148f, 152f)
            staticPaths.dynamicScarfTail.close()
            drawPath(path = staticPaths.dynamicScarfTail, color = scarfShadow)

            drawPath(
                path = staticPaths.scarfBand,
                brush = Brush.linearGradient(
                    colors = listOf(scarfPrimary.copy(alpha = 0.92f), scarfPrimary, scarfShadow),
                    start = Offset(78f, 118f),
                    end = Offset(160f, 152f)
                )
            )
            // Subtle scarf stitch highlight
            drawPath(
                path = staticPaths.scarfHighlight,
                color = CreamCard.copy(alpha = 0.25f),
                style = Stroke(width = 2.2f, cap = StrokeCap.Round)
            )

            if (equippedHatId == "hat_bowtie") {
                drawBistroBowtie()
            }

            // 7. Near wing raised in a cheerful wave
            rotate(degrees = wingAngle, pivot = Offset(115f, 150f)) {
                drawPath(
                    path = staticPaths.wingPath,
                    brush = Brush.linearGradient(
                        colors = listOf(Color(0xFFB54E64), BordeauxRose, BordeauxPrimary),
                        start = Offset(158f, 106f),
                        end = Offset(116f, 158f)
                    )
                )
                drawPath(
                    path = staticPaths.feather1,
                    color = BordeauxPrimary.copy(alpha = 0.6f),
                    style = Stroke(width = 2.6f, cap = StrokeCap.Round)
                )
                drawPath(
                    path = staticPaths.feather2,
                    color = BordeauxPrimary.copy(alpha = 0.42f),
                    style = Stroke(width = 2.6f, cap = StrokeCap.Round)
                )
            }

            // Celebration golden sparkles
            if (mood == PipMood.CELEBRATING) {
                val sparkleScale = 0.7f + 0.35f * sin(breathePhase * 2f)
                drawSparkle(Offset(62f, 44f), 9f * sparkleScale, GoldCrest)
                drawSparkle(Offset(176f, 66f), 11f * sparkleScale, GoldTertiary)
                drawSparkle(Offset(186f, 122f), 7f * sparkleScale, GoldCrest)
            }
        }
    }
}

private fun DrawScope.drawFoot(x: Float, y: Float, height: Float, hasBackToe: Boolean) {
    val footStroke = Stroke(width = 5.5f, cap = StrokeCap.Round, join = StrokeJoin.Round)
    val path = Path().apply {
        moveTo(x, y)
        lineTo(x, y + height)
        moveTo(x - 9f, y + height)
        lineTo(x + 8f, y + height)
        if (hasBackToe) {
            moveTo(x, y + height)
            cubicTo(x - 5f, y + height, x - 9f, y + height + 3f, x - 11f, y + height + 7f)
        }
    }
    drawPath(path = path, color = GoldTertiary, style = footStroke)
}

private fun DrawScope.drawParisianBeret() {
    val beretBody = Path().apply {
        moveTo(76f, 54f)
        cubicTo(78f, 34f, 108f, 22f, 138f, 34f)
        cubicTo(148f, 39f, 150f, 49f, 140f, 56f)
        cubicTo(118f, 50f, 94f, 50f, 76f, 54f)
        close()
    }
    drawPath(
        path = beretBody,
        brush = Brush.linearGradient(
            colors = listOf(Color(0xFF3E3136), Color(0xFF231B1E)),
            start = Offset(82f, 28f),
            end = Offset(142f, 56f)
        )
    )
    // Little beret stem
    drawLine(
        color = EspressoInk,
        start = Offset(110f, 28f),
        end = Offset(113f, 21f),
        strokeWidth = 3f,
        cap = StrokeCap.Round
    )
}

private fun DrawScope.drawGoldenCrown() {
    val crown = Path().apply {
        moveTo(88f, 49f)
        lineTo(84f, 26f)
        lineTo(99f, 37f)
        lineTo(111f, 20f)
        lineTo(123f, 37f)
        lineTo(137f, 26f)
        lineTo(133f, 49f)
        close()
    }
    drawPath(
        path = crown,
        brush = Brush.verticalGradient(
            colors = listOf(GoldCrest, GoldTertiary),
            startY = 20f,
            endY = 49f
        )
    )
    drawCircle(color = BordeauxPrimary, radius = 2.8f, center = Offset(111f, 41f))
}

private fun DrawScope.drawCafeGlasses() {
    drawCircle(
        color = GoldCrest,
        radius = 15.5f,
        center = Offset(116f, 76f),
        style = Stroke(width = 3f)
    )
    drawLine(
        color = GoldCrest,
        start = Offset(131.5f, 76f),
        end = Offset(148f, 72f),
        strokeWidth = 3f,
        cap = StrokeCap.Round
    )
    drawLine(
        color = GoldCrest,
        start = Offset(100.5f, 76f),
        end = Offset(86f, 78f),
        strokeWidth = 2.5f,
        cap = StrokeCap.Round
    )
}

private fun DrawScope.drawBistroBowtie() {
    val leftWing = Path().apply {
        moveTo(114f, 146f)
        lineTo(98f, 138f)
        lineTo(98f, 154f)
        close()
    }
    val rightWing = Path().apply {
        moveTo(114f, 146f)
        lineTo(130f, 138f)
        lineTo(130f, 154f)
        close()
    }
    drawPath(leftWing, color = GoldCrest)
    drawPath(rightWing, color = GoldCrest)
    drawRoundRect(
        color = GoldTertiary,
        topLeft = Offset(110f, 142f),
        size = Size(8f, 8f),
        cornerRadius = CornerRadius(3f, 3f)
    )
}

private fun DrawScope.drawSparkle(center: Offset, radius: Float, color: Color) {
    val path = Path().apply {
        moveTo(center.x, center.y - radius)
        quadraticTo(center.x, center.y, center.x + radius, center.y)
        quadraticTo(center.x, center.y, center.x, center.y + radius)
        quadraticTo(center.x, center.y, center.x - radius, center.y)
        quadraticTo(center.x, center.y, center.x, center.y - radius)
        close()
    }
    drawPath(path = path, color = color)
}

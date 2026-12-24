package com.example.kidsapp.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer

// Floating bobbing animation for icons, badges, and cards
fun Modifier.floatingBobbing(
    distanceDp: Float = 6f,
    durationMs: Int = 1800
): Modifier = composed {
    val infiniteTransition = rememberInfiniteTransition(label = "floating")
    val offsetY by infiniteTransition.animateFloat(
        initialValue = -distanceDp,
        targetValue = distanceDp,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMs, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "offsetY"
    )

    this.graphicsLayer {
        translationY = offsetY
    }
}

// Subtle breathing scale effect
fun Modifier.breathingPulse(
    minScale: Float = 0.96f,
    maxScale: Float = 1.04f,
    durationMs: Int = 2000
): Modifier = composed {
    val infiniteTransition = rememberInfiniteTransition(label = "breathing")
    val scale by infiniteTransition.animateFloat(
        initialValue = minScale,
        targetValue = maxScale,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMs, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "scale"
    )

    this.graphicsLayer {
        scaleX = scale
        scaleY = scale
    }
}

// Shimmering shine overlay effect for cards & progress bars
fun Modifier.shimmerShine(
    shimmerColor: Color = Color.White.copy(alpha = 0.45f),
    durationMs: Int = 1500
): Modifier = composed {
    val transition = rememberInfiniteTransition(label = "shimmer")
    val translateAnim by transition.animateFloat(
        initialValue = -300f,
        targetValue = 600f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMs, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "shimmerTranslate"
    )

    val brush = Brush.linearGradient(
        colors = listOf(
            Color.Transparent,
            shimmerColor,
            Color.Transparent
        ),
        start = Offset(translateAnim, translateAnim),
        end = Offset(translateAnim + 150f, translateAnim + 150f)
    )

    this.drawWithContent {
        drawContent()
        drawRect(brush = brush)
    }
}

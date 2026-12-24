package com.example.kidsapp.ui.components

import android.graphics.BitmapFactory
import android.net.Uri
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import com.example.kidsapp.UserProfile

@Composable
fun AvatarDisplay(
    modifier: Modifier = Modifier,
    enableAnimation: Boolean = true
) {
    val context = LocalContext.current
    val customUri = UserProfile.customAvatarUri.value

    val customBitmap = remember(customUri) {
        if (!customUri.isNullOrBlank()) {
            try {
                val uri = Uri.parse(customUri)
                context.contentResolver.openInputStream(uri)?.use { stream ->
                    BitmapFactory.decodeStream(stream)?.asImageBitmap()
                }
            } catch (e: Exception) {
                null
            }
        } else null
    }

    val animModifier = if (enableAnimation) modifier.breathingPulse(minScale = 0.97f, maxScale = 1.03f, durationMs = 2200) else modifier

    Box(modifier = animModifier.clip(CircleShape)) {
        if (customBitmap != null) {
            Image(
                bitmap = customBitmap,
                contentDescription = "Realtime Photo Avatar",
                modifier = Modifier
                    .fillMaxSize()
                    .clip(CircleShape),
                contentScale = ContentScale.Crop
            )
        } else {
            VectorAvatar(id = UserProfile.avatarId.value, modifier = Modifier.fillMaxSize())
        }
    }
}

@Composable
fun VectorAvatar(id: Int, modifier: Modifier = Modifier) {
    Canvas(modifier = modifier.clip(CircleShape)) {
        val w = size.width
        val h = size.height
        val radius = w / 2

        when (id) {
            1 -> drawBoy(w, h, radius)
            2 -> drawGirl(w, h, radius)
            3 -> drawLion(w, h, radius)
            4 -> drawPanda(w, h, radius)
            5 -> drawRabbit(w, h, radius)
            6 -> drawFox(w, h, radius)
            else -> drawBoy(w, h, radius)
        }
    }
}

// -----------------------------------------------------------------------------
// 1. Boy (Blue Background)
// -----------------------------------------------------------------------------
private fun DrawScope.drawBoy(w: Float, h: Float, radius: Float) {
    // Background
    drawCircle(color = Color(0xFF0288D1), radius = radius, center = Offset(w / 2, h / 2))
    
    // Face
    val faceRadius = w * 0.35f
    val faceCenter = Offset(w / 2, h * 0.55f)
    drawCircle(color = Color(0xFFFFD54F), radius = faceRadius, center = faceCenter)

    // Ears
    drawCircle(color = Color(0xFFFFB300), radius = w * 0.06f, center = Offset(w * 0.15f, h * 0.55f))
    drawCircle(color = Color(0xFFFFB300), radius = w * 0.06f, center = Offset(w * 0.85f, h * 0.55f))

    // Hair (Bowl cut)
    val hairPath = Path().apply {
        moveTo(w * 0.12f, h * 0.45f)
        cubicTo(w * 0.12f, h * 0.15f, w * 0.88f, h * 0.15f, w * 0.88f, h * 0.45f)
        close()
    }
    drawPath(hairPath, color = Color(0xFF5D4037))
    
    // Eyes
    drawBoyGirlEye(w, h, Offset(w * 0.35f, h * 0.52f), Color(0xFF1976D2))
    drawBoyGirlEye(w, h, Offset(w * 0.65f, h * 0.52f), Color(0xFF1976D2))

    // Blush
    drawCircle(color = Color(0xFFFF8A65), radius = w * 0.05f, center = Offset(w * 0.25f, h * 0.62f))
    drawCircle(color = Color(0xFFFF8A65), radius = w * 0.05f, center = Offset(w * 0.75f, h * 0.62f))

    // Smile
    drawArc(
        color = Color(0xFFD32F2F),
        startAngle = 20f, sweepAngle = 140f, useCenter = false,
        topLeft = Offset(w * 0.4f, h * 0.62f), size = Size(w * 0.2f, h * 0.12f),
        style = Stroke(width = w * 0.03f, cap = StrokeCap.Round)
    )
}

// -----------------------------------------------------------------------------
// 2. Girl (Pink Background)
// -----------------------------------------------------------------------------
private fun DrawScope.drawGirl(w: Float, h: Float, radius: Float) {
    // Background
    drawCircle(color = Color(0xFFC2185B), radius = radius, center = Offset(w / 2, h / 2))
    
    // Blonde Hair Base
    drawCircle(color = Color(0xFFFFEB3B), radius = w * 0.4f, center = Offset(w / 2, h * 0.5f))

    // Face
    val faceRadius = w * 0.28f
    val faceCenter = Offset(w / 2, h * 0.55f)
    drawCircle(color = Color(0xFFFFE0B2), radius = faceRadius, center = faceCenter)

    // Hair Bangs (Curve over forehead)
    val bangsPath = Path().apply {
        moveTo(w * 0.22f, h * 0.5f)
        cubicTo(w * 0.22f, h * 0.2f, w * 0.78f, h * 0.2f, w * 0.78f, h * 0.5f)
        quadraticTo(w * 0.5f, h * 0.35f, w * 0.22f, h * 0.5f)
        close()
    }
    drawPath(bangsPath, color = Color(0xFFFFD54F))

    // Pink Bow
    drawCircle(color = Color(0xFFE91E63), radius = w * 0.08f, center = Offset(w * 0.3f, h * 0.25f))
    drawCircle(color = Color(0xFFE91E63), radius = w * 0.08f, center = Offset(w * 0.46f, h * 0.25f))
    drawCircle(color = Color(0xFFFFB300), radius = w * 0.035f, center = Offset(w * 0.38f, h * 0.25f))

    // Eyes (Purple)
    drawBoyGirlEye(w, h, Offset(w * 0.38f, h * 0.55f), Color(0xFF7B1FA2))
    drawBoyGirlEye(w, h, Offset(w * 0.62f, h * 0.55f), Color(0xFF7B1FA2))

    // Blush
    drawCircle(color = Color(0xFFF48FB1), radius = w * 0.04f, center = Offset(w * 0.3f, h * 0.62f))
    drawCircle(color = Color(0xFFF48FB1), radius = w * 0.04f, center = Offset(w * 0.7f, h * 0.62f))

    // Smile
    drawArc(
        color = Color(0xFFC2185B),
        startAngle = 20f, sweepAngle = 140f, useCenter = false,
        topLeft = Offset(w * 0.42f, h * 0.63f), size = Size(w * 0.16f, h * 0.1f),
        style = Stroke(width = w * 0.025f, cap = StrokeCap.Round)
    )
}

private fun DrawScope.drawBoyGirlEye(w: Float, h: Float, center: Offset, irisColor: Color) {
    drawCircle(color = Color.White, radius = w * 0.08f, center = center)
    drawCircle(color = irisColor, radius = w * 0.06f, center = center)
    drawCircle(color = Color.Black, radius = w * 0.035f, center = center)
    drawCircle(color = Color.White, radius = w * 0.015f, center = Offset(center.x - w * 0.015f, center.y - h * 0.015f))
}

// -----------------------------------------------------------------------------
// 3. Lion (Orange Background)
// -----------------------------------------------------------------------------
private fun DrawScope.drawLion(w: Float, h: Float, radius: Float) {
    // Background
    drawCircle(color = Color(0xFFFFE082), radius = radius, center = Offset(w / 2, h / 2))
    
    // Ears (Orange)
    drawCircle(color = Color(0xFFFF9800), radius = w * 0.12f, center = Offset(w * 0.2f, h * 0.25f))
    drawCircle(color = Color(0xFFFF9800), radius = w * 0.12f, center = Offset(w * 0.8f, h * 0.25f))

    // Mane (Orange)
    drawCircle(color = Color(0xFFFF9800), radius = w * 0.42f, center = Offset(w / 2, h * 0.55f))

    // Face (Yellow)
    drawCircle(color = Color(0xFFFFCA28), radius = w * 0.32f, center = Offset(w / 2, h * 0.58f))

    // Muzzle (White)
    drawCircle(color = Color.White, radius = w * 0.14f, center = Offset(w / 2, h * 0.72f))

    // Eyes
    drawAnimalEye(w, h, Offset(w * 0.35f, h * 0.48f))
    drawAnimalEye(w, h, Offset(w * 0.65f, h * 0.48f))

    // Nose (Brown)
    val nosePath = Path().apply {
        moveTo(w * 0.42f, h * 0.65f)
        lineTo(w * 0.58f, h * 0.65f)
        lineTo(w * 0.5f, h * 0.72f)
        close()
    }
    drawPath(nosePath, color = Color(0xFF5D4037))
    
    // Mouth
    drawArc(
        color = Color(0xFF5D4037),
        startAngle = 0f, sweepAngle = 90f, useCenter = false,
        topLeft = Offset(w * 0.4f, h * 0.7f), size = Size(w * 0.1f, h * 0.08f),
        style = Stroke(width = w * 0.02f, cap = StrokeCap.Round)
    )
    drawArc(
        color = Color(0xFF5D4037),
        startAngle = 90f, sweepAngle = 90f, useCenter = false,
        topLeft = Offset(w * 0.5f, h * 0.7f), size = Size(w * 0.1f, h * 0.08f),
        style = Stroke(width = w * 0.02f, cap = StrokeCap.Round)
    )
}

// -----------------------------------------------------------------------------
// 4. Panda (Green Background)
// -----------------------------------------------------------------------------
private fun DrawScope.drawPanda(w: Float, h: Float, radius: Float) {
    // Background
    drawCircle(color = Color(0xFFE8F5E9), radius = radius, center = Offset(w / 2, h / 2))
    
    // Ears (Black)
    drawCircle(color = Color(0xFF212121), radius = w * 0.15f, center = Offset(w * 0.22f, h * 0.28f))
    drawCircle(color = Color(0xFF212121), radius = w * 0.15f, center = Offset(w * 0.78f, h * 0.28f))

    // Face (White)
    drawCircle(color = Color.White, radius = w * 0.38f, center = Offset(w / 2, h * 0.58f))

    // Eye Patches (Black Ovals)
    drawOval(color = Color(0xFF212121), topLeft = Offset(w * 0.2f, h * 0.45f), size = Size(w * 0.22f, h * 0.28f))
    drawOval(color = Color(0xFF212121), topLeft = Offset(w * 0.58f, h * 0.45f), size = Size(w * 0.22f, h * 0.28f))

    // Eyes (White with black pupil)
    drawCircle(color = Color.White, radius = w * 0.05f, center = Offset(w * 0.31f, h * 0.55f))
    drawCircle(color = Color.Black, radius = w * 0.025f, center = Offset(w * 0.31f, h * 0.55f))
    
    drawCircle(color = Color.White, radius = w * 0.05f, center = Offset(w * 0.69f, h * 0.55f))
    drawCircle(color = Color.Black, radius = w * 0.025f, center = Offset(w * 0.69f, h * 0.55f))

    // Blush
    drawCircle(color = Color(0xFFF48FB1), radius = w * 0.06f, center = Offset(w * 0.18f, h * 0.68f))
    drawCircle(color = Color(0xFFF48FB1), radius = w * 0.06f, center = Offset(w * 0.82f, h * 0.68f))

    // Nose
    drawOval(color = Color.Black, topLeft = Offset(w * 0.45f, h * 0.68f), size = Size(w * 0.1f, h * 0.06f))
}

// -----------------------------------------------------------------------------
// 5. Rabbit (Purple Background)
// -----------------------------------------------------------------------------
private fun DrawScope.drawRabbit(w: Float, h: Float, radius: Float) {
    // Background
    drawCircle(color = Color(0xFFF3E5F5), radius = radius, center = Offset(w / 2, h / 2))
    
    // Ears (White)
    drawOval(color = Color.White, topLeft = Offset(w * 0.25f, h * 0.1f), size = Size(w * 0.16f, h * 0.4f))
    drawOval(color = Color.White, topLeft = Offset(w * 0.59f, h * 0.1f), size = Size(w * 0.16f, h * 0.4f))
    
    // Inner Ears (Pink)
    drawOval(color = Color(0xFFF8BBD0), topLeft = Offset(w * 0.3f, h * 0.18f), size = Size(w * 0.06f, h * 0.25f))
    drawOval(color = Color(0xFFF8BBD0), topLeft = Offset(w * 0.64f, h * 0.18f), size = Size(w * 0.06f, h * 0.25f))

    // Face (White)
    drawCircle(color = Color.White, radius = w * 0.32f, center = Offset(w / 2, h * 0.6f))

    // Eyes (Purple)
    drawCircle(color = Color(0xFF4A148C), radius = w * 0.045f, center = Offset(w * 0.38f, h * 0.55f))
    drawCircle(color = Color(0xFF4A148C), radius = w * 0.045f, center = Offset(w * 0.62f, h * 0.55f))

    // Nose (Pink)
    drawCircle(color = Color(0xFFE91E63), radius = w * 0.03f, center = Offset(w * 0.5f, h * 0.65f))
}

// -----------------------------------------------------------------------------
// 6. Fox (Orange Background)
// -----------------------------------------------------------------------------
private fun DrawScope.drawFox(w: Float, h: Float, radius: Float) {
    // Background
    drawCircle(color = Color(0xFFFFCC80), radius = radius, center = Offset(w / 2, h / 2))
    
    // Ears (Orange)
    val leftEar = Path().apply {
        moveTo(w * 0.15f, h * 0.15f)
        lineTo(w * 0.35f, h * 0.4f)
        lineTo(w * 0.15f, h * 0.5f)
        close()
    }
    drawPath(leftEar, color = Color(0xFFE65100))
    
    val rightEar = Path().apply {
        moveTo(w * 0.85f, h * 0.15f)
        lineTo(w * 0.65f, h * 0.4f)
        lineTo(w * 0.85f, h * 0.5f)
        close()
    }
    drawPath(rightEar, color = Color(0xFFE65100))

    // Face Base (Orange)
    drawCircle(color = Color(0xFFFF6D00), radius = w * 0.35f, center = Offset(w / 2, h * 0.55f))

    // Lower Face Muzzle (White)
    val muzzlePath = Path().apply {
        moveTo(w * 0.15f, h * 0.55f)
        quadraticTo(w * 0.5f, h * 0.35f, w * 0.85f, h * 0.55f)
        quadraticTo(w * 0.85f, h * 0.9f, w * 0.5f, h * 0.9f)
        quadraticTo(w * 0.15f, h * 0.9f, w * 0.15f, h * 0.55f)
        close()
    }
    drawPath(muzzlePath, color = Color.White)

    // Eyes
    drawAnimalEye(w, h, Offset(w * 0.35f, h * 0.55f))
    drawAnimalEye(w, h, Offset(w * 0.65f, h * 0.55f))

    // Nose
    drawCircle(color = Color.Black, radius = w * 0.05f, center = Offset(w * 0.5f, h * 0.72f))
}

private fun DrawScope.drawAnimalEye(w: Float, h: Float, center: Offset) {
    drawCircle(color = Color.Black, radius = w * 0.05f, center = center)
    drawCircle(color = Color.White, radius = w * 0.015f, center = Offset(center.x + w * 0.015f, center.y - h * 0.015f))
}

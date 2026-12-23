package com.example.kidsapp.ui.components

import android.graphics.BitmapFactory
import android.net.Uri
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import com.example.kidsapp.UserProfile

@Composable
fun AvatarDisplay(modifier: Modifier = Modifier) {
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

    if (customBitmap != null) {
        Image(
            bitmap = customBitmap,
            contentDescription = "Realtime Photo Avatar",
            modifier = modifier.clip(CircleShape),
            contentScale = ContentScale.Crop
        )
    } else {
        VectorAvatar(id = UserProfile.avatarId.value, modifier = modifier)
    }
}

@Composable
fun VectorAvatar(id: Int, modifier: Modifier = Modifier) {
    Canvas(modifier = modifier.clip(CircleShape)) {
        val w = size.width
        val h = size.height
        val radius = w / 2

        when (id) {
            1 -> { // Prince Boy
                // Background Radial Gradient
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(Color(0xFF81D4FA), Color(0xFF0288D1)),
                        center = Offset(w * 0.5f, h * 0.5f),
                        radius = radius
                    )
                )

                // Face Skin 3D Gradient
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(Color(0xFFFFE0B2), Color(0xFFFFCC80)),
                        center = Offset(w * 0.5f, h * 0.45f),
                        radius = radius * 0.75f
                    ),
                    center = Offset(w * 0.5f, h * 0.52f),
                    radius = radius * 0.65f
                )

                // Styled Hair
                drawArc(
                    brush = Brush.verticalGradient(
                        colors = listOf(Color(0xFF5D4037), Color(0xFF3E2723))
                    ),
                    startAngle = 170f,
                    sweepAngle = 200f,
                    useCenter = true,
                    topLeft = Offset(w * 0.12f, h * 0.15f),
                    size = Size(w * 0.76f, h * 0.55f)
                )

                // Eyes with Reflections
                val eyeY = h * 0.5f
                listOf(w * 0.38f, w * 0.62f).forEach { eyeX ->
                    // Outer Iris
                    drawCircle(color = Color(0xFF1565C0), radius = w * 0.08f, center = Offset(eyeX, eyeY))
                    // Pupil
                    drawCircle(color = Color.Black, radius = w * 0.05f, center = Offset(eyeX, eyeY))
                    // Light Reflections
                    drawCircle(color = Color.White, radius = w * 0.025f, center = Offset(eyeX - w * 0.02f, eyeY - h * 0.02f))
                    drawCircle(color = Color.White, radius = w * 0.012f, center = Offset(eyeX + w * 0.015f, eyeY + h * 0.015f))
                }

                // Blush Cheeks
                drawCircle(color = Color(0xFFFF8A80).copy(alpha = 0.5f), radius = w * 0.07f, center = Offset(w * 0.28f, h * 0.58f))
                drawCircle(color = Color(0xFFFF8A80).copy(alpha = 0.5f), radius = w * 0.07f, center = Offset(w * 0.72f, h * 0.58f))

                // Smile
                drawArc(
                    color = Color(0xFFD32F2F),
                    startAngle = 10f,
                    sweepAngle = 160f,
                    useCenter = false,
                    topLeft = Offset(w * 0.38f, h * 0.58f),
                    size = Size(w * 0.24f, h * 0.18f),
                    style = Stroke(width = w * 0.045f)
                )
            }

            2 -> { // Princess Girl
                // Background Gradient
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(Color(0xFFF8BBD0), Color(0xFFC2185B)),
                        center = Offset(w * 0.5f, h * 0.5f),
                        radius = radius
                    )
                )

                // Golden Hair Backing
                drawCircle(color = Color(0xFFFFD54F), radius = radius * 0.72f, center = Offset(w * 0.5f, h * 0.48f))

                // Face Skin
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(Color(0xFFFFF3E0), Color(0xFFFFCC80)),
                        center = Offset(w * 0.5f, h * 0.48f),
                        radius = radius * 0.6f
                    ),
                    center = Offset(w * 0.5f, h * 0.54f),
                    radius = radius * 0.55f
                )

                // Eyes with Reflections
                val eyeY = h * 0.52f
                listOf(w * 0.38f, w * 0.62f).forEach { eyeX ->
                    drawCircle(color = Color(0xFF4A148C), radius = w * 0.08f, center = Offset(eyeX, eyeY))
                    drawCircle(color = Color.Black, radius = w * 0.05f, center = Offset(eyeX, eyeY))
                    drawCircle(color = Color.White, radius = w * 0.025f, center = Offset(eyeX - w * 0.02f, eyeY - h * 0.02f))
                }

                // Cute Hair Bow
                drawCircle(color = Color(0xFFE91E63), radius = w * 0.1f, center = Offset(w * 0.25f, h * 0.28f))
                drawCircle(color = Color(0xFFE91E63), radius = w * 0.1f, center = Offset(w * 0.42f, h * 0.28f))
                drawCircle(color = Color(0xFFFFC107), radius = w * 0.05f, center = Offset(w * 0.335f, h * 0.28f))

                // Smile
                drawArc(
                    color = Color(0xFFC2185B),
                    startAngle = 10f,
                    sweepAngle = 160f,
                    useCenter = false,
                    topLeft = Offset(w * 0.4f, h * 0.6f),
                    size = Size(w * 0.2f, h * 0.14f),
                    style = Stroke(width = w * 0.04f)
                )
            }

            3 -> { // Royal Lion
                // Background
                drawCircle(color = Color(0xFFFFE082), radius = radius)

                // Mane
                drawCircle(color = Color(0xFFFB8C00), radius = radius * 0.85f, center = Offset(w * 0.5f, h * 0.5f))

                // Inner Face
                drawCircle(color = Color(0xFFFFD54F), radius = radius * 0.62f, center = Offset(w * 0.5f, h * 0.53f))

                // Ears
                drawCircle(color = Color(0xFFFB8C00), radius = w * 0.12f, center = Offset(w * 0.22f, h * 0.28f))
                drawCircle(color = Color(0xFFFB8C00), radius = w * 0.12f, center = Offset(w * 0.78f, h * 0.28f))

                // Eyes
                val eyeY = h * 0.48f
                listOf(w * 0.38f, w * 0.62f).forEach { eyeX ->
                    drawCircle(color = Color.Black, radius = w * 0.06f, center = Offset(eyeX, eyeY))
                    drawCircle(color = Color.White, radius = w * 0.02f, center = Offset(eyeX - w * 0.015f, eyeY - h * 0.015f))
                }

                // Snout & Nose
                drawCircle(color = Color.White, radius = w * 0.16f, center = Offset(w * 0.5f, h * 0.62f))
                drawCircle(color = Color(0xFF5D4037), radius = w * 0.06f, center = Offset(w * 0.5f, h * 0.57f))

                // Smile
                drawArc(
                    color = Color(0xFF5D4037),
                    startAngle = 10f,
                    sweepAngle = 160f,
                    useCenter = false,
                    topLeft = Offset(w * 0.42f, h * 0.61f),
                    size = Size(w * 0.16f, h * 0.12f),
                    style = Stroke(width = w * 0.035f)
                )
            }

            4 -> { // Playful Panda
                // Background
                drawCircle(color = Color(0xFFE8F5E9), radius = radius)

                // Ears
                drawCircle(color = Color(0xFF212121), radius = w * 0.16f, center = Offset(w * 0.22f, h * 0.24f))
                drawCircle(color = Color(0xFF212121), radius = w * 0.16f, center = Offset(w * 0.78f, h * 0.24f))

                // Head
                drawCircle(color = Color.White, radius = radius * 0.75f, center = Offset(w * 0.5f, h * 0.55f))

                // Eye Patches
                drawOval(color = Color(0xFF212121), topLeft = Offset(w * 0.24f, h * 0.4f), size = Size(w * 0.22f, h * 0.26f))
                drawOval(color = Color(0xFF212121), topLeft = Offset(w * 0.54f, h * 0.4f), size = Size(w * 0.22f, h * 0.26f))

                // Eyes inside patches
                drawCircle(color = Color.White, radius = w * 0.045f, center = Offset(w * 0.35f, h * 0.51f))
                drawCircle(color = Color.White, radius = w * 0.045f, center = Offset(w * 0.65f, h * 0.51f))

                // Nose & Cheeks
                drawCircle(color = Color(0xFFEC407A).copy(alpha = 0.4f), radius = w * 0.06f, center = Offset(w * 0.22f, h * 0.63f))
                drawCircle(color = Color(0xFFEC407A).copy(alpha = 0.4f), radius = w * 0.06f, center = Offset(w * 0.78f, h * 0.63f))
                drawCircle(color = Color(0xFF212121), radius = w * 0.04f, center = Offset(w * 0.5f, h * 0.63f))
            }

            5 -> { // Magic Bunny
                drawCircle(color = Color(0xFFF3E5F5), radius = radius)

                // Ears
                drawOval(color = Color.White, topLeft = Offset(w * 0.22f, h * 0.04f), size = Size(w * 0.2f, h * 0.5f))
                drawOval(color = Color(0xFFF8BBD0), topLeft = Offset(w * 0.26f, h * 0.1f), size = Size(w * 0.12f, h * 0.38f))

                drawOval(color = Color.White, topLeft = Offset(w * 0.58f, h * 0.04f), size = Size(w * 0.2f, h * 0.5f))
                drawOval(color = Color(0xFFF8BBD0), topLeft = Offset(w * 0.62f, h * 0.1f), size = Size(w * 0.12f, h * 0.38f))

                // Face
                drawCircle(color = Color.White, radius = radius * 0.65f, center = Offset(w * 0.5f, h * 0.6f))

                // Eyes
                drawCircle(color = Color(0xFF4A148C), radius = w * 0.05f, center = Offset(w * 0.38f, h * 0.54f))
                drawCircle(color = Color(0xFF4A148C), radius = w * 0.05f, center = Offset(w * 0.62f, h * 0.54f))

                // Nose
                drawCircle(color = Color(0xFFEC407A), radius = w * 0.04f, center = Offset(w * 0.5f, h * 0.64f))
            }

            6 -> { // Cute Fox
                drawCircle(color = Color(0xFFFFCC80), radius = radius)

                // Ears
                val leftEar = Path().apply {
                    moveTo(w * 0.2f, h * 0.4f)
                    lineTo(w * 0.26f, h * 0.15f)
                    lineTo(w * 0.42f, h * 0.32f)
                    close()
                }
                drawPath(leftEar, Color(0xFFE65100))

                val rightEar = Path().apply {
                    moveTo(w * 0.8f, h * 0.4f)
                    lineTo(w * 0.74f, h * 0.15f)
                    lineTo(w * 0.58f, h * 0.32f)
                    close()
                }
                drawPath(rightEar, Color(0xFFE65100))

                // Head
                drawCircle(color = Color(0xFFEF6C00), radius = radius * 0.65f, center = Offset(w * 0.5f, h * 0.55f))
                drawCircle(color = Color.White, radius = radius * 0.35f, center = Offset(w * 0.5f, h * 0.7f))

                // Eyes & Nose
                drawCircle(color = Color.Black, radius = w * 0.05f, center = Offset(w * 0.38f, h * 0.52f))
                drawCircle(color = Color.Black, radius = w * 0.05f, center = Offset(w * 0.62f, h * 0.52f))
                drawCircle(color = Color.Black, radius = w * 0.05f, center = Offset(w * 0.5f, h * 0.68f))
            }

            else -> {
                drawCircle(color = Color(0xFF4CAF50), radius = radius)
            }
        }
    }
}

package com.example.kidsapp.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import com.example.kidsapp.UserProfile

@Composable
fun AvatarDisplay(modifier: Modifier = Modifier) {
    VectorAvatar(id = UserProfile.avatarId.value, modifier = modifier)
}

@Composable
fun VectorAvatar(id: Int, modifier: Modifier = Modifier) {
    Canvas(modifier = modifier.clip(CircleShape)) {
        val radius = size.width / 2
        
        when (id) {
            1 -> { // Boy
                drawCircle(color = Color(0xFFFFCCAA), radius = radius)
                drawArc(color = Color(0xFF5D4037), startAngle = 180f, sweepAngle = 180f, useCenter = true)
                drawCircle(color = Color.Black, radius = radius * 0.1f, center = Offset(size.width * 0.35f, size.height * 0.45f))
                drawCircle(color = Color.Black, radius = radius * 0.1f, center = Offset(size.width * 0.65f, size.height * 0.45f))
                drawArc(color = Color.Red, startAngle = 0f, sweepAngle = 180f, useCenter = false, 
                        topLeft = Offset(size.width * 0.3f, size.height * 0.5f), size = Size(size.width * 0.4f, size.height * 0.3f),
                        style = Stroke(width = size.width * 0.05f))
            }
            2 -> { // Girl
                drawCircle(color = Color(0xFFFFC107), radius = radius)
                drawCircle(color = Color(0xFFFFCCAA), radius = radius * 0.8f, center = Offset(size.width * 0.5f, size.height * 0.6f))
                drawCircle(color = Color.Black, radius = radius * 0.1f, center = Offset(size.width * 0.35f, size.height * 0.55f))
                drawCircle(color = Color.Black, radius = radius * 0.1f, center = Offset(size.width * 0.65f, size.height * 0.55f))
                drawArc(color = Color.Red, startAngle = 0f, sweepAngle = 180f, useCenter = false, 
                        topLeft = Offset(size.width * 0.3f, size.height * 0.65f), size = Size(size.width * 0.4f, size.height * 0.2f),
                        style = Stroke(width = size.width * 0.05f))
            }
            3 -> { // Lion
                drawCircle(color = Color(0xFFFF9800), radius = radius) 
                drawCircle(color = Color(0xFFFFEB3B), radius = radius * 0.7f) 
                drawCircle(color = Color.Black, radius = radius * 0.08f, center = Offset(size.width * 0.35f, size.height * 0.4f))
                drawCircle(color = Color.Black, radius = radius * 0.08f, center = Offset(size.width * 0.65f, size.height * 0.4f))
                drawCircle(color = Color(0xFF795548), radius = radius * 0.15f, center = Offset(size.width * 0.5f, size.height * 0.6f)) 
            }
            4 -> { // Panda
                drawCircle(color = Color.White, radius = radius) 
                drawCircle(color = Color.Black, radius = radius * 0.3f, center = Offset(size.width * 0.2f, size.height * 0.2f)) 
                drawCircle(color = Color.Black, radius = radius * 0.3f, center = Offset(size.width * 0.8f, size.height * 0.2f)) 
                drawCircle(color = Color.Black, radius = radius * 0.25f, center = Offset(size.width * 0.35f, size.height * 0.45f)) 
                drawCircle(color = Color.Black, radius = radius * 0.25f, center = Offset(size.width * 0.65f, size.height * 0.45f)) 
                drawCircle(color = Color.White, radius = radius * 0.1f, center = Offset(size.width * 0.35f, size.height * 0.45f)) 
                drawCircle(color = Color.White, radius = radius * 0.1f, center = Offset(size.width * 0.65f, size.height * 0.45f)) 
            }
            5 -> { // Bunny
                drawCircle(color = Color.White, radius = radius) 
                drawOval(color = Color.White, topLeft = Offset(size.width * 0.1f, -size.height * 0.2f), size = Size(size.width * 0.3f, size.height * 0.6f)) 
                drawOval(color = Color.White, topLeft = Offset(size.width * 0.6f, -size.height * 0.2f), size = Size(size.width * 0.3f, size.height * 0.6f)) 
                drawCircle(color = Color.Black, radius = radius * 0.1f, center = Offset(size.width * 0.35f, size.height * 0.45f))
                drawCircle(color = Color.Black, radius = radius * 0.1f, center = Offset(size.width * 0.65f, size.height * 0.45f))
                drawCircle(color = Color(0xFFE91E63), radius = radius * 0.1f, center = Offset(size.width * 0.5f, size.height * 0.6f)) 
            }
            6 -> { // Fox
                drawCircle(color = Color(0xFFFF5722), radius = radius) 
                drawCircle(color = Color.White, radius = radius * 0.4f, center = Offset(size.width * 0.5f, size.height * 0.7f)) 
                drawCircle(color = Color.Black, radius = radius * 0.1f, center = Offset(size.width * 0.35f, size.height * 0.45f))
                drawCircle(color = Color.Black, radius = radius * 0.1f, center = Offset(size.width * 0.65f, size.height * 0.45f))
                drawCircle(color = Color.Black, radius = radius * 0.08f, center = Offset(size.width * 0.5f, size.height * 0.7f)) 
            }
            else -> {
                drawCircle(color = Color(0xFF4CAF50), radius = radius)
            }
        }
    }
}
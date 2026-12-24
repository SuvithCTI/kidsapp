package com.example.kidsapp.ui.screens.game

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.kidsapp.ui.components.AppText
import kotlinx.coroutines.delay
import kotlin.random.Random

enum class ShapeType { CIRCLE, SQUARE, TRIANGLE, STAR }

data class FallingShape(
    val id: Int,
    val type: ShapeType,
    val startX: Float,
    val speed: Long,
    val color: Color,
    val isTarget: Boolean
)

@Composable
fun ShapeCatchGameScreen(navController: NavController) {
    val screenHeight = LocalConfiguration.current.screenHeightDp.dp
    val screenWidth = LocalConfiguration.current.screenWidthDp.dp
    
    val targetShapeType = remember { mutableStateOf(ShapeType.CIRCLE) }
    val score = remember { mutableStateOf(0) }
    val shapes = remember { mutableStateListOf<FallingShape>() }
    
    val shapeTypes = ShapeType.values().toList()
    val colors = listOf(Color(0xFFE53935), Color(0xFF1E88E5), Color(0xFF43A047), Color(0xFFFDD835), Color(0xFF8E24AA))
    
    // Game Loop
    LaunchedEffect(Unit) {
        var idCounter = 0
        while (true) {
            delay(1000)
            if (shapes.size < 6) {
                val isTarget = Random.nextFloat() > 0.5f
                val type = if (isTarget) targetShapeType.value else shapeTypes.random()
                
                shapes.add(
                    FallingShape(
                        id = idCounter++,
                        type = type,
                        startX = Random.nextFloat() * (screenWidth.value - 80),
                        speed = Random.nextLong(4000, 7000),
                        color = colors.random(),
                        isTarget = isTarget
                    )
                )
            }
        }
    }
    
    // Clean up
    LaunchedEffect(shapes.size) {
        if (shapes.size > 15) {
            shapes.removeAt(0)
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFF3E0)) // Soft orange background
    ) {
        // Render Shapes
        shapes.toList().forEach { shape ->
            FallingShapeView(
                shape = shape, 
                screenHeight = screenHeight.value,
                onTap = { 
                    if (it.type == targetShapeType.value) {
                        score.value += 10
                        targetShapeType.value = shapeTypes.random() // Change target
                    } else {
                        score.value = maxOf(0, score.value - 5)
                    }
                    shapes.remove(it)
                }
            )
        }
        
        // HUD
        Column(modifier = Modifier.fillMaxSize().statusBarsPadding().padding(16.dp)) {
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = { navController.popBackStack() },
                    modifier = Modifier.background(Color.White, CircleShape)
                ) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color(0xFFE65100))
                }
                
                Card(
                    modifier = Modifier.weight(1f).padding(horizontal = 8.dp),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp).fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        AppText("Catch: ", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color(0xFF424242))
                        Spacer(modifier = Modifier.width(8.dp))
                        Box(modifier = Modifier.size(24.dp)) {
                            ShapeGraphics(type = targetShapeType.value, color = Color(0xFFE65100))
                        }
                    }
                }
                
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFFFD54F))
                ) {
                    Row(modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp), verticalAlignment = Alignment.CenterVertically) {
                        AppText("⭐ ${score.value}", fontSize = 20.sp, fontWeight = FontWeight.ExtraBold, color = Color(0xFFE65100))
                    }
                }
            }
        }
    }
}

@Composable
fun FallingShapeView(shape: FallingShape, screenHeight: Float, onTap: (FallingShape) -> Unit) {
    var isTapped by remember { mutableStateOf(false) }
    
    val scale by animateFloatAsState(
        targetValue = if (isTapped) 1.5f else 1f,
        animationSpec = tween(150),
        finishedListener = { if (isTapped) onTap(shape) },
        label = "shapeScale"
    )
    
    val alpha by animateFloatAsState(
        targetValue = if (isTapped) 0f else 1f,
        animationSpec = tween(150),
        label = "shapeAlpha"
    )

    // Fall from top to bottom
    val transition = rememberInfiniteTransition(label = "fallTransition")
    val offsetY by transition.animateFloat(
        initialValue = -100f,
        targetValue = screenHeight + 100f,
        animationSpec = infiniteRepeatable(
            animation = tween(shape.speed.toInt(), easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "yOffset"
    )

    if (!isTapped) {
        Box(
            modifier = Modifier
                .offset(x = shape.startX.dp, y = offsetY.dp)
                .size(80.dp)
                .scale(scale)
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null
                ) {
                    isTapped = true
                },
            contentAlignment = Alignment.Center
        ) {
            ShapeGraphics(type = shape.type, color = shape.color.copy(alpha = alpha))
        }
    }
}

@Composable
fun ShapeGraphics(type: ShapeType, color: Color) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        
        when (type) {
            ShapeType.CIRCLE -> {
                drawCircle(color = color, radius = w / 2)
            }
            ShapeType.SQUARE -> {
                drawRoundRect(color = color, size = Size(w, h), cornerRadius = CornerRadius(w * 0.1f))
            }
            ShapeType.TRIANGLE -> {
                val path = Path().apply {
                    moveTo(w / 2, 0f)
                    lineTo(w, h)
                    lineTo(0f, h)
                    close()
                }
                drawPath(path = path, color = color)
            }
            ShapeType.STAR -> {
                val path = Path().apply {
                    val outerRadius = w / 2
                    val innerRadius = w / 4
                    val center = Offset(w / 2, h / 2)
                    var angle = -Math.PI / 2
                    val angleIncrement = Math.PI / 5
                    
                    moveTo(
                        center.x + (outerRadius * Math.cos(angle)).toFloat(),
                        center.y + (outerRadius * Math.sin(angle)).toFloat()
                    )
                    
                    for (i in 0 until 10) {
                        val radius = if (i % 2 == 0) outerRadius else innerRadius
                        lineTo(
                            center.x + (radius * Math.cos(angle)).toFloat(),
                            center.y + (radius * Math.sin(angle)).toFloat()
                        )
                        angle += angleIncrement
                    }
                    close()
                }
                drawPath(path = path, color = color)
            }
        }
    }
}
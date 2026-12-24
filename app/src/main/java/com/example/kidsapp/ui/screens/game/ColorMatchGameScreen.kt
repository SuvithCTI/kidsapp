package com.example.kidsapp.ui.screens.game

import androidx.compose.animation.core.*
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
import androidx.compose.ui.graphics.Color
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

data class ColorBalloon(
    val id: Int,
    val colorName: String,
    val colorValue: Color,
    val startX: Float,
    val speed: Int
)

@Composable
fun ColorMatchGameScreen(navController: NavController) {
    val screenHeight = LocalConfiguration.current.screenHeightDp.dp
    val screenWidth = LocalConfiguration.current.screenWidthDp.dp
    
    val colorMap = mapOf(
        "Red" to Color(0xFFE53935),
        "Blue" to Color(0xFF1E88E5),
        "Green" to Color(0xFF43A047),
        "Yellow" to Color(0xFFFDD835),
        "Purple" to Color(0xFF8E24AA)
    )
    val colorNames = colorMap.keys.toList()
    
    val targetColor = remember { mutableStateOf(colorNames.random()) }
    val score = remember { mutableStateOf(0) }
    val balloons = remember { mutableStateListOf<ColorBalloon>() }
    
    // Game Loop
    LaunchedEffect(Unit) {
        var idCounter = 0
        while (true) {
            delay(1200)
            if (balloons.size < 6) {
                val isTarget = Random.nextFloat() > 0.4f
                val cName = if (isTarget) targetColor.value else colorNames.random()
                
                balloons.add(
                    ColorBalloon(
                        id = idCounter++,
                        colorName = cName,
                        colorValue = colorMap[cName]!!,
                        startX = Random.nextFloat() * (screenWidth.value - 80),
                        speed = Random.nextInt(3000, 6000)
                    )
                )
            }
        }
    }
    
    // Clean up
    LaunchedEffect(balloons.size) {
        if (balloons.size > 12) balloons.removeAt(0)
    }

    Box(
        modifier = Modifier.fillMaxSize().background(Color(0xFFE1F5FE))
    ) {
        balloons.toList().forEach { balloon ->
            BalloonView(
                balloon = balloon, 
                screenHeight = screenHeight.value,
                onPop = { 
                    if (it.colorName == targetColor.value) {
                        score.value += 10
                        targetColor.value = colorNames.random()
                    } else {
                        score.value = maxOf(0, score.value - 5)
                    }
                    balloons.remove(it)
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
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color(0xFF0288D1))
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
                        AppText("Find: ", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color(0xFF424242))
                        AppText(targetColor.value, fontSize = 20.sp, fontWeight = FontWeight.ExtraBold, color = colorMap[targetColor.value]!!)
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
fun BalloonView(balloon: ColorBalloon, screenHeight: Float, onPop: (ColorBalloon) -> Unit) {
    var isPopped by remember { mutableStateOf(false) }
    
    val scale by animateFloatAsState(
        targetValue = if (isPopped) 1.5f else 1f,
        animationSpec = tween(150),
        finishedListener = { if (isPopped) onPop(balloon) },
        label = "scale"
    )
    val alpha by animateFloatAsState(
        targetValue = if (isPopped) 0f else 0.9f,
        animationSpec = tween(150),
        label = "alpha"
    )

    val transition = rememberInfiniteTransition(label = "fly")
    val offsetY by transition.animateFloat(
        initialValue = screenHeight + 50f,
        targetValue = -150f,
        animationSpec = infiniteRepeatable(
            animation = tween(balloon.speed, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "yOffset"
    )

    if (!isPopped) {
        Box(
            modifier = Modifier
                .offset(x = balloon.startX.dp, y = offsetY.dp)
                .size(80.dp)
                .scale(scale)
                .clip(CircleShape)
                .background(balloon.colorValue.copy(alpha = alpha))
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null
                ) { isPopped = true },
            contentAlignment = Alignment.TopEnd
        ) {
            Box(
                modifier = Modifier
                    .padding(12.dp)
                    .size(15.dp)
                    .background(Color.White.copy(alpha = 0.6f), CircleShape)
            )
        }
    }
}
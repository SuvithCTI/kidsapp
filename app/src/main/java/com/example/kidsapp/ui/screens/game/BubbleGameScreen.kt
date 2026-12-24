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
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.kidsapp.ui.components.AppText
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.random.Random

data class Bubble(
    val id: Int,
    val text: String,
    val startX: Float,
    val speed: Long,
    val color: Color,
    val isTarget: Boolean
)

@Composable
fun BubbleGameScreen(navController: NavController, category: String = "Fruits") {
    val screenHeight = LocalConfiguration.current.screenHeightDp.dp
    val screenWidth = LocalConfiguration.current.screenWidthDp.dp
    
    val targetItem = remember { mutableStateOf("🍎") }
    val score = remember { mutableStateOf(0) }
    val bubbles = remember { mutableStateListOf<Bubble>() }
    
    val emojis = listOf("🍎", "🍌", "🍇", "🍉", "🍓", "🍊")
    
    // Game Loop
    LaunchedEffect(Unit) {
        var idCounter = 0
        while (true) {
            delay(800)
            if (bubbles.size < 8) {
                val isTarget = Random.nextFloat() > 0.6f
                val emoji = if (isTarget) targetItem.value else emojis.random()
                
                bubbles.add(
                    Bubble(
                        id = idCounter++,
                        text = emoji,
                        startX = Random.nextFloat() * (screenWidth.value - 60),
                        speed = Random.nextLong(3000, 6000),
                        color = listOf(
                            Color(0xFFFFCDD2), Color(0xFFC8E6C9), Color(0xFFBBDEFB), 
                            Color(0xFFFFF9C4), Color(0xFFE1BEE7)
                        ).random(),
                        isTarget = isTarget
                    )
                )
            }
        }
    }
    
    // Clean up off-screen bubbles
    LaunchedEffect(bubbles.size) {
        if (bubbles.size > 15) {
            bubbles.removeAt(0)
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF81D4FA))
    ) {
        // Render Bubbles
        bubbles.toList().forEach { bubble ->
            BubbleView(
                bubble = bubble, 
                screenHeight = screenHeight.value,
                onPop = { 
                    if (it.text == targetItem.value) {
                        score.value += 10
                        targetItem.value = emojis.random() // Change target
                    } else {
                        score.value = maxOf(0, score.value - 5)
                    }
                    bubbles.remove(it)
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
                        AppText(targetItem.value, fontSize = 24.sp)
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
fun BubbleView(bubble: Bubble, screenHeight: Float, onPop: (Bubble) -> Unit) {
    var isPopped by remember { mutableStateOf(false) }
    
    val animatedY by animateFloatAsState(
        targetValue = if (isPopped) screenHeight else -100f,
        animationSpec = tween(durationMillis = bubble.speed.toInt(), easing = LinearEasing),
        label = "bubbleY"
    )
    
    val scale by animateFloatAsState(
        targetValue = if (isPopped) 1.5f else 1f,
        animationSpec = tween(150),
        finishedListener = { if (isPopped) onPop(bubble) },
        label = "bubbleScale"
    )
    
    val alpha by animateFloatAsState(
        targetValue = if (isPopped) 0f else 0.8f,
        animationSpec = tween(150),
        label = "bubbleAlpha"
    )

    // Initial trigger
    LaunchedEffect(Unit) {
        // This makes it start at bottom and go up, wait I set target to -100f
    }
    
    // We actually need it to start at bottom (screenHeight) and animate to top (-100f)
    val transition = rememberInfiniteTransition(label = "bubbleTransition")
    val offsetY by transition.animateFloat(
        initialValue = screenHeight,
        targetValue = -100f,
        animationSpec = infiniteRepeatable(
            animation = tween(bubble.speed.toInt(), easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "yOffset"
    )

    if (!isPopped) {
        Box(
            modifier = Modifier
                .offset(x = bubble.startX.dp, y = offsetY.dp)
                .size(80.dp)
                .scale(scale)
                .clip(CircleShape)
                .background(bubble.color.copy(alpha = alpha))
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null
                ) {
                    isPopped = true
                },
            contentAlignment = Alignment.Center
        ) {
            // Shiny bubble reflection
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(8.dp)
                    .clip(CircleShape)
            ) {
                Box(
                    modifier = Modifier
                        .size(20.dp)
                        .offset(x = 10.dp, y = 10.dp)
                        .background(Color.White.copy(alpha = 0.5f), CircleShape)
                )
            }
            AppText(bubble.text, fontSize = 40.sp)
        }
    }
}
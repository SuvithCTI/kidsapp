package com.example.kidsapp.ui.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.draw.scale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.animation.animateColor
import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.runtime.getValue
import androidx.compose.ui.geometry.Offset
import kotlin.math.cos
import kotlin.math.sin
import androidx.compose.ui.draw.rotate
import androidx.navigation.NavController
import com.example.kidsapp.UserProfile
import com.example.kidsapp.ui.components.AvatarDisplay
import com.example.kidsapp.ui.components.AppText
import com.example.kidsapp.ui.components.bouncyClickable
import com.example.kidsapp.ui.components.floatingBobbing
import com.example.kidsapp.ui.components.shimmerShine

@Composable
fun HomeScreen(navController: NavController) {
    Scaffold(
        bottomBar = { HomeBottomNavigation(navController) },
        containerColor = Color.Transparent
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
        ) {
            AnimatedKidsBackground()
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .statusBarsPadding()
                    .padding(horizontal = 20.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                Spacer(modifier = Modifier.height(16.dp))

                // Top Header (Profile + Settings)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Profile Bubble Card
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .weight(1f)
                            .shadow(6.dp, RoundedCornerShape(percent = 50))
                            .background(Color.White, RoundedCornerShape(percent = 50))
                            .bouncyClickable { navController.navigate("dashboard") }
                            .padding(end = 12.dp)
                    ) {
                        // Avatar Circle
                        Box(
                            modifier = Modifier
                                .size(56.dp)
                                .background(Color(0xFF81D4FA), CircleShape)
                                .padding(3.dp)
                                .background(Color.White, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            AvatarDisplay(modifier = Modifier.fillMaxSize().clip(CircleShape))
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .padding(vertical = 6.dp)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                AppText(
                                    text = "Hello, ${UserProfile.name.value}!", 
                                    fontSize = 15.sp, 
                                    fontWeight = FontWeight.ExtraBold, 
                                    color = Color(0xFF1565C0),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Icon(
                                    Icons.Default.Star, 
                                    contentDescription = "Star", 
                                    tint = Color(0xFFFFC107), 
                                    modifier = Modifier
                                        .size(16.dp)
                                        .floatingBobbing(3f, 1500)
                                )
                            }
                            AppText(
                                text = "Ready to learn today?", 
                                fontSize = 12.sp, 
                                fontWeight = FontWeight.Medium, 
                                color = Color(0xFF1976D2),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                    
                    Spacer(modifier = Modifier.width(12.dp))
                    
                    // Settings Button
                    val settingsInfiniteTransition = rememberInfiniteTransition(label = "settings")
                    val rotation by settingsInfiniteTransition.animateFloat(
                        initialValue = 0f,
                        targetValue = 360f,
                        animationSpec = infiniteRepeatable(
                            animation = tween(6000, easing = LinearEasing),
                            repeatMode = RepeatMode.Restart
                        ),
                        label = "settings_rotation"
                    )

                    Box(
                        modifier = Modifier
                            .size(52.dp)
                            .shadow(6.dp, CircleShape)
                            .background(Color.White, CircleShape)
                            .bouncyClickable { navController.navigate("dashboard") },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            Icons.Default.Settings, 
                            contentDescription = "Settings", 
                            tint = Color(0xFF1A237E), 
                            modifier = Modifier
                                .size(28.dp)
                                .rotate(rotation)
                        )
                    }
                }
                
                Spacer(modifier = Modifier.height(20.dp))
                
                // Progress Card
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .shimmerShine(Color.White.copy(alpha = 0.35f), 2200),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF9C4)),
                    elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(
                                    Icons.Default.Star, 
                                    contentDescription = "Star", 
                                    tint = Color(0xFFFF9800), 
                                    modifier = Modifier
                                        .size(28.dp)
                                        .floatingBobbing(4f, 1600)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                AppText(
                                    text = "Your Learning Progress", 
                                    fontSize = 16.sp, 
                                    fontWeight = FontWeight.Bold, 
                                    color = Color(0xFF1A237E),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            Spacer(modifier = Modifier.width(8.dp))
                            AppText(
                                text = "65%", 
                                fontSize = 20.sp, 
                                fontWeight = FontWeight.ExtraBold, 
                                color = Color(0xFF1A237E),
                                maxLines = 1,
                                softWrap = false
                            )
                        }
                        
                        Spacer(modifier = Modifier.height(12.dp))
                        
                        // Progress Bar
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(14.dp)
                                .background(Color(0xFFE0E0E0), RoundedCornerShape(7.dp))
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth(0.65f)
                                    .fillMaxHeight()
                                    .background(Color(0xFF4CAF50), RoundedCornerShape(7.dp))
                                    .shimmerShine(Color.White.copy(alpha = 0.5f), 1200)
                            )
                        }
                        
                        Spacer(modifier = Modifier.height(10.dp))
                        
                        AppText(
                            text = "⭐ Great Job!", 
                            modifier = Modifier.fillMaxWidth(), 
                            textAlign = TextAlign.Center,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFFE65100)
                        )
                    }
                }
                
                Spacer(modifier = Modifier.height(20.dp))
                
                // 2x2 Grid of Activities
                Row(
                    modifier = Modifier.fillMaxWidth(), 
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    ActivityCard(
                        modifier = Modifier.weight(1f),
                        title = "Learn",
                        subtitle = "(Letters & Numbers)",
                        color = Color(0xFFFF80AB),
                        emoji = "🔤",
                        onClick = { navController.navigate("learn") }
                    )
                    ActivityCard(
                        modifier = Modifier.weight(1f),
                        title = "Play",
                        subtitle = "Fun Games",
                        color = Color(0xFF64FFDA),
                        emoji = "🎮",
                        onClick = { navController.navigate("games_hub") }
                    )
                }
                
                Spacer(modifier = Modifier.height(14.dp))
                
                Row(
                    modifier = Modifier.fillMaxWidth(), 
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    ActivityCard(
                        modifier = Modifier.weight(1f),
                        title = "Sing",
                        subtitle = "Rhymes & Songs",
                        color = Color(0xFFB388FF),
                        emoji = "🎵",
                        onClick = { navController.navigate("rhymes") }
                    )
                    ActivityCard(
                        modifier = Modifier.weight(1f),
                        title = "Stories",
                        subtitle = "Read & Enjoy",
                        color = Color(0xFFFFD54F),
                        emoji = "📖",
                        onClick = { navController.navigate("stories") }
                    )
                }
                
                Spacer(modifier = Modifier.height(20.dp))
                
                // Today's Challenge
                val challengeInfiniteTransition = rememberInfiniteTransition(label = "challenge")
                val trophyScale by challengeInfiniteTransition.animateFloat(
                    initialValue = 0.9f,
                    targetValue = 1.1f,
                    animationSpec = infiniteRepeatable(
                        animation = tween(1000, easing = FastOutSlowInEasing),
                        repeatMode = RepeatMode.Reverse
                    ),
                    label = "trophyScale"
                )

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 20.dp)
                        .bouncyClickable { navController.navigate("quiz") },
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF3E0)),
                    elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .padding(18.dp)
                            .fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Default.EmojiEvents, 
                            contentDescription = "Trophy", 
                            tint = Color(0xFFFFB300), 
                            modifier = Modifier
                                .size(42.dp)
                                .scale(trophyScale)
                        )
                        Spacer(modifier = Modifier.width(14.dp))
                        Column {
                            AppText(
                                text = "Today's Challenge", 
                                fontSize = 16.sp, 
                                fontWeight = FontWeight.Bold, 
                                color = Color(0xFF1A237E),
                                maxLines = 1
                            )
                            AppText(
                                text = "Take the Daily Quiz!", 
                                fontSize = 13.sp, 
                                fontWeight = FontWeight.Medium, 
                                color = Color(0xFFE65100),
                                maxLines = 1
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ActivityCard(
    modifier: Modifier = Modifier,
    title: String,
    subtitle: String,
    color: Color,
    emoji: String,
    onClick: () -> Unit
) {
    // Pulsing and floating animation for the icon inside the card
    val infiniteTransition = rememberInfiniteTransition(label = "iconFloat_$title")
    val iconScale by infiniteTransition.animateFloat(
        initialValue = 0.9f,
        targetValue = 1.1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "iconScale_$title"
    )

    Card(
        modifier = modifier
            .aspectRatio(1.05f) // Reduced height, making it slightly wider than tall (squarer)
            .bouncyClickable(onClick),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = color),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Box(
            modifier = Modifier.fillMaxSize()
        ) {
            // Book Spine (Left edge)
            Box(
                modifier = Modifier
                    .fillMaxHeight()
                    .width(22.dp)
                    .background(Color.Black.copy(alpha = 0.15f))
                    .align(Alignment.CenterStart)
            )
            
            // Book Pages (Right edge)
            Box(
                modifier = Modifier
                    .fillMaxHeight()
                    .width(6.dp)
                    .background(Color.White.copy(alpha = 0.45f))
                    .align(Alignment.CenterEnd)
            )

            // 3D Inner Top Highlight (Glossy feel)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(18.dp)
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(Color.White.copy(alpha = 0.35f), Color.Transparent)
                        )
                    )
                    .align(Alignment.TopCenter)
            )
            
            // Content
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(start = 28.dp, end = 12.dp, top = 16.dp, bottom = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                // Emoji with a 3D shadow effect
                Box(
                    modifier = Modifier
                        .size(60.dp)
                        .scale(iconScale)
                        .background(Color.White.copy(alpha = 0.25f), CircleShape)
                        .padding(10.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = emoji,
                        fontSize = 28.sp,
                        textAlign = TextAlign.Center,
                        style = TextStyle(
                            shadow = Shadow(
                                color = Color.Black.copy(alpha = 0.3f),
                                offset = Offset(2f, 6f),
                                blurRadius = 8f
                            )
                        )
                    )
                }
                
                Spacer(modifier = Modifier.height(14.dp))
                
                // Title
                AppText(
                    text = title, 
                    fontSize = 18.sp, 
                    fontWeight = FontWeight.ExtraBold, 
                    color = Color.White,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    textAlign = TextAlign.Center
                )
                
                Spacer(modifier = Modifier.height(6.dp))
                
                // Subtitle in a pill-shaped badge
                Box(
                    modifier = Modifier
                        .background(Color.Black.copy(alpha = 0.15f), RoundedCornerShape(12.dp))
                        .padding(horizontal = 8.dp, vertical = 3.dp),
                    contentAlignment = Alignment.Center
                ) {
                    AppText(
                        text = subtitle, 
                        fontSize = 10.sp, 
                        fontWeight = FontWeight.Bold, 
                        color = Color.White, 
                        textAlign = TextAlign.Center,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}

@Composable
fun HomeBottomNavigation(navController: NavController) {
    NavigationBar(
        containerColor = Color.White,
        tonalElevation = 8.dp
    ) {
        NavigationBarItem(
            selected = true,
            onClick = { },
            icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
            label = { AppText("Home", fontWeight = FontWeight.Bold) },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = Color(0xFF1565C0),
                selectedTextColor = Color(0xFF1565C0),
                indicatorColor = Color(0xFFE3F2FD)
            )
        )
        NavigationBarItem(
            selected = false,
            onClick = { navController.navigate("learn") },
            icon = { Icon(Icons.AutoMirrored.Filled.MenuBook, contentDescription = "My Learning") },
            label = { AppText("My Learning") },
            colors = NavigationBarItemDefaults.colors(
                unselectedIconColor = Color.Gray,
                unselectedTextColor = Color.Gray
            )
        )
        NavigationBarItem(
            selected = false,
            onClick = { navController.navigate("dashboard") },
            icon = { Icon(Icons.Default.Person, contentDescription = "Profile") },
            label = { AppText("Profile") },
            colors = NavigationBarItemDefaults.colors(
                unselectedIconColor = Color.Gray,
                unselectedTextColor = Color.Gray
            )
        )
    }
}

@Composable
fun AnimatedKidsBackground() {
    val infiniteTransition = rememberInfiniteTransition()
    
    val color1 by infiniteTransition.animateColor(
        initialValue = Color(0xFF64B5F6),
        targetValue = Color(0xFFB39DDB),
        animationSpec = infiniteRepeatable(
            animation = tween(4000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "color1"
    )
    
    val color2 by infiniteTransition.animateColor(
        initialValue = Color(0xFF81D4FA),
        targetValue = Color(0xFFF48FB1),
        animationSpec = infiniteRepeatable(
            animation = tween(5000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "color2"
    )
    
    val color3 by infiniteTransition.animateColor(
        initialValue = Color(0xFF4CAF50),
        targetValue = Color(0xFFFFD54F),
        animationSpec = infiniteRepeatable(
            animation = tween(4500, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "color3"
    )

    val phase by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = (2 * Math.PI).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(10000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "phase"
    )

    Box(modifier = Modifier.fillMaxSize().background(
        Brush.linearGradient(
            colors = listOf(color1, color2, color3)
        )
    )) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val width = size.width
            val height = size.height
            
            drawCircle(
                color = Color.White.copy(alpha = 0.2f),
                radius = width * 0.15f,
                center = Offset(width * 0.2f + (sin(phase) * 50f), height * 0.3f + (cos(phase) * 50f))
            )
            drawCircle(
                color = Color.White.copy(alpha = 0.15f),
                radius = width * 0.25f,
                center = Offset(width * 0.8f + (cos(phase) * 60f), height * 0.7f + (sin(phase) * 60f))
            )
            drawCircle(
                color = Color.White.copy(alpha = 0.25f),
                radius = width * 0.1f,
                center = Offset(width * 0.5f - (sin(phase) * 40f), height * 0.1f - (cos(phase) * 40f))
            )
            drawCircle(
                color = Color.White.copy(alpha = 0.2f),
                radius = width * 0.2f,
                center = Offset(width * 0.1f + (cos(phase) * 70f), height * 0.8f - (sin(phase) * 70f))
            )
        }
    }
}

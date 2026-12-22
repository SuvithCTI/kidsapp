package com.example.kidsapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.kidsapp.ui.theme.KidsAppTheme
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KidsAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    AppNavigation(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

// Custom Modifier for a playful, bouncy click effect
fun Modifier.bouncyClickable(onClick: () -> Unit): Modifier = composed {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    
    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.85f else 1f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessLow
        ),
        label = "bounce"
    )

    this
        .graphicsLayer {
            scaleX = scale
            scaleY = scale
        }
        .clickable(
            interactionSource = interactionSource,
            indication = null, // Remove default ripple for pure bounce effect
            onClick = onClick
        )
}

@Composable
fun AppNavigation(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    
    // Smooth transitions between screens
    NavHost(
        navController = navController, 
        startDestination = "splash", 
        modifier = modifier,
        enterTransition = { scaleIn(initialScale = 0.9f) + fadeIn(tween(300)) },
        exitTransition = { scaleOut(targetScale = 1.1f) + fadeOut(tween(300)) },
        popEnterTransition = { scaleIn(initialScale = 1.1f) + fadeIn(tween(300)) },
        popExitTransition = { scaleOut(targetScale = 0.9f) + fadeOut(tween(300)) }
    ) {
        composable("splash") { SplashScreen(navController) }
        composable("language") { LanguageScreen(navController) }
        composable("avatar") { AvatarScreen(navController) }
        composable("home") { HomeScreen(navController) }
        composable("learn") { LearnScreen(navController) }
        composable("quiz") { QuizScreen(navController) }
        composable("dashboard") { DashboardScreen(navController) }
    }
}

// 1. Splash Screen - Fun Welcome with Animations
@Composable
fun SplashScreen(navController: NavController) {
    val infiniteTransition = rememberInfiniteTransition(label = "splash")
    val titleScale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.15f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "titleScale"
    )

    val backgroundBrush = Brush.verticalGradient(
        colors = listOf(Color(0xFF81D4FA), Color(0xFFFFF9C4)) // Sky blue to sunny yellow
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundBrush),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Floating decorative icon
        val iconOffset by infiniteTransition.animateFloat(
            initialValue = -20f,
            targetValue = 20f,
            animationSpec = infiniteRepeatable(
                animation = tween(1500, easing = LinearOutSlowInEasing),
                repeatMode = RepeatMode.Reverse
            ),
            label = "iconOffset"
        )
        
        Icon(
            imageVector = Icons.Default.Star,
            contentDescription = null,
            tint = Color(0xFFFFC107),
            modifier = Modifier
                .size(80.dp)
                .offset(y = iconOffset.dp)
                .graphicsLayer { rotationZ = iconOffset }
        )
        
        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = "Kids Learning App",
            fontSize = 38.sp,
            fontWeight = FontWeight.ExtraBold,
            color = Color(0xFFFF5252), // Vibrant Red
            textAlign = TextAlign.Center,
            modifier = Modifier.graphicsLayer {
                scaleX = titleScale
                scaleY = titleScale
            }
        )
        
        Spacer(modifier = Modifier.height(48.dp))
        
        Box(
            modifier = Modifier
                .bouncyClickable { navController.navigate("language") }
                .background(
                    Brush.horizontalGradient(listOf(Color(0xFFFF9800), Color(0xFFFFC107))),
                    RoundedCornerShape(30.dp)
                )
                .padding(horizontal = 32.dp, vertical = 16.dp)
        ) {
            Text("Tap to Start 🚀", fontSize = 26.sp, color = Color.White, fontWeight = FontWeight.Bold)
        }
    }
}

// 2. Choose Language
@Composable
fun LanguageScreen(navController: NavController) {
    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { visible = true }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(Color(0xFFE1BEE7), Color(0xFFB3E5FC)))),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        AnimatedVisibility(visible = visible, enter = slideInVertically(initialOffsetY = { -50 }) + fadeIn()) {
            Text(
                text = "Choose Language",
                fontSize = 32.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color(0xFF6A1B9A),
                modifier = Modifier.padding(16.dp)
            )
        }
        
        Spacer(modifier = Modifier.height(32.dp))
        
        Row(horizontalArrangement = Arrangement.SpaceEvenly, modifier = Modifier.fillMaxWidth()) {
            AnimatedVisibility(visible = visible, enter = scaleIn(animationSpec = tween(500, delayMillis = 100))) {
                LanguageButton("தமிழ்\n(Tamil)", listOf(Color(0xFFFF5252), Color(0xFFF48FB1))) { navController.navigate("avatar") }
            }
            AnimatedVisibility(visible = visible, enter = scaleIn(animationSpec = tween(500, delayMillis = 300))) {
                LanguageButton("A\n(English)", listOf(Color(0xFF448AFF), Color(0xFF81D4FA))) { navController.navigate("avatar") }
            }
            AnimatedVisibility(visible = visible, enter = scaleIn(animationSpec = tween(500, delayMillis = 500))) {
                LanguageButton("हिंदी\n(Hindi)", listOf(Color(0xFFFF9800), Color(0xFFFFD54F))) { navController.navigate("avatar") }
            }
        }
    }
}

@Composable
fun LanguageButton(text: String, colors: List<Color>, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .size(110.dp)
            .bouncyClickable(onClick = onClick)
            .clip(RoundedCornerShape(24.dp))
            .background(Brush.linearGradient(colors = colors)),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = Color.White,
            fontSize = 20.sp,
            textAlign = TextAlign.Center,
            fontWeight = FontWeight.ExtraBold
        )
    }
}

// 3. Choose Avatar
@Composable
fun AvatarScreen(navController: NavController) {
    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { visible = true }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(Color(0xFFC8E6C9), Color(0xFFFFF9C4)))),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        AnimatedVisibility(visible = visible, enter = fadeIn(tween(500))) {
            Text(
                text = "Pick Your Friend!",
                fontSize = 32.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color(0xFF2E7D32),
                modifier = Modifier.padding(16.dp)
            )
        }
        
        Spacer(modifier = Modifier.height(48.dp))
        
        Row(horizontalArrangement = Arrangement.SpaceEvenly, modifier = Modifier.fillMaxWidth()) {
            AnimatedVisibility(visible = visible, enter = slideInHorizontally(initialOffsetX = { -200 }) + fadeIn()) {
                AvatarButton("Boy", "👦", listOf(Color(0xFF2196F3), Color(0xFF64B5F6))) { navController.navigate("home") }
            }
            AnimatedVisibility(visible = visible, enter = slideInHorizontally(initialOffsetX = { 200 }) + fadeIn()) {
                AvatarButton("Girl", "👧", listOf(Color(0xFFE91E63), Color(0xFFF06292))) { navController.navigate("home") }
            }
        }
    }
}

@Composable
fun AvatarButton(text: String, emoji: String, colors: List<Color>, onClick: () -> Unit) {
    val infiniteTransition = rememberInfiniteTransition(label = "avatarPulse")
    val scale by infiniteTransition.animateFloat(
        initialValue = 0.95f, targetValue = 1.05f,
        animationSpec = infiniteRepeatable(animation = tween(1200, easing = LinearOutSlowInEasing), repeatMode = RepeatMode.Reverse),
        label = "avatarPulse"
    )

    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.bouncyClickable(onClick)) {
        Box(
            modifier = Modifier
                .size(130.dp)
                .graphicsLayer { scaleX = scale; scaleY = scale }
                .clip(CircleShape)
                .background(Brush.radialGradient(colors = listOf(Color.White, colors.last())))
                .padding(8.dp),
            contentAlignment = Alignment.Center
        ) {
             Text(text = emoji, fontSize = 72.sp)
        }
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = text, 
            fontSize = 24.sp, 
            fontWeight = FontWeight.ExtraBold, 
            color = Color.White, 
            modifier = Modifier
                .background(colors.first(), RoundedCornerShape(20.dp))
                .padding(horizontal = 24.dp, vertical = 8.dp)
        )
    }
}

// 4. Home
@Composable
fun HomeScreen(navController: NavController) {
    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { visible = true }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF3E5F5))
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        AnimatedVisibility(visible = visible, enter = slideInVertically() + fadeIn()) {
            Text(
                text = "Welcome Home! 🏡",
                fontSize = 32.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color(0xFF4A148C),
                modifier = Modifier.padding(top = 24.dp, bottom = 16.dp)
            )
        }
        
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.weight(1f)
        ) {
            item { AnimatedVisibility(visible = visible, enter = scaleIn(tween(400, delayMillis = 100))) {
                HomeFeatureCard("Learn", Icons.AutoMirrored.Filled.MenuBook, listOf(Color(0xFFFF5252), Color(0xFFFF8A80))) { navController.navigate("learn") }
            } }
            item { AnimatedVisibility(visible = visible, enter = scaleIn(tween(400, delayMillis = 200))) {
                HomeFeatureCard("Play", Icons.Default.PlayArrow, listOf(Color(0xFFFF9800), Color(0xFFFFD180))) { navController.navigate("quiz") }
            } }
            item { AnimatedVisibility(visible = visible, enter = scaleIn(tween(400, delayMillis = 300))) {
                HomeFeatureCard("Sing", Icons.Default.PlayCircle, listOf(Color(0xFF448AFF), Color(0xFF82B1FF))) {}
            } }
            item { AnimatedVisibility(visible = visible, enter = scaleIn(tween(400, delayMillis = 400))) {
                HomeFeatureCard("Stories", Icons.Default.Star, listOf(Color(0xFF7C4DFF), Color(0xFFB388FF))) {}
            } }
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        AnimatedVisibility(visible = visible, enter = slideInVertically(initialOffsetY = { 100 }) + fadeIn(tween(delayMillis = 500))) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(0.8f)
                    .bouncyClickable { navController.navigate("dashboard") }
                    .background(Brush.horizontalGradient(listOf(Color(0xFF00C853), Color(0xFF69F0AE))), RoundedCornerShape(24.dp))
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                Text("Parent Dashboard 📊", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
    }
}

@Composable
fun HomeFeatureCard(title: String, icon: ImageVector, colors: List<Color>, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(1f)
            .bouncyClickable(onClick = onClick),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Brush.linearGradient(colors = colors)),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Icon(icon, contentDescription = null, tint = Color.White, modifier = Modifier.size(64.dp))
                Spacer(modifier = Modifier.height(12.dp))
                Text(title, color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.ExtraBold)
            }
        }
    }
}

// 5. Learn Section
@Composable
fun LearnScreen(navController: NavController) {
    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { visible = true }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFF3E0))
            .padding(16.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = { navController.popBackStack() }) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", modifier = Modifier.size(32.dp), tint = Color(0xFFFF9800))
            }
            Text(
                text = "Learn & Discover",
                fontSize = 28.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color(0xFFFF9800),
                modifier = Modifier.padding(start = 8.dp)
            )
        }
        Spacer(modifier = Modifier.height(24.dp))
        
        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            AnimatedVisibility(visible = visible, enter = slideInHorizontally(initialOffsetX = { -100 }) + fadeIn()) {
                LearnCategoryCard("A B C\nLetters", Color(0xFFE91E63))
            }
            AnimatedVisibility(visible = visible, enter = slideInHorizontally(initialOffsetX = { 100 }) + fadeIn()) {
                LearnCategoryCard("1 2 3\nNumbers", Color(0xFF2196F3))
            }
            AnimatedVisibility(visible = visible, enter = slideInHorizontally(initialOffsetX = { -100 }) + fadeIn()) {
                LearnCategoryCard("▲ ■ ●\nShapes", Color(0xFF4CAF50))
            }
            AnimatedVisibility(visible = visible, enter = slideInHorizontally(initialOffsetX = { 100 }) + fadeIn()) {
                LearnCategoryCard("🎨\nColors", Color(0xFF9C27B0))
            }
        }
    }
}

@Composable
fun LearnCategoryCard(title: String, color: Color) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .bouncyClickable { }
            .background(color, RoundedCornerShape(16.dp))
            .padding(24.dp)
    ) {
        Text(
            text = title,
            color = Color.White,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            lineHeight = 32.sp
        )
    }
}

// 6. Play Quiz
@Composable
fun QuizScreen(navController: NavController) {
    val infiniteTransition = rememberInfiniteTransition(label = "starBounce")
    val scale by infiniteTransition.animateFloat(
        initialValue = 0.8f, targetValue = 1.2f,
        animationSpec = infiniteRepeatable(animation = tween(600, easing = FastOutSlowInEasing), repeatMode = RepeatMode.Reverse),
        label = "scale"
    )
    val rotation by infiniteTransition.animateFloat(
        initialValue = -15f, targetValue = 15f,
        animationSpec = infiniteRepeatable(animation = tween(800, easing = LinearOutSlowInEasing), repeatMode = RepeatMode.Reverse),
        label = "rotation"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(Color(0xFFE0F7FA), Color(0xFFB2EBF2)))),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Great Job!",
            fontSize = 42.sp,
            fontWeight = FontWeight.ExtraBold,
            color = Color(0xFF00ACC1)
        )
        Spacer(modifier = Modifier.height(48.dp))
        
        Icon(
            Icons.Default.Star, 
            contentDescription = null, 
            tint = Color(0xFFFFC107), 
            modifier = Modifier
                .size(160.dp)
                .graphicsLayer {
                    scaleX = scale
                    scaleY = scale
                    rotationZ = rotation
                }
        )
        
        Spacer(modifier = Modifier.height(48.dp))
        
        Text(
            text = "You are a SUPERSTAR! 🌟",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFFFF5252)
        )
        
        Spacer(modifier = Modifier.height(48.dp))
        
        Box(
            modifier = Modifier
                .bouncyClickable { navController.popBackStack() }
                .background(Color(0xFF00BCD4), RoundedCornerShape(24.dp))
                .padding(horizontal = 32.dp, vertical = 16.dp)
        ) {
            Text("Back to Home", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        }
    }
}

// 7. Parent Dashboard
@Composable
fun DashboardScreen(navController: NavController) {
    var selectedTab by remember { mutableStateOf("Overview") }
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF3E5F5))
            .padding(16.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = { navController.popBackStack() }) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", modifier = Modifier.size(32.dp), tint = Color(0xFF673AB7))
            }
            Text(
                text = "Parent Dashboard",
                fontSize = 28.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color(0xFF673AB7),
                modifier = Modifier.padding(start = 8.dp)
            )
        }
        Spacer(modifier = Modifier.height(24.dp))
        
        // Content area based on selected tab
        Box(modifier = Modifier.weight(1f)) {
            when (selectedTab) {
                "Overview" -> DashboardOverviewContent()
                "Profile" -> ProfileContent()
            }
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // Bottom Tabs
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White, RoundedCornerShape(24.dp))
                .padding(vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            DashboardTab(
                icon = Icons.Default.Home, 
                title = "Overview", 
                selected = selectedTab == "Overview",
                onClick = { selectedTab = "Overview" }
            )
            DashboardTab(
                icon = Icons.Default.Person, 
                title = "Profile", 
                selected = selectedTab == "Profile",
                onClick = { selectedTab = "Profile" }
            )
        }
    }
}

@Composable
fun DashboardOverviewContent() {
    var progress by remember { mutableFloatStateOf(0f) }
    
    LaunchedEffect(Unit) {
        animate(
            initialValue = 0f,
            targetValue = 0.85f,
            animationSpec = tween(1500, easing = FastOutSlowInEasing)
        ) { value, _ -> progress = value }
    }
    
    Card(
        modifier = Modifier.fillMaxWidth(), 
        shape = RoundedCornerShape(24.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(modifier = Modifier.padding(24.dp)) {
            Text("Track your child's progress easily!", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color.DarkGray)
            Spacer(modifier = Modifier.height(24.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically, 
                horizontalArrangement = Arrangement.SpaceBetween, 
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("✅ Lessons Completed", fontSize = 16.sp)
                    Text("✅ Quizzes Done", fontSize = 16.sp)
                    Text("✅ Time Spent", fontSize = 16.sp)
                }
                Box(contentAlignment = Alignment.Center, modifier = Modifier.size(90.dp)) {
                    CircularProgressIndicator(
                        progress = { 1f },
                        modifier = Modifier.fillMaxSize(),
                        color = Color(0xFFE0E0E0),
                        strokeWidth = 12.dp,
                        trackColor = Color.Transparent,
                    )
                    CircularProgressIndicator(
                        progress = { progress },
                        modifier = Modifier.fillMaxSize(),
                        color = Color(0xFF00E676),
                        strokeWidth = 12.dp,
                        trackColor = Color.Transparent,
                    )
                    Text("${(progress * 100).toInt()}%", fontWeight = FontWeight.ExtraBold, fontSize = 20.sp, color = Color(0xFF2E7D32))
                }
            }
        }
    }
}

@Composable
fun ProfileContent() {
    var childName by remember { mutableStateOf("") }
    var childAge by remember { mutableStateOf("") }
    var isSaved by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier.fillMaxWidth(), 
        shape = RoundedCornerShape(24.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("Child's Profile", fontSize = 24.sp, fontWeight = FontWeight.ExtraBold, color = Color(0xFF673AB7))
            
            OutlinedTextField(
                value = childName,
                onValueChange = { childName = it; isSaved = false },
                label = { Text("Child's Name") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                shape = RoundedCornerShape(12.dp)
            )
            
            OutlinedTextField(
                value = childAge,
                onValueChange = { childAge = it; isSaved = false },
                label = { Text("Age") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                shape = RoundedCornerShape(12.dp)
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Button(
                onClick = { isSaved = true },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .bouncyClickable { isSaved = true },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF00E676)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(if (isSaved) "Saved! ✅" else "Save Profile", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun DashboardTab(icon: ImageVector, title: String, selected: Boolean, onClick: () -> Unit) {
    val color = if (selected) Color(0xFF673AB7) else Color.Gray
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.bouncyClickable(onClick)
    ) {
        Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(28.dp))
        Spacer(modifier = Modifier.height(4.dp))
        Text(title, fontSize = 12.sp, color = color, fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal)
    }
}
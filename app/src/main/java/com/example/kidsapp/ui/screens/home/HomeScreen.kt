package com.example.kidsapp.ui.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LibraryMusic
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.SportsEsports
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.kidsapp.UserProfile
import com.example.kidsapp.ui.components.AvatarDisplay
import com.example.kidsapp.ui.components.bouncyClickable

@Composable
fun HomeScreen(navController: NavController) {
    // Playful sky-to-grass gradient
    val backgroundGradient = Brush.verticalGradient(
        colors = listOf(Color(0xFF64B5F6), Color(0xFF81C784), Color(0xFF4CAF50))
    )

    Scaffold(
        bottomBar = { HomeBottomNavigation(navController) },
        containerColor = Color.Transparent
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(backgroundGradient)
                .padding(innerPadding)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .statusBarsPadding()
                    .padding(horizontal = 24.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                Spacer(modifier = Modifier.height(16.dp))

                // Top Header (Profile + Settings)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Profile Bubble
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .weight(1f)
                            .shadow(8.dp, RoundedCornerShape(percent = 50))
                            .background(Color.White, RoundedCornerShape(percent = 50))
                            .bouncyClickable { navController.navigate("dashboard") }
                            .padding(end = 16.dp)
                    ) {
                        // Avatar Circle
                        Box(
                            modifier = Modifier
                                .size(65.dp)
                                .background(Color(0xFF81D4FA), CircleShape) // Blue border to match
                                .padding(3.dp)
                                .background(Color.White, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            AvatarDisplay(modifier = Modifier.fillMaxSize().clip(CircleShape))
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        
                        Column(modifier = Modifier.padding(vertical = 8.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = "Hello, ${UserProfile.name.value}!", 
                                    fontSize = 18.sp, 
                                    fontWeight = FontWeight.ExtraBold, 
                                    color = Color(0xFF1565C0)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Icon(Icons.Default.Star, contentDescription = "Star", tint = Color(0xFFFFC107), modifier = Modifier.size(18.dp))
                            }
                            Text(
                                text = "Ready to learn today?", 
                                fontSize = 13.sp, 
                                fontWeight = FontWeight.Medium, 
                                color = Color(0xFF1976D2)
                            )
                        }
                    }
                    
                    Spacer(modifier = Modifier.width(16.dp))
                    
                    // Settings Button
                    Box(
                        modifier = Modifier
                            .size(56.dp)
                            .shadow(8.dp, CircleShape)
                            .background(Color.White, CircleShape)
                            .bouncyClickable { navController.navigate("dashboard") },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.Settings, contentDescription = "Settings", tint = Color(0xFF1A237E), modifier = Modifier.size(32.dp))
                    }
                }
                
                Spacer(modifier = Modifier.height(24.dp))
                
                // Progress Card
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF9C4)),
                    elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.Star, contentDescription = "Star", tint = Color(0xFFFF9800), modifier = Modifier.size(32.dp))
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("Your Learning Progress", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1A237E))
                            }
                            Text("65%", fontSize = 22.sp, fontWeight = FontWeight.ExtraBold, color = Color(0xFF1A237E))
                        }
                        
                        Spacer(modifier = Modifier.height(12.dp))
                        
                        // Progress Bar
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(16.dp)
                                .background(Color(0xFFE0E0E0), RoundedCornerShape(8.dp))
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth(0.65f)
                                    .fillMaxHeight()
                                    .background(Color(0xFF4CAF50), RoundedCornerShape(8.dp))
                            )
                        }
                        
                        Spacer(modifier = Modifier.height(12.dp))
                        
                        Text(
                            text = "⭐ Great Job!", 
                            modifier = Modifier.fillMaxWidth(), 
                            textAlign = TextAlign.Center,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFFE65100)
                        )
                    }
                }
                
                Spacer(modifier = Modifier.height(24.dp))
                
                // 2x2 Grid of Activities
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    ActivityCard(
                        modifier = Modifier.weight(1f),
                        title = "Learn",
                        subtitle = "(Letters & Numbers)",
                        color = Color(0xFFFF80AB), // Pink
                        icon = Icons.AutoMirrored.Filled.MenuBook,
                        onClick = { navController.navigate("learn") }
                    )
                    ActivityCard(
                        modifier = Modifier.weight(1f),
                        title = "Play",
                        subtitle = "Fun Games",
                        color = Color(0xFF64FFDA), // Teal/Green
                        icon = Icons.Default.SportsEsports,
                        onClick = { navController.navigate("quiz") }
                    )
                }
                
                Spacer(modifier = Modifier.height(16.dp))
                
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    ActivityCard(
                        modifier = Modifier.weight(1f),
                        title = "Sing",
                        subtitle = "Rhymes & Songs",
                        color = Color(0xFFB388FF), // Purple
                        icon = Icons.Default.LibraryMusic,
                        onClick = {  }
                    )
                    ActivityCard(
                        modifier = Modifier.weight(1f),
                        title = "Stories",
                        subtitle = "Read & Enjoy",
                        color = Color(0xFFFFD54F), // Yellow/Orange
                        icon = Icons.Default.Book,
                        onClick = {  }
                    )
                }
                
                Spacer(modifier = Modifier.height(24.dp))
                
                // Today's Challenge
                Card(
                    modifier = Modifier.fillMaxWidth().padding(bottom = 24.dp),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF3E0)),
                    elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(20.dp).fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.EmojiEvents, contentDescription = "Trophy", tint = Color(0xFFFFB300), modifier = Modifier.size(48.dp))
                        Spacer(modifier = Modifier.width(16.dp))
                        Column {
                            Text("Today's Challenge", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1A237E))
                            Text("Complete Tasks", fontSize = 14.sp, fontWeight = FontWeight.Medium, color = Color(0xFF424242))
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
    icon: ImageVector,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier
            .aspectRatio(1f)
            .bouncyClickable(onClick),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = color),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(icon, contentDescription = title, tint = Color.White, modifier = Modifier.size(64.dp))
            Spacer(modifier = Modifier.height(8.dp))
            Text(title, fontSize = 24.sp, fontWeight = FontWeight.ExtraBold, color = Color.White)
            Text(subtitle, fontSize = 12.sp, fontWeight = FontWeight.Medium, color = Color.White, textAlign = TextAlign.Center)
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
            label = { Text("Home", fontWeight = FontWeight.Bold) },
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
            label = { Text("My Learning") },
            colors = NavigationBarItemDefaults.colors(
                unselectedIconColor = Color.Gray,
                unselectedTextColor = Color.Gray
            )
        )
        NavigationBarItem(
            selected = false,
            onClick = { navController.navigate("dashboard") },
            icon = { Icon(Icons.Default.Person, contentDescription = "Profile") },
            label = { Text("Profile") },
            colors = NavigationBarItemDefaults.colors(
                unselectedIconColor = Color.Gray,
                unselectedTextColor = Color.Gray
            )
        )
    }
}
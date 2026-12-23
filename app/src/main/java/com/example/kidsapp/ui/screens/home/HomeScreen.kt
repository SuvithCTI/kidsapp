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
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.kidsapp.UserProfile
import com.example.kidsapp.ui.components.AvatarDisplay
import com.example.kidsapp.ui.components.AppText
import com.example.kidsapp.ui.components.bouncyClickable

@Composable
fun HomeScreen(navController: NavController) {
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
                                    modifier = Modifier.size(16.dp)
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
                            modifier = Modifier.size(28.dp)
                        )
                    }
                }
                
                Spacer(modifier = Modifier.height(20.dp))
                
                // Progress Card
                Card(
                    modifier = Modifier.fillMaxWidth(),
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
                                    modifier = Modifier.size(28.dp)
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
                        icon = Icons.AutoMirrored.Filled.MenuBook,
                        onClick = { navController.navigate("learn") }
                    )
                    ActivityCard(
                        modifier = Modifier.weight(1f),
                        title = "Play",
                        subtitle = "Fun Games",
                        color = Color(0xFF64FFDA),
                        icon = Icons.Default.SportsEsports,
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
                        icon = Icons.Default.LibraryMusic,
                        onClick = { navController.navigate("rhymes") }
                    )
                    ActivityCard(
                        modifier = Modifier.weight(1f),
                        title = "Stories",
                        subtitle = "Read & Enjoy",
                        color = Color(0xFFFFD54F),
                        icon = Icons.Default.Book,
                        onClick = { navController.navigate("stories") }
                    )
                }
                
                Spacer(modifier = Modifier.height(20.dp))
                
                // Today's Challenge
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 20.dp),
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
                            modifier = Modifier.size(42.dp)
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
                                text = "Complete Tasks", 
                                fontSize = 13.sp, 
                                fontWeight = FontWeight.Medium, 
                                color = Color(0xFF424242),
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
    icon: ImageVector,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier
            .aspectRatio(1f)
            .bouncyClickable(onClick),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = color),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = icon, 
                contentDescription = title, 
                tint = Color.White, 
                modifier = Modifier.size(48.dp)
            )
            Spacer(modifier = Modifier.height(6.dp))
            AppText(
                text = title, 
                fontSize = 18.sp, 
                fontWeight = FontWeight.ExtraBold, 
                color = Color.White,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(2.dp))
            AppText(
                text = subtitle, 
                fontSize = 11.sp, 
                fontWeight = FontWeight.Medium, 
                color = Color.White, 
                textAlign = TextAlign.Center,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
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

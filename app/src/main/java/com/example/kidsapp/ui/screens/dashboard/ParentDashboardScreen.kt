package com.example.kidsapp.ui.screens.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import com.example.kidsapp.UserProfile
import com.example.kidsapp.ui.components.AvatarDisplay
import com.example.kidsapp.ui.components.bouncyClickable
import com.example.kidsapp.ui.components.AppText

@Composable
fun ParentDashboardScreen(navController: NavController) {
    var selectedTab by remember { mutableStateOf("Overview") }
    
    Scaffold(
        bottomBar = { DashboardBottomNav(navController, selectedTab) { selectedTab = it } },
        containerColor = Color(0xFFF5F5F5)
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
        ) {
            // Top Section (Dark Blue)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .background(
                        color = Color(0xFF1A237E),
                        shape = RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp)
                    )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .statusBarsPadding()
                        .padding(top = 16.dp, start = 24.dp, end = 24.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(onClick = { navController.popBackStack() }) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
                        }
                        AppText("Parent Dashboard", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color.White)
                        IconButton(onClick = { }) {
                            Icon(Icons.Default.Settings, contentDescription = "Settings", tint = Color.White)
                        }
                    }
                }
            }

            if (selectedTab == "Overview") {
                DashboardOverview()
            } else {
                ProfileContent()
            }
            
            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

@Composable
fun DashboardOverview() {
    Column {
        // Overlapping Profile Card
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
                .offset(y = (-64).dp),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(64.dp)
                            .background(Color(0xFFE3F2FD), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        AvatarDisplay(modifier = Modifier.fillMaxSize().clip(CircleShape))
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Column {
                        AppText(UserProfile.name.value, fontSize = 22.sp, fontWeight = FontWeight.ExtraBold, color = Color(0xFF1A237E))
                        AppText("Switch Child ▼", fontSize = 14.sp, color = Color(0xFF5C6BC0))
                    }
                }
            }
        }

        // Stats Row
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
                .offset(y = (-40).dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            StatItem("320", "Total Points", Color(0xFFFFD54F))
            StatItem("48", "Lessons", Color(0xFF81C784))
            StatItem("6.5h", "Time", Color(0xFF64B5F6))
        }

        // Weekly Progress
        Column(modifier = Modifier.padding(horizontal = 24.dp).offset(y = (-16).dp)) {
            AppText("Weekly Progress", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color(0xFF424242))
            Spacer(modifier = Modifier.height(16.dp))
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp)
                        .height(120.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.Bottom
                ) {
                    val heights = listOf(40, 60, 80, 50, 90, 30, 70)
                    val days = listOf("M", "T", "W", "T", "F", "S", "S")
                    
                    heights.zip(days).forEach { (h, d) ->
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Box(
                                modifier = Modifier
                                    .width(20.dp)
                                    .height(h.dp)
                                    .clip(RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp))
                                    .background(Color(0xFF5C6BC0))
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            AppText(d, fontSize = 12.sp, color = Color(0xFF757575))
                        }
                    }
                }
            }
        }

        // Subject Performance
        Column(modifier = Modifier.padding(horizontal = 24.dp)) {
            AppText("Subject Performance", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color(0xFF424242))
            Spacer(modifier = Modifier.height(16.dp))
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    SubjectProgress("English", 0.95f, Color(0xFFF06292))
                    Spacer(modifier = Modifier.height(16.dp))
                    SubjectProgress("Math", 0.80f, Color(0xFF4DB6AC))
                    Spacer(modifier = Modifier.height(16.dp))
                    SubjectProgress("General Knowledge", 0.90f, Color(0xFFFFB74D))
                }
            }
        }
    

            Spacer(modifier = Modifier.height(32.dp))
        }
    }

@Composable
fun ProfileContent() {
    var childName by remember { mutableStateOf(UserProfile.name.value) }
    var childAge by remember { mutableStateOf(UserProfile.age.value) }
    var selectedLanguage by remember { mutableStateOf(UserProfile.language.value.ifBlank { "English" }) }
    var isSaved by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp),
        shape = RoundedCornerShape(24.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            AppText("Child's Profile", fontSize = 24.sp, fontWeight = FontWeight.ExtraBold, color = Color(0xFF1A237E))
            
            OutlinedTextField(
                value = childName,
                onValueChange = { childName = it; isSaved = false },
                label = { AppText("Child's Name") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                shape = RoundedCornerShape(12.dp)
            )
            
            OutlinedTextField(
                value = childAge,
                onValueChange = { childAge = it; isSaved = false },
                label = { AppText("Age") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                shape = RoundedCornerShape(12.dp)
            )
            
            Spacer(modifier = Modifier.height(4.dp))

            // Language Selection Section in Profile
            AppText("App Language", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1A237E))
            
            val languages = listOf("English", "Tamil", "Hindi")
            val languageLabels = mapOf(
                "English" to "English 🇬🇧",
                "Tamil" to "தமிழ் 🇮🇳",
                "Hindi" to "हिंदी 🇮🇳"
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                languages.forEach { lang ->
                    val isSelected = selectedLanguage == lang
                    Button(
                        onClick = {
                            selectedLanguage = lang
                            isSaved = false
                        },
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isSelected) Color(0xFF1565C0) else Color(0xFFF0F0F0),
                            contentColor = if (isSelected) Color.White else Color(0xFF424242)
                        ),
                        contentPadding = PaddingValues(horizontal = 4.dp, vertical = 6.dp)
                    ) {
                        AppText(
                            text = languageLabels[lang] ?: lang,
                            fontSize = 13.sp,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
            
            Button(
                onClick = { 
                    UserProfile.name.value = childName
                    UserProfile.age.value = childAge
                    UserProfile.language.value = selectedLanguage
                    isSaved = true 
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF00E676)),
                shape = RoundedCornerShape(12.dp)
            ) {
                AppText(if (isSaved) "Saved! ✅" else "Save Profile", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun StatItem(value: String, label: String, color: Color) {
    Card(
        modifier = Modifier.size(100.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            AppText(value, fontSize = 24.sp, fontWeight = FontWeight.ExtraBold, color = color)
            AppText(label, fontSize = 12.sp, color = Color(0xFF757575))
        }
    }
}

@Composable
fun SubjectProgress(subject: String, progress: Float, color: Color) {
    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            AppText(subject, fontSize = 16.sp, fontWeight = FontWeight.SemiBold, color = Color(0xFF424242))
            AppText("${(progress * 100).toInt()}%", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = color)
        }
        Spacer(modifier = Modifier.height(8.dp))
        LinearProgressIndicator(
            progress = { progress },
            modifier = Modifier
                .fillMaxWidth()
                .height(12.dp)
                .clip(RoundedCornerShape(6.dp)),
            color = color,
            trackColor = color.copy(alpha = 0.2f)
        )
    }
}

@Composable
fun DashboardBottomNav(navController: NavController, selectedTab: String, onTabSelect: (String) -> Unit) {
    NavigationBar(containerColor = Color.White) {
        NavigationBarItem(
            icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
            label = { AppText("Home") },
            selected = false,
            onClick = { navController.navigate("home") }
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.Analytics, contentDescription = "Overview") },
            label = { AppText("Overview") },
            selected = selectedTab == "Overview",
            onClick = { onTabSelect("Overview") }
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.Person, contentDescription = "Profile") },
            label = { AppText("Profile") },
            selected = selectedTab == "Profile",
            onClick = { onTabSelect("Profile") }
        )
    }
}

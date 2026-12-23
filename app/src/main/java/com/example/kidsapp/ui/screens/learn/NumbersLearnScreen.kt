package com.example.kidsapp.ui.screens.learn

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.kidsapp.ui.components.bouncyClickable
import com.example.kidsapp.ui.components.AppText

@Composable
fun NumbersLearnScreen(navController: NavController) {
    var selectedNumber by remember { mutableStateOf<Int?>(null) }
    
    val numberWords = listOf("Zero", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine", "Ten")
    val emojis = listOf("🌟", "🍎", "🚗", "🐶", "🎈", "🦋", "🍭", "🌻", "🦖", "🚀", "🍕")
    val cardColors = listOf(
        Color(0xFFFFCDD2), // Light Red
        Color(0xFFBBDEFB), // Light Blue
        Color(0xFFFFF9C4), // Light Yellow
        Color(0xFFE1BEE7), // Light Purple
        Color(0xFFC8E6C9)  // Light Green
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFE8F5E9))
            .statusBarsPadding()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Spacer(modifier = Modifier.height(8.dp))
        
        // Top Bar
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = { 
                    if (selectedNumber != null) {
                        selectedNumber = null
                    } else {
                        navController.popBackStack()
                    }
                },
                modifier = Modifier.background(Color.White, CircleShape).bouncyClickable {
                    if (selectedNumber != null) {
                        selectedNumber = null 
                    } else {
                        navController.popBackStack() 
                    }
                }
            ) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color(0xFF2E7D32))
            }
            Spacer(modifier = Modifier.width(16.dp))
            AppText(
                text = if (selectedNumber == null) "123 Numbers" else "Number ${selectedNumber}", 
                fontSize = 26.sp, 
                fontWeight = FontWeight.ExtraBold, 
                color = Color(0xFF2E7D32)
            )
        }
        
        Spacer(modifier = Modifier.height(20.dp))
        
        AnimatedContent(targetState = selectedNumber, label = "number_anim") { num ->
            if (num == null) {
                // Show Grid of Numbers 1 to 10
                val numbersList = (1..10).toList()
                val chunkedNumbers = numbersList.chunked(2)
                Column(modifier = Modifier.fillMaxWidth()) {
                    chunkedNumbers.forEach { rowNums ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            rowNums.forEach { i ->
                                val color = cardColors[i % cardColors.size]
                                Card(
                                    modifier = Modifier
                                        .weight(1f)
                                        .aspectRatio(1f)
                                        .bouncyClickable { selectedNumber = i },
                                    shape = RoundedCornerShape(32.dp),
                                    colors = CardDefaults.cardColors(containerColor = color),
                                    elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
                                ) {
                                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                                        AppText(i.toString(), fontSize = 64.sp, fontWeight = FontWeight.Black, color = Color(0xFF37474F))
                                    }
                                }
                            }
                        }
                        Spacer(modifier = Modifier.height(16.dp))
                    }
                }
            } else {
                // Show Interactive Detail View
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Card(
                        shape = RoundedCornerShape(36.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 10.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(24.dp).fillMaxWidth(),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            AppText(num.toString(), fontSize = 110.sp, fontWeight = FontWeight.Black, color = Color(0xFF1B5E20))
                            AppText(numberWords[num], fontSize = 38.sp, fontWeight = FontWeight.Bold, color = Color(0xFF388E3C))
                            
                            Spacer(modifier = Modifier.height(24.dp))
                            
                            val emoji = emojis[num]
                            val rows = if (num > 5) 2 else 1
                            val itemsPerRow = if (num > 5) (num + 1) / 2 else num
                            
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                for (r in 0 until rows) {
                                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                                        val count = if (r == 0) itemsPerRow else num - itemsPerRow
                                        for (c in 0 until count) {
                                            AppText(emoji, fontSize = 42.sp)
                                        }
                                    }
                                    Spacer(modifier = Modifier.height(12.dp))
                                }
                            }
                        }
                    }
                }
            }
        }
        
        Spacer(modifier = Modifier.height(24.dp))
    }
}

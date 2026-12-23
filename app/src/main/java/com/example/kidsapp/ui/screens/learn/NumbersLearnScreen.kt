package com.example.kidsapp.ui.screens.learn

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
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
            .background(Color(0xFFE8F5E9)) // Soft green background
            .padding(16.dp)
    ) {
        Spacer(modifier = Modifier.height(32.dp))
        
        // Top Bar
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = { 
                    if (selectedNumber != null) {
                        selectedNumber = null // Go back to grid
                    } else {
                        navController.popBackStack() // Go back to Learn screen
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
            Text(
                text = if (selectedNumber == null) "Learn Numbers" else "Number ${selectedNumber}", 
                fontSize = 28.sp, 
                fontWeight = FontWeight.ExtraBold, 
                color = Color(0xFF2E7D32)
            )
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        AnimatedContent(targetState = selectedNumber, label = "number_anim") { num ->
            if (num == null) {
                // Show Grid of Numbers 1 to 10
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    items((1..10).toList()) { i ->
                        val color = cardColors[i % cardColors.size]
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .aspectRatio(1f)
                                .bouncyClickable { selectedNumber = i },
                            shape = RoundedCornerShape(32.dp),
                            colors = CardDefaults.cardColors(containerColor = color),
                            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
                        ) {
                            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                                Text(i.toString(), fontSize = 72.sp, fontWeight = FontWeight.Black, color = Color(0xFF37474F))
                            }
                        }
                    }
                }
            } else {
                // Show Interactive Detail View
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Card(
                        shape = RoundedCornerShape(40.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 12.dp),
                        modifier = Modifier.padding(16.dp).fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(32.dp).fillMaxWidth(),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(num.toString(), fontSize = 140.sp, fontWeight = FontWeight.Black, color = Color(0xFF1B5E20))
                            Text(numberWords[num], fontSize = 48.sp, fontWeight = FontWeight.Bold, color = Color(0xFF388E3C))
                            
                            Spacer(modifier = Modifier.height(40.dp))
                            
                            // Visual count of items! Great for learning!
                            val emoji = emojis[num]
                            val rows = if (num > 5) 2 else 1
                            val itemsPerRow = if (num > 5) (num + 1) / 2 else num
                            
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                for (r in 0 until rows) {
                                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                                        val count = if (r == 0) itemsPerRow else num - itemsPerRow
                                        for (c in 0 until count) {
                                            Text(emoji, fontSize = 48.sp)
                                        }
                                    }
                                    Spacer(modifier = Modifier.height(16.dp))
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
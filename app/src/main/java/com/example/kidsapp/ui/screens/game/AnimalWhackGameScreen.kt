package com.example.kidsapp.ui.screens.game

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.kidsapp.ui.components.AppText
import kotlinx.coroutines.delay

@Composable
fun AnimalWhackGameScreen(navController: NavController) {
    val animals = listOf("🐶", "🐱", "🐭", "🐹", "🐰", "🦊", "🐻", "🐼", "🦁")
    
    val targetAnimal = remember { mutableStateOf(animals.random()) }
    val score = remember { mutableStateOf(0) }
    
    // Grid 3x3 (0..8)
    val activeHoles = remember { mutableStateMapOf<Int, String>() }
    
    LaunchedEffect(Unit) {
        while (true) {
            activeHoles.clear()
            val numActive = (2..4).random()
            val chosenHoles = (0..8).shuffled().take(numActive)
            
            // Ensure target is present 60% of the time
            val hasTarget = Math.random() > 0.4
            
            chosenHoles.forEachIndexed { index, holeIndex ->
                if (index == 0 && hasTarget) {
                    activeHoles[holeIndex] = targetAnimal.value
                } else {
                    var randAnim = animals.random()
                    while (randAnim == targetAnimal.value && hasTarget) {
                        randAnim = animals.random() // Don't duplicate target
                    }
                    activeHoles[holeIndex] = randAnim
                }
            }
            delay(1500) // Stay up for 1.5s
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFDCEDC8))
            .statusBarsPadding()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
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
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color(0xFF33691E))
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
                    AppText(targetAnimal.value, fontSize = 24.sp)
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
        
        Spacer(modifier = Modifier.height(64.dp))
        
        // 3x3 Grid
        LazyVerticalGrid(
            columns = GridCells.Fixed(3),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.fillMaxWidth().aspectRatio(1f)
        ) {
            items(9) { index ->
                val animal = activeHoles[index]
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(1f)
                        .background(Color(0xFF795548), CircleShape) // Hole color
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null
                        ) {
                            if (animal == targetAnimal.value) {
                                score.value += 10
                                targetAnimal.value = animals.random() // Change target
                                activeHoles.remove(index) // Whack!
                            } else if (animal != null) {
                                score.value = maxOf(0, score.value - 5)
                            }
                        },
                    contentAlignment = Alignment.Center
                ) {
                    if (animal != null) {
                        AppText(animal, fontSize = 56.sp)
                    }
                }
            }
        }
    }
}
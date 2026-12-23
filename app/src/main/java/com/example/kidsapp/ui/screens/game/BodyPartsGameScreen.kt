package com.example.kidsapp.ui.screens.game

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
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
import com.example.kidsapp.ui.components.AppText

@Composable
fun BodyPartsGameScreen(navController: NavController) {
    val bodyPartsMap = mapOf(
        "Eyes" to "👀",
        "Nose" to "👃",
        "Mouth" to "👄",
        "Ear" to "👂",
        "Hand" to "🖐️",
        "Foot" to "🦶",
        "Brain" to "🧠",
        "Tooth" to "🦷"
    )
    
    var options by remember { mutableStateOf(bodyPartsMap.keys.shuffled().take(4)) }
    var target by remember { mutableStateOf(options.random()) }
    var score by remember { mutableStateOf(0) }
    
    fun nextRound() {
        options = bodyPartsMap.keys.shuffled().take(4)
        target = options.random()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFCE4EC))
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
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color(0xFFC2185B))
            }
            
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFD54F))
            ) {
                Row(modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp), verticalAlignment = Alignment.CenterVertically) {
                    AppText("⭐ $score", fontSize = 20.sp, fontWeight = FontWeight.ExtraBold, color = Color(0xFFE65100))
                }
            }
        }
        
        Spacer(modifier = Modifier.height(48.dp))
        
        AppText(
            text = "Where is the...",
            fontSize = 24.sp,
            color = Color(0xFF880E4F),
            modifier = Modifier.fillMaxWidth(),
            textAlign = androidx.compose.ui.text.style.TextAlign.Center
        )
        AppText(
            text = target,
            fontSize = 56.sp,
            fontWeight = FontWeight.Black,
            color = Color(0xFFD81B60),
            modifier = Modifier.fillMaxWidth(),
            textAlign = androidx.compose.ui.text.style.TextAlign.Center
        )
        
        Spacer(modifier = Modifier.height(48.dp))
        
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.weight(1f)
        ) {
            items(options) { opt ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(1f)
                        .bouncyClickable {
                            if (opt == target) {
                                score += 10
                                nextRound()
                            } else {
                                score = maxOf(0, score - 5)
                            }
                        },
                    shape = RoundedCornerShape(32.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
                ) {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        AppText(bodyPartsMap[opt]!!, fontSize = 72.sp)
                    }
                }
            }
        }
    }
}
package com.example.kidsapp.ui.screens.learn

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
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.kidsapp.ui.components.bouncyClickable

data class Category(val title: String, val emoji: String)

@Composable
fun LearnScreen(navController: NavController) {
    val categories = listOf(
        Category("ABC Letters", "🔤"),
        Category("Tamil Letters", "அ"),
        Category("123 Numbers", "🔢"),
        Category("Shapes", "⭕"),
        Category("Colors", "🎨"),
        Category("Fruits & Veggies", "🍎"),
        Category("Animals", "🐶"),
        Category("Body Parts", "👋")
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFE8EAF6)) // Soft indigo
            .padding(16.dp)
    ) {
        Spacer(modifier = Modifier.height(16.dp))
        
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            IconButton(
                onClick = { navController.popBackStack() },
                modifier = Modifier
                    .background(Color.White, CircleShape)
                    .bouncyClickable { navController.popBackStack() }
            ) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color(0xFF3F51B5))
            }
            
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Let's Learn!", fontSize = 24.sp, fontWeight = FontWeight.ExtraBold, color = Color(0xFF3F51B5))
                Text("Tap on a category", fontSize = 14.sp, color = Color(0xFF5C6BC0))
            }
            
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFD54F))
            ) {
                Row(modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text("⭐ 25", fontWeight = FontWeight.Bold, color = Color(0xFFE65100))
                }
            }
        }
        
        Spacer(modifier = Modifier.height(32.dp))
        
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.weight(1f)
        ) {
            items(categories) { category ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(1f)
                        .bouncyClickable {
                            when (category.title) {
                                "ABC Letters" -> navController.navigate("abc_letters")
                                "Tamil Letters" -> navController.navigate("tamil_letters")
                                "123 Numbers" -> navController.navigate("numbers_learn")
                                "Shapes" -> navController.navigate("shapes_learn")
                                "Colors" -> navController.navigate("colors_learn")
                                "Fruits & Veggies" -> navController.navigate("fruits_learn")
                                "Animals" -> navController.navigate("animal_game")
                                "Body Parts" -> navController.navigate("body_parts_game")
                                else -> navController.navigate("quiz")
                            }
                        },
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(text = category.emoji, fontSize = 56.sp)
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = category.title,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF1A237E), // Darker blue like in the screenshot
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        }
    }
}

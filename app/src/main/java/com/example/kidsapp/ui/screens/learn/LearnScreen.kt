package com.example.kidsapp.ui.screens.learn

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Star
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
import com.example.kidsapp.ui.components.AppText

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
            .statusBarsPadding()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Spacer(modifier = Modifier.height(8.dp))
        
        // Header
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
                AppText("Let's Learn!", fontSize = 24.sp, fontWeight = FontWeight.ExtraBold, color = Color(0xFF3F51B5))
                AppText("Tap on a category", fontSize = 13.sp, color = Color(0xFF5C6BC0))
            }
            
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFD54F))
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.Star, contentDescription = "Star", tint = Color(0xFFE65100), modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    AppText("25", fontWeight = FontWeight.Bold, color = Color(0xFFE65100))
                }
            }
        }
        
        Spacer(modifier = Modifier.height(24.dp))

        // Grid of Categories
        val chunkedCategories = categories.chunked(2)
        chunkedCategories.forEach { rowCategories ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                rowCategories.forEach { category ->
                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .height(150.dp)
                            .bouncyClickable {
                                when (category.title) {
                                    "ABC Letters" -> navController.navigate("abc_letters")
                                    "Tamil Letters" -> navController.navigate("tamil_letters")
                                    "123 Numbers" -> navController.navigate("numbers_learn")
                                    "Shapes" -> navController.navigate("shapes_learn")
                                    "Colors" -> navController.navigate("colors_learn")
                                    "Fruits & Veggies" -> navController.navigate("fruits_learn")
                                    "Animals" -> navController.navigate("animals_learn")
                                    "Body Parts" -> navController.navigate("body_parts_learn")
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
                                .padding(12.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            AppText(text = category.emoji, fontSize = 48.sp)
                            Spacer(modifier = Modifier.height(8.dp))
                            AppText(
                                text = category.title,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF1A237E),
                                textAlign = TextAlign.Center,
                                maxLines = 1
                            )
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }

        Spacer(modifier = Modifier.height(16.dp))
    }
}

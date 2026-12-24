package com.example.kidsapp.ui.screens.learn

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.SportsEsports
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.kidsapp.ui.components.AppText
import com.example.kidsapp.ui.components.bouncyClickable

data class FruitItem(
    val name: String,
    val emoji: String,
    val type: String, // "Fruit" or "Vegetable"
    val color: String,
    val funFact: String
)

@Composable
fun FruitsLearnScreen(navController: NavController) {
    val itemsList = listOf(
        FruitItem("Apple", "🍎", "Fruit", "Red", "Apples keep you healthy and strong! 💪"),
        FruitItem("Banana", "🍌", "Fruit", "Yellow", "Bananas give you instant energy to play! ⚡"),
        FruitItem("Broccoli", "🥦", "Vegetable", "Green", "Looks like little green trees & builds strong muscles! 🌳"),
        FruitItem("Carrot", "🥕", "Vegetable", "Orange", "Carrots give you super vision! 👁️"),
        FruitItem("Strawberry", "🍓", "Fruit", "Red", "Sweet and packed with Vitamin C! 🍓"),
        FruitItem("Corn", "🌽", "Vegetable", "Yellow", "Crunchy & delicious sweet corn! 🍿"),
        FruitItem("Watermelon", "🍉", "Fruit", "Green & Red", "92% juicy water to keep you refreshed! 🌊"),
        FruitItem("Orange", "🍊", "Fruit", "Orange", "Juicy and full of immune-boosting vitamins! 🍊"),
        FruitItem("Grapes", "🍇", "Fruit", "Purple", "Fun to eat, sweet little healthy snacks! 🍇"),
        FruitItem("Tomato", "🍅", "Vegetable", "Red", "Rich in lycopene for a happy heart! ❤️"),
        FruitItem("Pumpkin", "🎃", "Vegetable", "Orange", "Packed with fiber & super healthy! 🎃"),
        FruitItem("Pineapple", "🍍", "Fruit", "Yellow", "Sweet tropical fruit with a leafy crown! 👑")
    )

    var selectedItem by remember { mutableStateOf(itemsList.first()) }
    var filterType by remember { mutableStateOf("All") } // "All", "Fruit", "Vegetable"

    val filteredList = remember(filterType) {
        if (filterType == "All") itemsList else itemsList.filter { it.type == filterType }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFE8F5E9))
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
                Icon(
                    Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                    tint = Color(0xFF2E7D32)
                )
            }

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                AppText(
                    text = "Fruits & Veggies 🍎🥦",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color(0xFF2E7D32)
                )
                AppText(
                    text = "Yummy & Healthy Food!",
                    fontSize = 13.sp,
                    color = Color(0xFF4CAF50)
                )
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
                    AppText("45", fontWeight = FontWeight.Bold, color = Color(0xFFE65100))
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Showcase Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(28.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(
                modifier = Modifier
                    .padding(24.dp)
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .size(110.dp)
                        .background(Color(0xFFE8F5E9), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    AppText(text = selectedItem.emoji, fontSize = 64.sp)
                }

                Spacer(modifier = Modifier.height(16.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    AppText(
                        text = selectedItem.name,
                        fontSize = 28.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(0xFF2E7D32)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    SuggestionChip(
                        onClick = {},
                        label = { AppText(selectedItem.type, fontWeight = FontWeight.Bold, fontSize = 12.sp) },
                        colors = SuggestionChipDefaults.suggestionChipColors(
                            containerColor = if (selectedItem.type == "Fruit") Color(0xFFFFEBEE) else Color(0xFFE8F5E9),
                            labelColor = if (selectedItem.type == "Fruit") Color(0xFFC62828) else Color(0xFF2E7D32)
                        )
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))
                HorizontalDivider(color = Color(0xFFEEEEEE), thickness = 1.dp)
                Spacer(modifier = Modifier.height(12.dp))

                AppText(
                    text = "Health Fun Fact:",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF2E7D32)
                )
                Spacer(modifier = Modifier.height(4.dp))
                AppText(
                    text = selectedItem.funFact,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFF333333),
                    textAlign = TextAlign.Center
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Filter Buttons
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            listOf("All", "Fruit", "Vegetable").forEach { type ->
                val isSelected = filterType == type
                Button(
                    onClick = { filterType = type },
                    modifier = Modifier
                        .weight(1f)
                        .height(46.dp)
                        .bouncyClickable { filterType = type },
                    shape = RoundedCornerShape(16.dp),
                    contentPadding = PaddingValues(horizontal = 4.dp, vertical = 2.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isSelected) Color(0xFF2E7D32) else Color.White,
                        contentColor = if (isSelected) Color.White else Color(0xFF2E7D32)
                    )
                ) {
                    AppText(
                        text = if (type == "All") "All 🍎🥦" else if (type == "Fruit") "Fruits 🍎" else "Veggies 🥦",
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp,
                        maxLines = 1,
                        softWrap = false
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Grid of Fruits & Veggies
        val chunkedItems = filteredList.chunked(3)
        chunkedItems.forEach { rowItems ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                rowItems.forEach { item ->
                    val isSelected = selectedItem.name == item.name
                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .aspectRatio(1f)
                            .bouncyClickable { selectedItem = item },
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (isSelected) Color(0xFFC8E6C9) else Color.White
                        ),
                        elevation = CardDefaults.cardElevation(defaultElevation = if (isSelected) 6.dp else 2.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(8.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            AppText(text = item.emoji, fontSize = 36.sp)
                            Spacer(modifier = Modifier.height(4.dp))
                            AppText(
                                text = item.name,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF2E7D32),
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Play Mini Game Button
        Button(
            onClick = { navController.navigate("realtime_game") },
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp)
                .bouncyClickable { navController.navigate("realtime_game") },
            shape = RoundedCornerShape(28.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4CAF50))
        ) {
            Icon(Icons.Default.SportsEsports, contentDescription = "Play", tint = Color.White)
            Spacer(modifier = Modifier.width(8.dp))
            AppText(
                "Play Fruit Pop Game 🫧",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}

package com.example.kidsapp.ui.screens.learn

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Palette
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

data class ColorItem(
    val name: String,
    val color: Color,
    val emoji: String,
    val examples: String
)

@Composable
fun ColorsLearnScreen(navController: NavController) {
    val colorsList = listOf(
        ColorItem("Red", Color(0xFFE53935), "🔴", "Apple 🍎, Fire Truck 🚒, Strawberry 🍓"),
        ColorItem("Blue", Color(0xFF1E88E5), "🔵", "Ocean 🌊, Sky ☁️, Blueberry 🫐"),
        ColorItem("Yellow", Color(0xFFFDD835), "🟡", "Sun ☀️, Banana 🍌, Sunflower 🌻"),
        ColorItem("Green", Color(0xFF43A047), "🟢", "Leaf 🍃, Frog 🐸, Broccoli 🥦"),
        ColorItem("Orange", Color(0xFFFB8C00), "🟠", "Orange 🍊, Carrot 🥕, Tiger 🐅"),
        ColorItem("Purple", Color(0xFF8E24AA), "🟣", "Grapes 🍇, Eggplant 🍆, Crown 👑"),
        ColorItem("Pink", Color(0xFFEC407A), "🩷", "Flamingo 🦩, Flower 🌸, Cotton Candy 🍭"),
        ColorItem("Brown", Color(0xFF795548), "🤎", "Teddy Bear 🧸, Chocolate 🍫, Tree Bark 🪵")
    )

    var selectedColor by remember { mutableStateOf(colorsList.first()) }
    
    // Color Mixer state
    var mixColor1 by remember { mutableStateOf<ColorItem?>(colorsList[0]) } // Red
    var mixColor2 by remember { mutableStateOf<ColorItem?>(colorsList[2]) } // Yellow

    val mixedResultName = remember(mixColor1, mixColor2) {
        val c1 = mixColor1?.name
        val c2 = mixColor2?.name
        when {
            (c1 == "Red" && c2 == "Yellow") || (c1 == "Yellow" && c2 == "Red") -> Pair("Orange 🟠", Color(0xFFFB8C00))
            (c1 == "Blue" && c2 == "Yellow") || (c1 == "Yellow" && c2 == "Blue") -> Pair("Green 🟢", Color(0xFF43A047))
            (c1 == "Red" && c2 == "Blue") || (c1 == "Blue" && c2 == "Red") -> Pair("Purple 🟣", Color(0xFF8E24AA))
            (c1 == "Red" && c2 == "White") || (c1 == "White" && c2 == "Red") -> Pair("Pink 🩷", Color(0xFFEC407A))
            c1 == c2 -> Pair("${c1} ✨", mixColor1?.color ?: Color.Gray)
            else -> Pair("Custom Color 🎨", Color(0xFFAB47BC))
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFE1F5FE))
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
                    tint = Color(0xFF0288D1)
                )
            }

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                AppText(
                    text = "World of Colors 🎨",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color(0xFF0277BD)
                )
                AppText(
                    text = "Tap colors & mix them!",
                    fontSize = 13.sp,
                    color = Color(0xFF039BE5)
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
                    AppText("40", fontWeight = FontWeight.Bold, color = Color(0xFFE65100))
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
                        .size(100.dp)
                        .background(selectedColor.color, CircleShape)
                        .border(4.dp, Color.White, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    AppText(text = selectedColor.emoji, fontSize = 48.sp)
                }

                Spacer(modifier = Modifier.height(16.dp))

                AppText(
                    text = selectedColor.name,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = selectedColor.color
                )

                Spacer(modifier = Modifier.height(12.dp))
                HorizontalDivider(color = Color(0xFFEEEEEE), thickness = 1.dp)
                Spacer(modifier = Modifier.height(12.dp))

                AppText(
                    text = "Things with this color:",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF0277BD)
                )
                Spacer(modifier = Modifier.height(4.dp))
                AppText(
                    text = selectedColor.examples,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFF333333),
                    textAlign = TextAlign.Center
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Color Mixer Tool Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF9C4)),
            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
        ) {
            Column(
                modifier = Modifier.padding(18.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Palette, contentDescription = "Mix", tint = Color(0xFFF57F17))
                    Spacer(modifier = Modifier.width(8.dp))
                    AppText(
                        text = "Magic Color Mixer ✨",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFF57F17)
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Color 1 Bubble
                    Box(
                        modifier = Modifier
                            .size(56.dp)
                            .background(mixColor1?.color ?: Color.Red, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        AppText(mixColor1?.name?.take(1) ?: "", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 20.sp)
                    }

                    AppText("+", fontSize = 28.sp, fontWeight = FontWeight.ExtraBold, color = Color(0xFFF57F17))

                    // Color 2 Bubble
                    Box(
                        modifier = Modifier
                            .size(56.dp)
                            .background(mixColor2?.color ?: Color.Yellow, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        AppText(mixColor2?.name?.take(1) ?: "", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 20.sp)
                    }

                    AppText("=", fontSize = 28.sp, fontWeight = FontWeight.ExtraBold, color = Color(0xFFF57F17))

                    // Result Bubble
                    Box(
                        modifier = Modifier
                            .size(64.dp)
                            .background(mixedResultName.second, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        AppText("✨", fontSize = 28.sp)
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                AppText(
                    text = "Result: ${mixedResultName.first}",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF333333)
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Colors Palette Grid
        AppText(
            text = "Pick a Color:",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF0277BD),
            modifier = Modifier.padding(bottom = 12.dp)
        )

        val chunkedColors = colorsList.chunked(4)
        chunkedColors.forEach { rowColors ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                rowColors.forEach { c ->
                    val isSelected = selectedColor.name == c.name
                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .aspectRatio(1f)
                            .bouncyClickable {
                                selectedColor = c
                                // Toggle mixer choices
                                if (mixColor1 == c) mixColor2 = c else mixColor1 = c
                            },
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = c.color),
                        elevation = CardDefaults.cardElevation(defaultElevation = if (isSelected) 8.dp else 2.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(4.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            AppText(text = c.emoji, fontSize = 24.sp)
                            Spacer(modifier = Modifier.height(2.dp))
                            AppText(
                                text = c.name,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(10.dp))
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Play Mini Game Button
        Button(
            onClick = { navController.navigate("color_game") },
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp)
                .bouncyClickable { navController.navigate("color_game") },
            shape = RoundedCornerShape(28.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0288D1))
        ) {
            Icon(Icons.Default.SportsEsports, contentDescription = "Play", tint = Color.White)
            Spacer(modifier = Modifier.width(8.dp))
            AppText(
                "Play Color Balloon Game 🎈",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}

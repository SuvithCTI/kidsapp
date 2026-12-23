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
import com.example.kidsapp.ui.components.bouncyClickable

data class ShapeItem(
    val name: String,
    val icon: String,
    val sides: String,
    val color: Color,
    val realWorld: String
)

@Composable
fun ShapesLearnScreen(navController: NavController) {
    val shapesList = listOf(
        ShapeItem("Circle", "⭕", "0 Sides (Round & Smooth)", Color(0xFFE53935), "Clock 🕒, Coin 🪙, Donut 🍩"),
        ShapeItem("Square", "⬛", "4 Equal Sides", Color(0xFF1E88E5), "Gift Box 🎁, Window 🪟, Chessboard ♟️"),
        ShapeItem("Triangle", "🔺", "3 Sides & 3 Corners", Color(0xFF43A047), "Pizza Slice 🍕, Mountain ⛰️, Tent ⛺"),
        ShapeItem("Star", "⭐", "5 Points", Color(0xFFFDD835), "Night Star ✨, Starfish 🪸, Trophy 🏆"),
        ShapeItem("Heart", "❤️", "Curved & Pointed", Color(0xFFEC407A), "Love Card 💌, Balloon 🎈, Candy 🍬"),
        ShapeItem("Rectangle", "▭", "4 Sides (2 Long, 2 Short)", Color(0xFF8E24AA), "Door 🚪, Book 📖, Chocolate Bar 🍫"),
        ShapeItem("Oval", "🥚", "0 Sides (Elongated Circle)", Color(0xFFFB8C00), "Egg 🥚, Mirror 🪞, Watermelon 🍉"),
        ShapeItem("Diamond", "🔷", "4 Slanted Sides", Color(0xFF00ACC1), "Kite 🪁, Diamond Gem 💎, Playing Card 🎴")
    )

    var selectedShape by remember { mutableStateOf(shapesList.first()) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFF3E0))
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
                    tint = Color(0xFFEF6C00)
                )
            }

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "Shapes & Figures",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color(0xFFE65100)
                )
                Text(
                    text = "Tap a shape to explore!",
                    fontSize = 13.sp,
                    color = Color(0xFFF57C00)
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
                    Text("35", fontWeight = FontWeight.Bold, color = Color(0xFFE65100))
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Interactive Main Showcase Card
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
                        .background(selectedShape.color.copy(alpha = 0.15f), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = selectedShape.icon, fontSize = 64.sp)
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = selectedShape.name,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = selectedShape.color
                )

                Text(
                    text = selectedShape.sides,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFF666666)
                )

                Spacer(modifier = Modifier.height(16.dp))

                Divider(color = Color(0xFFEEEEEE), thickness = 1.dp)

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Real World Examples:",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFE65100)
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = selectedShape.realWorld,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFF333333),
                    textAlign = TextAlign.Center
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Section Title
        Text(
            text = "Select a Shape:",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFFE65100),
            modifier = Modifier.padding(bottom = 12.dp)
        )

        // Shape Grid
        val chunkedShapes = shapesList.chunked(2)
        chunkedShapes.forEach { rowShapes ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                rowShapes.forEach { shape ->
                    val isSelected = selectedShape.name == shape.name
                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .height(100.dp)
                            .bouncyClickable { selectedShape = shape },
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (isSelected) shape.color.copy(alpha = 0.2f) else Color.White
                        ),
                        elevation = CardDefaults.cardElevation(defaultElevation = if (isSelected) 6.dp else 2.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(text = shape.icon, fontSize = 40.sp)
                            Spacer(modifier = Modifier.width(12.dp))
                            Text(
                                text = shape.name,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isSelected) shape.color else Color(0xFF333333)
                            )
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(14.dp))
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Play Mini Game Button
        Button(
            onClick = { navController.navigate("shape_game") },
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp)
                .bouncyClickable { navController.navigate("shape_game") },
            shape = RoundedCornerShape(28.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF9800))
        ) {
            Icon(Icons.Default.SportsEsports, contentDescription = "Play", tint = Color.White)
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                "Play Shape Catch Game 🎮",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}

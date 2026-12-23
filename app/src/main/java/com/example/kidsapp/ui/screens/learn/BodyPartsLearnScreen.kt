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

data class BodyPartInfo(
    val name: String,
    val emoji: String,
    val functionText: String
)

@Composable
fun BodyPartsLearnScreen(navController: NavController) {
    val bodyPartsList = listOf(
        BodyPartInfo("Eyes", "👀", "Used for seeing the colorful world around us! 🌈"),
        BodyPartInfo("Nose", "👃", "Used for smelling delicious food & flowers! 🌸"),
        BodyPartInfo("Mouth", "👄", "Used for eating yummy food & smiling! 😊"),
        BodyPartInfo("Ear", "👂", "Used for listening to music & happy sounds! 🎵"),
        BodyPartInfo("Hand", "🖐️", "Used for holding, writing & waving hello! 👋"),
        BodyPartInfo("Foot", "🦶", "Used for walking, running & kicking balls! ⚽"),
        BodyPartInfo("Brain", "🧠", "Used for thinking, learning & creating! 💡"),
        BodyPartInfo("Tooth", "🦷", "Used for chewing healthy fruits & food! 🍎"),
        BodyPartInfo("Heart", "❤️", "Beats continuously to keep us healthy! 💓"),
        BodyPartInfo("Hair", "💇", "Protects our head & looks awesome! ✨")
    )

    var selectedPart by remember { mutableStateOf(bodyPartsList.first()) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFCE4EC))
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
                    tint = Color(0xFFC2185B)
                )
            }

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                AppText(
                    text = "My Body Parts 🖐️👁️",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color(0xFFC2185B)
                )
                AppText(
                    text = "Learn body parts & functions!",
                    fontSize = 13.sp,
                    color = Color(0xFFD81B60)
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
                    Icon(
                        Icons.Default.Star,
                        contentDescription = "Star",
                        tint = Color(0xFFE65100),
                        modifier = Modifier.size(16.dp)
                    )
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
                        .background(Color(0xFFFCE4EC), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    AppText(text = selectedPart.emoji, fontSize = 64.sp)
                }

                Spacer(modifier = Modifier.height(16.dp))

                AppText(
                    text = selectedPart.name,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color(0xFFC2185B)
                )

                Spacer(modifier = Modifier.height(12.dp))
                HorizontalDivider(color = Color(0xFFEEEEEE), thickness = 1.dp)
                Spacer(modifier = Modifier.height(12.dp))

                AppText(
                    text = "Function & Fun Fact:",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFC2185B)
                )
                Spacer(modifier = Modifier.height(4.dp))
                AppText(
                    text = selectedPart.functionText,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFF333333),
                    textAlign = TextAlign.Center
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Grid of Body Parts (3 per row)
        val chunkedParts = bodyPartsList.chunked(3)
        chunkedParts.forEach { rowParts ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                rowParts.forEach { part ->
                    val isSelected = selectedPart.name == part.name
                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .aspectRatio(1f)
                            .bouncyClickable { selectedPart = part },
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (isSelected) Color(0xFFF8BBD0) else Color.White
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
                            AppText(text = part.emoji, fontSize = 36.sp)
                            Spacer(modifier = Modifier.height(4.dp))
                            AppText(
                                text = part.name,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFFC2185B),
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Play Body Parts Quiz Game Button
        Button(
            onClick = { navController.navigate("body_parts_game") },
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp)
                .bouncyClickable { navController.navigate("body_parts_game") },
            shape = RoundedCornerShape(28.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD81B60))
        ) {
            Icon(Icons.Default.SportsEsports, contentDescription = "Play", tint = Color.White)
            Spacer(modifier = Modifier.width(8.dp))
            AppText(
                "Play Body Parts Quiz Game 🎯",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}

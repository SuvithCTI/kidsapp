package com.example.kidsapp.ui.screens.learn

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.PlayArrow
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

data class RhymeInfo(
    val title: String,
    val emoji: String,
    val lyrics: String
)

@Composable
fun RhymesScreen(navController: NavController) {
    val rhymesList = listOf(
        RhymeInfo(
            title = "Twinkle Twinkle Little Star",
            emoji = "🌟",
            lyrics = "Twinkle, twinkle, little star, ✨\nHow I wonder what you are! 🌌\nUp above the world so high, 🎈\nLike a diamond in the sky. 💎\n\nTwinkle, twinkle, little star, ✨\nHow I wonder what you are! ⭐"
        ),
        RhymeInfo(
            title = "Wheels on the Bus",
            emoji = "🚌",
            lyrics = "The wheels on the bus go round and round, 🚌\nRound and round, round and round. 🔄\nThe wheels on the bus go round and round, 🚌\nAll through the town! 🏙️\n\nThe wipers on the bus go swish, swish, swish! 🌧️"
        ),
        RhymeInfo(
            title = "Baa Baa Black Sheep",
            emoji = "🐑",
            lyrics = "Baa, baa, black sheep, have you any wool? 🐑\nYes, sir, yes, sir, three bags full! 🛍️\nOne for the master, and one for the dame, 🎩\nAnd one for the little boy who lives down the lane! 👦"
        ),
        RhymeInfo(
            title = "Baby Shark",
            emoji = "🦈",
            lyrics = "Baby shark, doo doo doo doo doo doo! 🦈\nBaby shark, doo doo doo doo doo doo! 🦈\nMommy shark, doo doo doo doo doo doo! 🌊\nDaddy shark, doo doo doo doo doo doo! 🦈"
        ),
        RhymeInfo(
            title = "Old MacDonald Had a Farm",
            emoji = "🚜",
            lyrics = "Old MacDonald had a farm, E-I-E-I-O! 🚜\nAnd on his farm he had a cow, E-I-E-I-O! 🐮\nWith a moo-moo here, and a moo-moo there! 🐄\nEverywhere a moo-moo! 🌾"
        )
    )

    var selectedRhyme by remember { mutableStateOf(rhymesList.first()) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFEDE7F6))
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
                    tint = Color(0xFF673AB7)
                )
            }

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                AppText(
                    text = "Rhymes & Songs 🎵",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color(0xFF673AB7)
                )
                AppText(
                    text = "Sing along & enjoy!",
                    fontSize = 13.sp,
                    color = Color(0xFF7E57C2)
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
                    AppText("30", fontWeight = FontWeight.Bold, color = Color(0xFFE65100))
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Lyrics Showcase Card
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
                        .size(90.dp)
                        .background(Color(0xFFEDE7F6), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    AppText(text = selectedRhyme.emoji, fontSize = 52.sp)
                }

                Spacer(modifier = Modifier.height(14.dp))

                AppText(
                    text = selectedRhyme.title,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color(0xFF512DA8),
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(12.dp))
                HorizontalDivider(color = Color(0xFFEEEEEE), thickness = 1.dp)
                Spacer(modifier = Modifier.height(12.dp))

                AppText(
                    text = selectedRhyme.lyrics,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFF333333),
                    textAlign = TextAlign.Center,
                    lineHeight = 24.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Rhymes Selection List
        AppText(
            text = "Select a Song:",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF512DA8),
            modifier = Modifier.padding(bottom = 12.dp)
        )

        rhymesList.forEach { rhyme ->
            val isSelected = selectedRhyme.title == rhyme.title
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(68.dp)
                    .bouncyClickable { selectedRhyme = rhyme },
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (isSelected) Color(0xFFD1C4E9) else Color.White
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = if (isSelected) 6.dp else 2.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        AppText(text = rhyme.emoji, fontSize = 32.sp)
                        Spacer(modifier = Modifier.width(14.dp))
                        AppText(
                            text = rhyme.title,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF512DA8)
                        )
                    }

                    Icon(
                        Icons.Default.PlayArrow,
                        contentDescription = "Play",
                        tint = Color(0xFF512DA8)
                    )
                }
            }
            Spacer(modifier = Modifier.height(10.dp))
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}

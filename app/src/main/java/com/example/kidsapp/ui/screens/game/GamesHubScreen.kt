package com.example.kidsapp.ui.screens.game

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
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.kidsapp.ui.components.AppText
import com.example.kidsapp.ui.components.bouncyClickable

data class GameInfo(
    val title: String,
    val subtitle: String,
    val emoji: String,
    val route: String,
    val gradientColors: List<Color>
)

@Composable
fun GamesHubScreen(navController: NavController) {
    val gamesList = listOf(
        GameInfo(
            title = "Memory Match",
            subtitle = "Flip & match emoji pairs!",
            emoji = "🧩",
            route = "memory_game",
            gradientColors = listOf(Color(0xFF64B5F6), Color(0xFF1E88E5))
        ),
        GameInfo(
            title = "Kids Piano",
            subtitle = "Play tunes & music notes!",
            emoji = "🎹",
            route = "piano_game",
            gradientColors = listOf(Color(0xFFBA68C8), Color(0xFF7B1FA2))
        ),
        GameInfo(
            title = "Math Addition",
            subtitle = "Solve fun math sums!",
            emoji = "➕",
            route = "math_game",
            gradientColors = listOf(Color(0xFFFFB74D), Color(0xFFF57C00))
        ),
        GameInfo(
            title = "Color Balloon Pop",
            subtitle = "Pop target colored balloons!",
            emoji = "🎈",
            route = "color_game",
            gradientColors = listOf(Color(0xFF81C784), Color(0xFF388E3C))
        ),
        GameInfo(
            title = "Shape Catcher",
            subtitle = "Catch matching falling shapes!",
            emoji = "⭕",
            route = "shape_game",
            gradientColors = listOf(Color(0xFFFF8A65), Color(0xFFE64A19))
        ),
        GameInfo(
            title = "Whack-an-Animal",
            subtitle = "Whack the hiding animals!",
            emoji = "🔨",
            route = "animal_game",
            gradientColors = listOf(Color(0xFFFFD54F), Color(0xFFFF8F00))
        )
    )

    val backgroundGradient = Brush.verticalGradient(
        colors = listOf(Color(0xFFE0F7FA), Color(0xFFB2EBF2), Color(0xFF80DEEA))
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundGradient)
            .statusBarsPadding()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Spacer(modifier = Modifier.height(8.dp))

        // Top Header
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
                    tint = Color(0xFF00838F)
                )
            }

            Column(
                modifier = Modifier.weight(1f),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                AppText(
                    text = "Fun Games Arcade 🎮",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color(0xFF006064),
                    textAlign = TextAlign.Center,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                AppText(
                    text = "Play games & win stars!",
                    fontSize = 13.sp,
                    color = Color(0xFF00838F),
                    textAlign = TextAlign.Center,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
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
                    AppText("50", fontWeight = FontWeight.Bold, color = Color(0xFFE65100))
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Games Grid (2 columns)
        val chunkedGames = gamesList.chunked(2)
        chunkedGames.forEach { rowGames ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                rowGames.forEach { game ->
                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .height(185.dp)
                            .bouncyClickable { navController.navigate(game.route) },
                        shape = RoundedCornerShape(24.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(Brush.linearGradient(game.gradientColors))
                                .padding(12.dp)
                        ) {
                            Column(
                                modifier = Modifier.fillMaxSize(),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.SpaceBetween
                            ) {
                                AppText(text = game.emoji, fontSize = 44.sp)

                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    AppText(
                                        text = game.title,
                                        fontSize = 15.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = Color.White,
                                        textAlign = TextAlign.Center,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Spacer(modifier = Modifier.height(2.dp))
                                    AppText(
                                        text = game.subtitle,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Medium,
                                        color = Color.White.copy(alpha = 0.9f),
                                        textAlign = TextAlign.Center,
                                        maxLines = 2,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }

                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier
                                        .background(Color.White.copy(alpha = 0.25f), RoundedCornerShape(12.dp))
                                        .padding(horizontal = 12.dp, vertical = 6.dp)
                                ) {
                                    Icon(
                                        Icons.Default.PlayArrow,
                                        contentDescription = "Play",
                                        tint = Color.White,
                                        modifier = Modifier.size(14.dp)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    AppText(
                                        text = "PLAY",
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.White
                                    )
                                }
                            }
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(14.dp))
        }

        Spacer(modifier = Modifier.height(20.dp))
    }
}

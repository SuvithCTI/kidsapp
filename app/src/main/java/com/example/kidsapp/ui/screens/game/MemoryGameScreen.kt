package com.example.kidsapp.ui.screens.game

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Star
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
import com.example.kidsapp.ui.components.bouncyClickable
import kotlinx.coroutines.delay

data class MemoryCard(
    val id: Int,
    val emoji: String,
    var isFlipped: Boolean = false,
    var isMatched: Boolean = false
)

@Composable
fun MemoryGameScreen(navController: NavController) {
    val emojis = listOf("🍎", "🐶", "🚗", "🌟", "🎈", "🚀")

    val cards = remember {
        mutableStateListOf<MemoryCard>().apply {
            val list = (emojis + emojis).shuffled()
            list.forEachIndexed { index, emoji ->
                add(MemoryCard(id = index, emoji = emoji))
            }
        }
    }

    var firstFlippedIndex by remember { mutableStateOf<Int?>(null) }
    var score by remember { mutableIntStateOf(0) }
    var isProcessing by remember { mutableStateOf(false) }

    fun resetGame() {
        cards.clear()
        val list = (emojis + emojis).shuffled()
        list.forEachIndexed { index, emoji ->
            cards.add(MemoryCard(id = index, emoji = emoji))
        }
        firstFlippedIndex = null
        score = 0
        isProcessing = false
    }

    LaunchedEffect(firstFlippedIndex) {
        // Handled in click callback for instant response
    }

    val isWon = cards.all { it.isMatched }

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

            Column(
                modifier = Modifier.weight(1f),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                AppText(
                    text = "Memory Match 🧩",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color(0xFF2E7D32),
                    textAlign = TextAlign.Center,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                AppText(
                    text = "Find matching pairs!",
                    fontSize = 13.sp,
                    color = Color(0xFF388E3C),
                    textAlign = TextAlign.Center,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            IconButton(
                onClick = { resetGame() },
                modifier = Modifier
                    .background(Color.White, CircleShape)
                    .bouncyClickable { resetGame() }
            ) {
                Icon(Icons.Default.Refresh, contentDescription = "Restart", tint = Color(0xFF2E7D32))
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Score Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Star, contentDescription = "Star", tint = Color(0xFFFFB300), modifier = Modifier.size(28.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    AppText("Score Points:", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color(0xFF2E7D32))
                }
                AppText("$score ⭐", fontSize = 22.sp, fontWeight = FontWeight.ExtraBold, color = Color(0xFFE65100))
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        if (isWon) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(28.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF9C4)),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
            ) {
                Column(
                    modifier = Modifier.padding(24.dp).fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    AppText("🎉 YOU WON! 🎉", fontSize = 28.sp, fontWeight = FontWeight.ExtraBold, color = Color(0xFFE65100))
                    Spacer(modifier = Modifier.height(8.dp))
                    AppText("You matched all the memory cards!", fontSize = 16.sp, color = Color(0xFF333333))
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(
                        onClick = { resetGame() },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4CAF50)),
                        shape = RoundedCornerShape(20.dp)
                    ) {
                        AppText("Play Again 🔄", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    }
                }
            }
            Spacer(modifier = Modifier.height(20.dp))
        }

        // 3x4 Cards Grid
        val chunkedCards = cards.chunked(3)
        chunkedCards.forEach { rowCards ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                rowCards.forEach { card ->
                    val isRevealed = card.isFlipped || card.isMatched
                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .aspectRatio(1f)
                            .bouncyClickable {
                                if (!isProcessing && !isRevealed) {
                                    val currentFirst = firstFlippedIndex
                                    if (currentFirst == null) {
                                        card.isFlipped = true
                                        firstFlippedIndex = card.id
                                    } else if (currentFirst != card.id) {
                                        card.isFlipped = true
                                        isProcessing = true
                                        val firstCard = cards.find { it.id == currentFirst }
                                        if (firstCard != null && firstCard.emoji == card.emoji) {
                                            firstCard.isMatched = true
                                            card.isMatched = true
                                            score += 20
                                            firstFlippedIndex = null
                                            isProcessing = false
                                        } else {
                                            // Flip back after brief delay
                                            cards.find { it.id == currentFirst }?.let { fc ->
                                                fc.isFlipped = false
                                            }
                                            card.isFlipped = false
                                            firstFlippedIndex = null
                                            isProcessing = false
                                        }
                                    }
                                }
                            },
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = when {
                                card.isMatched -> Color(0xFFC8E6C9)
                                card.isFlipped -> Color(0xFFFFF9C4)
                                else -> Color(0xFF81C784)
                            }
                        ),
                        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
                    ) {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            if (isRevealed) {
                                AppText(text = card.emoji, fontSize = 44.sp)
                            } else {
                                AppText(text = "❓", fontSize = 36.sp)
                            }
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}

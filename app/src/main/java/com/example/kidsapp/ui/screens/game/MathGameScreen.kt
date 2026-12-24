package com.example.kidsapp.ui.screens.game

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
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.kidsapp.ui.components.AppText
import com.example.kidsapp.ui.components.bouncyClickable
import kotlin.random.Random

data class MathQuestion(
    val num1: Int,
    val num2: Int,
    val answer: Int,
    val options: List<Int>
)

@Composable
fun MathGameScreen(navController: NavController) {
    fun generateQuestion(): MathQuestion {
        val a = Random.nextInt(1, 9)
        val b = Random.nextInt(1, 9)
        val ans = a + b
        val wrong1 = (ans + Random.nextInt(1, 3))
        val wrong2 = maxOf(1, ans - Random.nextInt(1, 3))
        val wrong3 = ans + 4
        val opts = listOf(ans, wrong1, wrong2, wrong3).distinct().shuffled().take(4)
        return MathQuestion(a, b, ans, opts)
    }

    var question by remember { mutableStateOf(generateQuestion()) }
    var score by remember { mutableIntStateOf(0) }
    var feedback by remember { mutableStateOf<String?>(null) }

    fun checkAnswer(chosen: Int) {
        if (chosen == question.answer) {
            score += 10
            feedback = "Correct! ⭐ +10"
            question = generateQuestion()
        } else {
            score = maxOf(0, score - 5)
            feedback = "Try again! 💪"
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

            Column(
                modifier = Modifier.weight(1f),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                AppText(
                    text = "Math Numbers ➕🔢",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color(0xFF0277BD),
                    textAlign = TextAlign.Center,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                AppText(
                    text = "Solve simple addition!",
                    fontSize = 13.sp,
                    color = Color(0xFF039BE5),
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
                    AppText("$score", fontWeight = FontWeight.Bold, color = Color(0xFFE65100))
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Question Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(28.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(
                modifier = Modifier
                    .padding(28.dp)
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                AppText("What is the sum?", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color(0xFF666666))
                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    AppText("${question.num1} + ${question.num2} = ?", fontSize = 48.sp, fontWeight = FontWeight.Black, color = Color(0xFF0277BD))
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Options Grid 2x2
                val chunkedOpts = question.options.chunked(2)
                chunkedOpts.forEach { rowOpts ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        rowOpts.forEach { opt ->
                            Button(
                                onClick = { checkAnswer(opt) },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(64.dp)
                                    .bouncyClickable { checkAnswer(opt) },
                                shape = RoundedCornerShape(20.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0288D1))
                            ) {
                                AppText(opt.toString(), fontSize = 26.sp, fontWeight = FontWeight.ExtraBold, color = Color.White)
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(14.dp))
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        feedback?.let { msg ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (msg.contains("Correct")) Color(0xFFC8E6C9) else Color(0xFFFFCDD2)
                )
            ) {
                AppText(
                    text = msg,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (msg.contains("Correct")) Color(0xFF2E7D32) else Color(0xFFC62828),
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}

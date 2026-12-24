package com.example.kidsapp.ui.screens.quiz

import androidx.compose.foundation.background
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.kidsapp.ui.components.AppText

data class QuizQuestion(
    val title: String,
    val emoji: String,
    val options: List<String>,
    val correctAnswer: String
)

@Composable
fun QuizScreen(navController: NavController) {
    val questions = remember {
        listOf(
            QuizQuestion("What is this?", "🍎", listOf("Apple", "Banana", "Orange", "Grapes"), "Apple"),
            QuizQuestion("What animal is this?", "🐶", listOf("Dog", "Cat", "Lion", "Elephant"), "Dog"),
            QuizQuestion("What color is this?", "❤️", listOf("Red", "Blue", "Green", "Yellow"), "Red"),
            QuizQuestion("What shape is this?", "⭐", listOf("Star", "Circle", "Square", "Triangle"), "Star"),
            QuizQuestion("How many dots?", "🔴🔴🔴", listOf("3", "5", "2", "4"), "3"),
            QuizQuestion("What fruit is this?", "🍌", listOf("Banana", "Apple", "Mango", "Strawberry"), "Banana"),
            QuizQuestion("Which animal says Meow?", "🐱", listOf("Cat", "Dog", "Cow", "Duck"), "Cat"),
            QuizQuestion("What color is the sun?", "☀️", listOf("Yellow", "Purple", "Black", "Pink"), "Yellow"),
            QuizQuestion("What shape is a ball?", "⚽", listOf("Circle", "Square", "Triangle", "Star"), "Circle"),
            QuizQuestion("What animal gives milk?", "🐮", listOf("Cow", "Pig", "Sheep", "Horse"), "Cow")
        )
    }

    var currentQuestionIndex by remember { mutableIntStateOf(0) }
    var selectedOption by remember { mutableStateOf<String?>(null) }
    var score by remember { mutableIntStateOf(0) }
    var showResultDialog by remember { mutableStateOf(false) }

    val currentQuestion = questions[currentQuestionIndex]

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFF3E0)) // Soft orange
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
                modifier = Modifier.background(Color.White, CircleShape)
            ) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color(0xFFEF6C00))
            }
            
            AppText(
                "Question ${currentQuestionIndex + 1} / ${questions.size}",
                fontSize = 18.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color(0xFFEF6C00),
                modifier = Modifier.weight(1f),
                textAlign = TextAlign.Center,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            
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
                    AppText("$score", fontWeight = FontWeight.Bold, color = Color(0xFFE65100))
                }
            }
        }
        
        Spacer(modifier = Modifier.height(20.dp))
        
        // Main Question Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(32.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                AppText(currentQuestion.title, fontSize = 26.sp, fontWeight = FontWeight.Bold, color = Color(0xFF424242))
                Spacer(modifier = Modifier.height(16.dp))
                AppText(currentQuestion.emoji, fontSize = 90.sp)
                Spacer(modifier = Modifier.height(20.dp))
                
                // 2x2 Options Grid
                val chunkedOptions = currentQuestion.options.chunked(2)
                chunkedOptions.forEach { rowOptions ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        rowOptions.forEach { option ->
                            val isCorrect = option == currentQuestion.correctAnswer
                            val isSelected = selectedOption == option

                            val btnColor = when {
                                selectedOption == null -> Color(0xFFF0F0F0)
                                isSelected && isCorrect -> Color(0xFF81C784)
                                isSelected && !isCorrect -> Color(0xFFE57373)
                                isCorrect -> Color(0xFFAED581) // Show correct answer if wrong selected
                                else -> Color(0xFFEEEEEE)
                            }

                            val contentColor = when {
                                selectedOption != null && (isSelected || isCorrect) -> Color.White
                                else -> Color(0xFF424242)
                            }

                            Surface(
                                onClick = {
                                    if (selectedOption == null) {
                                        selectedOption = option
                                        if (isCorrect) score += 10
                                    }
                                },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(64.dp),
                                shape = RoundedCornerShape(20.dp),
                                color = btnColor
                            ) {
                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier = Modifier.fillMaxSize()
                                ) {
                                    AppText(
                                        option,
                                        fontSize = 18.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = contentColor,
                                        textAlign = TextAlign.Center
                                    )
                                }
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Fixed height Feedback Slot inside card (prevents layout jumping/pushing outside elements)
                val feedbackText = when {
                    selectedOption == null -> "Tap an option above!"
                    selectedOption == currentQuestion.correctAnswer -> "Correct! Great Job! ⭐ +10"
                    else -> "Oops! Correct answer is ${currentQuestion.correctAnswer} 💪"
                }
                val feedbackBg = when {
                    selectedOption == null -> Color(0xFFF8F8F8)
                    selectedOption == currentQuestion.correctAnswer -> Color(0xFFE8F5E9)
                    else -> Color(0xFFFFEBEE)
                }
                val feedbackColor = when {
                    selectedOption == null -> Color(0xFF757575)
                    selectedOption == currentQuestion.correctAnswer -> Color(0xFF2E7D32)
                    else -> Color(0xFFC62828)
                }

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .background(feedbackBg, RoundedCornerShape(16.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    AppText(
                        text = feedbackText,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = feedbackColor,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
        
        Spacer(modifier = Modifier.height(20.dp))

        // Next Question / Finish Button
        val isLastQuestion = currentQuestionIndex == questions.size - 1
        Button(
            onClick = {
                if (selectedOption == null) return@Button
                if (isLastQuestion) {
                    showResultDialog = true
                } else {
                    currentQuestionIndex++
                    selectedOption = null
                }
            },
            enabled = selectedOption != null,
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp),
            shape = RoundedCornerShape(28.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFAB47BC),
                disabledContainerColor = Color(0xFFCE93D8)
            )
        ) {
            AppText(
                if (isLastQuestion) "Finish Quiz 🎉" else "Next Question ➔",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }
        
        Spacer(modifier = Modifier.height(24.dp))
    }

    // Completion / Score Dialog
    if (showResultDialog) {
        AlertDialog(
            onDismissRequest = { },
            title = {
                AppText("Quiz Completed! 🏆", fontSize = 24.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
            },
            text = {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    AppText("🌟 Star Score 🌟", fontSize = 18.sp, color = Color(0xFFEF6C00))
                    Spacer(modifier = Modifier.height(8.dp))
                    AppText("$score / 100", fontSize = 36.sp, fontWeight = FontWeight.ExtraBold, color = Color(0xFF4CAF50))
                    Spacer(modifier = Modifier.height(8.dp))
                    AppText(
                        if (score >= 80) "Awesome Job! You're a Genius! 🎓"
                        else if (score >= 50) "Great Effort! Keep Learning! 👍"
                        else "Good Try! Practice Makes Perfect! 💪",
                        textAlign = TextAlign.Center,
                        fontSize = 15.sp
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        currentQuestionIndex = 0
                        score = 0
                        selectedOption = null
                        showResultDialog = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4CAF50))
                ) {
                    Icon(Icons.Default.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    AppText("Play Again", color = Color.White, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                OutlinedButton(
                    onClick = {
                        showResultDialog = false
                        navController.popBackStack()
                    }
                ) {
                    AppText("Home", fontWeight = FontWeight.Bold)
                }
            }
        )
    }
}


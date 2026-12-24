package com.example.kidsapp.ui.screens.stories

import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.kidsapp.UserProfile
import com.example.kidsapp.ui.components.AppText
import com.example.kidsapp.ui.components.bouncyClickable
import com.example.kidsapp.utils.LocalTranslator

data class StoryItem(
    val id: String,
    val title: String,
    val emoji: String,
    val readTime: String,
    val moral: String,
    val themeColor: Color,
    val gradientColors: List<Color>,
    val paragraphs: List<String>,
    val quizQuestion: String,
    val quizOptions: List<String>,
    val correctOptionIndex: Int
)

val sampleStories = listOf(
    StoryItem(
        id = "story1",
        title = "The Tortoise and the Hare",
        emoji = "🐢🐇",
        readTime = "2 min read",
        moral = "Slow and steady wins the race.",
        themeColor = Color(0xFF00897B),
        gradientColors = listOf(Color(0xFF26A69A), Color(0xFF00695C)),
        paragraphs = listOf(
            "1. Once upon a time, a fast and proud Hare made fun of a slow Tortoise for walking so slowly.",
            "2. \"Shall we race?\" asked the Tortoise. The Hare laughed out loud, \"A race against me? That is easy!\" and agreed.",
            "3. The race started! The Hare zoomed ahead quickly and was so far ahead that he decided to take a nap under a shady tree.",
            "4. While the Hare slept soundly, the slow Tortoise kept walking step by step without stopping.",
            "5. The Hare woke up and ran as fast as he could to the finish line, but the Tortoise was already there, cheering happily!"
        ),
        quizQuestion = "Why did the Tortoise win the race?",
        quizOptions = listOf("He took a nap", "He kept moving slowly without stopping", "He cheated"),
        correctOptionIndex = 1
    ),
    StoryItem(
        id = "story2",
        title = "The Boy Who Cried Wolf",
        emoji = "👦🐺",
        readTime = "3 min read",
        moral = "Honesty is the best policy. Always tell the truth.",
        themeColor = Color(0xFFE65100),
        gradientColors = listOf(Color(0xFFFF9800), Color(0xFFEF6C00)),
        paragraphs = listOf(
            "1. A young shepherd boy watched over a flock of sheep on a hill near a quiet village.",
            "2. One day, he got bored and shouted loudly, \"Wolf! Wolf! A wolf is chasing the sheep!\" The villagers ran up to help, but there was no wolf. The boy laughed.",
            "3. A few days later, he played the same trick again! The villagers ran up, got angry, and warned him to stop lying.",
            "4. Soon after, a real fierce wolf actually came out of the woods and attacked the sheep! The boy cried for help, \"Wolf! Wolf! Please help!\"",
            "5. But this time, nobody came because they thought he was lying again. From that day on, the boy promised to always tell the truth."
        ),
        quizQuestion = "What is the lesson of this story?",
        quizOptions = listOf("Always tell the truth", "Shout loud for fun", "Play with wolves"),
        correctOptionIndex = 0
    ),
    StoryItem(
        id = "story3",
        title = "The Thirsty Crow",
        emoji = "🐦‍⬛🏺",
        readTime = "2 min read",
        moral = "Where there is a will, there is a way.",
        themeColor = Color(0xFF3F51B5),
        gradientColors = listOf(Color(0xFF5C6BC0), Color(0xFF283593)),
        paragraphs = listOf(
            "1. On a hot summer day, a very thirsty crow flew all around looking for water to drink.",
            "2. At last, he found a big pitcher in a garden. He flew down, but the water level was very low at the bottom, and his beak could not reach it!",
            "3. The clever crow looked around and saw small pebbles on the ground. He had a great idea!",
            "4. He picked up the pebbles one by one with his beak and dropped them into the pitcher.",
            "5. With each pebble, the water level rose higher and higher until the crow could drink easily. He drank his fill and flew away happily!"
        ),
        quizQuestion = "How did the crow raise the water level?",
        quizOptions = listOf("He broke the pitcher", "He dropped pebbles into the pitcher", "He called for rain"),
        correctOptionIndex = 1
    )
)

@Composable
fun StoriesScreen(navController: NavController) {
    val context = LocalContext.current
    var selectedStoryIndex by remember { mutableStateOf(0) }
    val selectedStory = sampleStories[selectedStoryIndex]
    val currentLanguage = UserProfile.language.value

    // TTS Setup
    var tts by remember { mutableStateOf<TextToSpeech?>(null) }
    var isSpeaking by remember { mutableStateOf(false) }
    var currentParagraphIndex by remember { mutableStateOf(-1) }
    var selectedQuizAnswer by remember { mutableStateOf<Int?>(null) }

    DisposableEffect(context, currentLanguage) {
        var textToSpeech: TextToSpeech? = null
        textToSpeech = TextToSpeech(context) { status ->
            if (status == TextToSpeech.SUCCESS) {
                textToSpeech?.language = LocalTranslator.getLocale(currentLanguage)
                textToSpeech?.setSpeechRate(0.85f)
                tts = textToSpeech
            }
        }

        onDispose {
            textToSpeech?.stop()
            textToSpeech?.shutdown()
        }
    }

    // TTS Utterance Progress Listener
    LaunchedEffect(tts) {
        tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
            override fun onStart(utteranceId: String?) {
                isSpeaking = true
                val index = utteranceId?.toIntOrNull()
                if (index != null) {
                    currentParagraphIndex = index
                }
            }

            override fun onDone(utteranceId: String?) {
                val index = utteranceId?.toIntOrNull()
                if (index == selectedStory.paragraphs.size - 1) {
                    isSpeaking = false
                    currentParagraphIndex = -1
                }
            }

            @Deprecated("Deprecated in Java")
            override fun onError(utteranceId: String?) {
                isSpeaking = false
                currentParagraphIndex = -1
            }
        })
    }

    val playAllParagraphs = {
        tts?.stop()
        selectedStory.paragraphs.forEachIndexed { index, paragraph ->
            val translatedParagraph = LocalTranslator.translate(paragraph, currentLanguage)
            val cleanText = LocalTranslator.cleanTextForSpeech(translatedParagraph.replace(Regex("^\\d+\\.\\s*"), ""))
            tts?.speak(cleanText, TextToSpeech.QUEUE_ADD, null, index.toString())
        }
    }

    val stopSpeaking = {
        tts?.stop()
        isSpeaking = false
        currentParagraphIndex = -1
    }

    val playSingleParagraph = { paragraph: String, index: Int ->
        tts?.stop()
        currentParagraphIndex = index
        val translatedParagraph = LocalTranslator.translate(paragraph, currentLanguage)
        val cleanText = LocalTranslator.cleanTextForSpeech(translatedParagraph.replace(Regex("^\\d+\\.\\s*"), ""))
        tts?.speak(cleanText, TextToSpeech.QUEUE_FLUSH, null, index.toString())
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFF8E1))
            .statusBarsPadding()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        // Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = {
                    stopSpeaking()
                    navController.popBackStack()
                },
                modifier = Modifier
                    .background(Color.White, CircleShape)
                    .bouncyClickable {
                        stopSpeaking()
                        navController.popBackStack()
                    }
            ) {
                Icon(
                    Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                    tint = selectedStory.themeColor
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                AppText(
                    text = "Stories & Tales 📚",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = selectedStory.themeColor
                )
                AppText(
                    text = "Read, Listen & Learn Morals!",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color.Gray
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Story Selector Tabs
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            sampleStories.forEachIndexed { index, story ->
                val isSelected = index == selectedStoryIndex
                Card(
                    modifier = Modifier
                        .weight(1f)
                        .height(85.dp)
                        .bouncyClickable {
                            stopSpeaking()
                            selectedStoryIndex = index
                            selectedQuizAnswer = null
                        },
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (isSelected) story.themeColor else Color.White
                    ),
                    elevation = CardDefaults.cardElevation(defaultElevation = if (isSelected) 6.dp else 2.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(6.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        AppText(text = story.emoji, fontSize = 28.sp)
                        Spacer(modifier = Modifier.height(2.dp))
                        AppText(
                            text = story.title,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (isSelected) Color.White else Color.DarkGray,
                            textAlign = TextAlign.Center,
                            maxLines = 2
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Active Story Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(28.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxWidth()
            ) {
                // Banner
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(140.dp)
                        .background(
                            Brush.horizontalGradient(selectedStory.gradientColors),
                            shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        AppText(text = selectedStory.emoji, fontSize = 52.sp)
                        Spacer(modifier = Modifier.height(4.dp))
                        AppText(
                            text = selectedStory.title,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White,
                            textAlign = TextAlign.Center
                        )
                        AppText(
                            text = "⏱️ ${selectedStory.readTime}",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color.White.copy(alpha = 0.9f)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Play / Read Controls
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Button(
                        onClick = {
                            if (isSpeaking) {
                                stopSpeaking()
                            } else {
                                playAllParagraphs()
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = selectedStory.themeColor),
                        shape = RoundedCornerShape(50),
                        contentPadding = PaddingValues(horizontal = 24.dp, vertical = 12.dp)
                    ) {
                        Icon(
                            imageVector = if (isSpeaking) Icons.Default.Pause else Icons.Default.PlayArrow,
                            contentDescription = if (isSpeaking) "Pause" else "Listen",
                            tint = Color.White,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        AppText(
                            text = if (isSpeaking) "Pause Story" else "Listen to Story 🎧",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }

                    if (isSpeaking) {
                        Spacer(modifier = Modifier.width(12.dp))
                        IconButton(
                            onClick = { stopSpeaking() },
                            modifier = Modifier
                                .size(48.dp)
                                .background(Color(0xFFFFEBEE), CircleShape)
                        ) {
                            Icon(
                                Icons.Default.Stop,
                                contentDescription = "Stop",
                                tint = Color(0xFFD32F2F)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Moral Banner
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = selectedStory.themeColor.copy(alpha = 0.1f)
                    )
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Default.AutoAwesome,
                            contentDescription = "Moral",
                            tint = selectedStory.themeColor,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            AppText(
                                text = "Moral of the Story:",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = selectedStory.themeColor
                            )
                            AppText(
                                text = selectedStory.moral,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color(0xFF263238)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                HorizontalDivider(color = Color(0xFFEEEEEE))

                // Paragraphs
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp)
                ) {
                    AppText(
                        text = "📖 Story Text",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Gray,
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    selectedStory.paragraphs.forEachIndexed { index, paragraph ->
                        val isCurrentParagraph = index == currentParagraphIndex
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 6.dp)
                                .bouncyClickable { playSingleParagraph(paragraph, index) },
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = if (isCurrentParagraph) selectedStory.themeColor.copy(alpha = 0.12f)
                                else Color(0xFFFAFAFA)
                            ),
                            border = if (isCurrentParagraph) BorderStroke(2.dp, selectedStory.themeColor) else null
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                verticalAlignment = Alignment.Top
                            ) {
                                if (isCurrentParagraph) {
                                    Icon(
                                        Icons.AutoMirrored.Filled.VolumeUp,
                                        contentDescription = "Speaking",
                                        tint = selectedStory.themeColor,
                                        modifier = Modifier.size(20.dp)
                                    )
                                    Spacer(modifier = Modifier.width(10.dp))
                                }
                                AppText(
                                    text = paragraph,
                                    fontSize = 15.sp,
                                    fontWeight = if (isCurrentParagraph) FontWeight.Bold else FontWeight.Normal,
                                    color = Color(0xFF263238),
                                    lineHeight = 22.sp
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    HorizontalDivider(color = Color(0xFFEEEEEE))

                    Spacer(modifier = Modifier.height(16.dp))

                    // Mini Quiz
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF3E0))
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {
                            AppText(
                                text = "⭐ Quick Story Check",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color(0xFFE65100)
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            AppText(
                                text = selectedStory.quizQuestion,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF37474F)
                            )

                            Spacer(modifier = Modifier.height(12.dp))

                            selectedStory.quizOptions.forEachIndexed { optIndex, optionText ->
                                val isSelected = selectedQuizAnswer == optIndex
                                val isCorrect = optIndex == selectedStory.correctOptionIndex

                                Button(
                                    onClick = { selectedQuizAnswer = optIndex },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 4.dp),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = when {
                                            isSelected && isCorrect -> Color(0xFF4CAF50)
                                            isSelected && !isCorrect -> Color(0xFFE53935)
                                            else -> Color.White
                                        }
                                    ),
                                    shape = RoundedCornerShape(12.dp),
                                    elevation = ButtonDefaults.buttonElevation(defaultElevation = 2.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.Start,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        AppText(
                                            text = optionText,
                                            fontSize = 13.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = if (isSelected) Color.White else Color(0xFF263238)
                                        )
                                        if (isSelected && isCorrect) {
                                            Spacer(modifier = Modifier.weight(1f))
                                            Icon(
                                                Icons.Default.CheckCircle,
                                                contentDescription = "Correct",
                                                tint = Color.White
                                            )
                                        }
                                    }
                                }
                            }

                            if (selectedQuizAnswer != null) {
                                Spacer(modifier = Modifier.height(8.dp))
                                val isCorrect = selectedQuizAnswer == selectedStory.correctOptionIndex
                                AppText(
                                    text = if (isCorrect) "🎉 Spot on! Great listening!" else "❌ Oops! Try again!",
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isCorrect) Color(0xFF2E7D32) else Color(0xFFC62828),
                                    textAlign = TextAlign.Center,
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))
    }
}

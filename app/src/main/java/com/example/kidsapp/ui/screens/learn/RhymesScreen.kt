package com.example.kidsapp.ui.screens.learn

import android.speech.tts.TextToSpeech
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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

data class RhymeInfo(
    val title: String,
    val emoji: String,
    val lyrics: String
)

@Composable
fun RhymesScreen(navController: NavController) {
    val context = LocalContext.current
    var tts by remember { mutableStateOf<TextToSpeech?>(null) }
    var isPlaying by remember { mutableStateOf(false) }
    val currentLanguage = UserProfile.language.value

    // Initialize TextToSpeech engine for song audio playback
    DisposableEffect(context, currentLanguage) {
        var textToSpeech: TextToSpeech? = null
        textToSpeech = TextToSpeech(context) { status ->
            if (status == TextToSpeech.SUCCESS) {
                textToSpeech?.language = LocalTranslator.getLocale(currentLanguage)
                tts = textToSpeech
            }
        }
        onDispose {
            textToSpeech?.stop()
            textToSpeech?.shutdown()
        }
    }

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

    fun playSongAudio(lyrics: String) {
        tts?.let { player ->
            if (player.isSpeaking && isPlaying) {
                player.stop()
                isPlaying = false
            } else {
                val translatedLyrics = LocalTranslator.translate(lyrics, currentLanguage)
                val cleanLyrics = LocalTranslator.cleanTextForSpeech(translatedLyrics)
                player.speak(cleanLyrics, TextToSpeech.QUEUE_FLUSH, null, "rhyme_audio")
                isPlaying = true
            }
        }
    }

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
                onClick = {
                    tts?.stop()
                    navController.popBackStack()
                },
                modifier = Modifier
                    .background(Color.White, CircleShape)
                    .bouncyClickable {
                        tts?.stop()
                        navController.popBackStack()
                    }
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
                    text = "Sing along & play audio!",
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

        // Lyrics & Audio Player Card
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

                Spacer(modifier = Modifier.height(14.dp))

                // Play Audio Button
                Button(
                    onClick = { playSongAudio(selectedRhyme.lyrics) },
                    modifier = Modifier
                        .height(52.dp)
                        .bouncyClickable { playSongAudio(selectedRhyme.lyrics) },
                    shape = RoundedCornerShape(26.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF673AB7))
                ) {
                    Icon(
                        imageVector = if (isPlaying && tts?.isSpeaking == true) Icons.Default.Pause else Icons.Default.PlayArrow,
                        contentDescription = "Play Audio",
                        tint = Color.White
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    AppText(
                        text = if (isPlaying && tts?.isSpeaking == true) "Pause Audio ⏸️" else "Play Song Audio 🎵",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))
                HorizontalDivider(color = Color(0xFFEEEEEE), thickness = 1.dp)
                Spacer(modifier = Modifier.height(14.dp))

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
            text = "Select a Song to Sing:",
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
                    .bouncyClickable {
                        selectedRhyme = rhyme
                        playSongAudio(rhyme.lyrics)
                    },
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
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        AppText(text = rhyme.emoji, fontSize = 30.sp)
                        Spacer(modifier = Modifier.width(14.dp))
                        AppText(
                            text = rhyme.title,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF512DA8),
                            maxLines = 1
                        )
                    }

                    IconButton(
                        onClick = {
                            selectedRhyme = rhyme
                            playSongAudio(rhyme.lyrics)
                        }
                    ) {
                        Icon(
                            imageVector = if (isSelected && isPlaying && tts?.isSpeaking == true) Icons.Default.Pause else Icons.Default.PlayArrow,
                            contentDescription = "Play",
                            tint = Color(0xFF512DA8)
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(10.dp))
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}

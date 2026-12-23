package com.example.kidsapp.ui.screens.sing

import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.kidsapp.ui.components.AppText
import com.example.kidsapp.ui.components.bouncyClickable
import java.util.Locale

data class SongItem(
    val id: String,
    val title: String,
    val emoji: String,
    val category: String,
    val themeColor: Color,
    val gradientColors: List<Color>,
    val soundEffects: List<String>,
    val lyrics: List<String>
)

val sampleSongs = listOf(
    SongItem(
        id = "song1",
        title = "Twinkle Twinkle Little Star",
        emoji = "⭐",
        category = "Lullaby & Nursery Rhyme",
        themeColor = Color(0xFF673AB7),
        gradientColors = listOf(Color(0xFF3F51B5), Color(0xFF7E57C2)),
        soundEffects = listOf("Sparkle ✨", "Night 🌙", "Shine 🌟", "Clap 👏"),
        lyrics = listOf(
            "Twinkle, twinkle, little star,",
            "How I wonder what you are!",
            "Up above the world so high,",
            "Like a diamond in the sky.",
            "Twinkle, twinkle, little star,",
            "How I wonder what you are!"
        )
    ),
    SongItem(
        id = "song2",
        title = "The Wheels on the Bus",
        emoji = "🚌",
        category = "Fun & Action Song",
        themeColor = Color(0xFFFFA000),
        gradientColors = listOf(Color(0xFFFFB300), Color(0xFFFF8F00)),
        soundEffects = listOf("Honk! 🎺", "Swish! 🧹", "Beep! 🔔", "Cheer 🎉"),
        lyrics = listOf(
            "The wheels on the bus go round and round,",
            "Round and round, round and round.",
            "The wheels on the bus go round and round,",
            "All through the town!",
            "The wipers on the bus go swish, swish, swish,",
            "Swish, swish, swish, swish, swish, swish.",
            "The wipers on the bus go swish, swish, swish,",
            "All through the town!",
            "The horn on the bus goes beep, beep, beep,",
            "All through the town!"
        )
    ),
    SongItem(
        id = "song3",
        title = "Old MacDonald Had a Farm",
        emoji = "🚜",
        category = "Animal & Rhyme Song",
        themeColor = Color(0xFF388E3C),
        gradientColors = listOf(Color(0xFF4CAF50), Color(0xFF2E7D32)),
        soundEffects = listOf("Moo! 🐮", "Quack! 🦆", "Oink! 🐷", "Baa! 🐑"),
        lyrics = listOf(
            "Old MacDonald had a farm, E-I-E-I-O!",
            "And on his farm he had a cow, E-I-E-I-O!",
            "With a moo-moo here, and a moo-moo there,",
            "Here a moo, there a moo, everywhere a moo-moo!",
            "Old MacDonald had a farm, E-I-E-I-O!",
            "And on his farm he had a duck, E-I-E-I-O!",
            "With a quack-quack here, and a quack-quack there,",
            "Old MacDonald had a farm, E-I-E-I-O!"
        )
    )
)

@Composable
fun SongsScreen(navController: NavController) {
    val context = LocalContext.current
    var selectedSongIndex by remember { mutableStateOf(0) }
    val selectedSong = sampleSongs[selectedSongIndex]

    // TextToSpeech setup
    var tts by remember { mutableStateOf<TextToSpeech?>(null) }
    var isSpeaking by remember { mutableStateOf(false) }
    var currentLineIndex by remember { mutableStateOf(-1) }

    DisposableEffect(context) {
        var textToSpeech: TextToSpeech? = null
        textToSpeech = TextToSpeech(context) { status ->
            if (status == TextToSpeech.SUCCESS) {
                textToSpeech?.language = Locale.US
                textToSpeech?.setSpeechRate(0.85f)
                tts = textToSpeech
            }
        }

        onDispose {
            textToSpeech?.stop()
            textToSpeech?.shutdown()
        }
    }

    // Handle TTS Utterance Progress
    LaunchedEffect(tts) {
        tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
            override fun onStart(utteranceId: String?) {
                isSpeaking = true
                val index = utteranceId?.toIntOrNull()
                if (index != null) {
                    currentLineIndex = index
                }
            }

            override fun onDone(utteranceId: String?) {
                val index = utteranceId?.toIntOrNull()
                if (index == selectedSong.lyrics.size - 1) {
                    isSpeaking = false
                    currentLineIndex = -1
                }
            }

            @Deprecated("Deprecated in Java")
            override fun onError(utteranceId: String?) {
                isSpeaking = false
                currentLineIndex = -1
            }
        })
    }

    val playAllLyrics = {
        tts?.stop()
        selectedSong.lyrics.forEachIndexed { index, line ->
            tts?.speak(line, TextToSpeech.QUEUE_ADD, null, index.toString())
        }
    }

    val stopSpeaking = {
        tts?.stop()
        isSpeaking = false
        currentLineIndex = -1
    }

    val playSingleLine = { line: String, index: Int ->
        tts?.stop()
        currentLineIndex = index
        tts?.speak(line, TextToSpeech.QUEUE_FLUSH, null, index.toString())
    }

    val playSoundEffect = { effect: String ->
        tts?.stop()
        tts?.speak(effect.replace(Regex("[^a-zA-Z\\s!]"), ""), TextToSpeech.QUEUE_FLUSH, null, "effect")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF3E5F5))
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
                    tint = selectedSong.themeColor
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                AppText(
                    text = "Rhymes & Songs 🎵",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = selectedSong.themeColor
                )
                AppText(
                    text = "Sing & learn together!",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color.Gray
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Song Selection Tabs
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            sampleSongs.forEachIndexed { index, song ->
                val isSelected = index == selectedSongIndex
                Card(
                    modifier = Modifier
                        .weight(1f)
                        .height(80.dp)
                        .bouncyClickable {
                            stopSpeaking()
                            selectedSongIndex = index
                        },
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (isSelected) song.themeColor else Color.White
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
                        AppText(text = song.emoji, fontSize = 28.sp)
                        Spacer(modifier = Modifier.height(2.dp))
                        AppText(
                            text = song.title,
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

        // Main Song Player Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(28.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxWidth()
            ) {
                // Banner Header
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(140.dp)
                        .background(
                            Brush.horizontalGradient(selectedSong.gradientColors),
                            shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        AppText(text = selectedSong.emoji, fontSize = 56.sp)
                        Spacer(modifier = Modifier.height(4.dp))
                        AppText(
                            text = selectedSong.title,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White,
                            textAlign = TextAlign.Center
                        )
                        AppText(
                            text = selectedSong.category,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color.White.copy(alpha = 0.85f)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Play / Stop Controls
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
                                playAllLyrics()
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = selectedSong.themeColor),
                        shape = RoundedCornerShape(50),
                        contentPadding = PaddingValues(horizontal = 24.dp, vertical = 12.dp)
                    ) {
                        Icon(
                            imageVector = if (isSpeaking) Icons.Default.Pause else Icons.Default.PlayArrow,
                            contentDescription = if (isSpeaking) "Pause" else "Play",
                            tint = Color.White,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        AppText(
                            text = if (isSpeaking) "Pause Song" else "Play & Sing 🎵",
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

                // Sound Effect Buttons
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    selectedSong.soundEffects.forEach { effect ->
                        AssistChip(
                            onClick = { playSoundEffect(effect) },
                            label = {
                                AppText(
                                    text = effect,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = selectedSong.themeColor
                                )
                            },
                            colors = AssistChipDefaults.assistChipColors(
                                containerColor = selectedSong.themeColor.copy(alpha = 0.1f)
                            ),
                            border = AssistChipDefaults.assistChipBorder(
                                enabled = true,
                                borderColor = selectedSong.themeColor.copy(alpha = 0.3f)
                            )
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                HorizontalDivider(color = Color(0xFFEEEEEE))

                // Lyrics Display
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    AppText(
                        text = "📜 Sing-Along Lyrics",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Gray
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    selectedSong.lyrics.forEachIndexed { index, line ->
                        val isCurrentLine = index == currentLineIndex
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(
                                    if (isCurrentLine) selectedSong.themeColor.copy(alpha = 0.15f)
                                    else Color.Transparent
                                )
                                .border(
                                    width = if (isCurrentLine) 2.dp else 0.dp,
                                    color = if (isCurrentLine) selectedSong.themeColor else Color.Transparent,
                                    shape = RoundedCornerShape(12.dp)
                                )
                                .bouncyClickable { playSingleLine(line, index) }
                                .padding(horizontal = 14.dp, vertical = 10.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                if (isCurrentLine) {
                                    Icon(
                                        Icons.AutoMirrored.Filled.VolumeUp,
                                        contentDescription = "Speaking",
                                        tint = selectedSong.themeColor,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                }
                                AppText(
                                    text = line,
                                    fontSize = 16.sp,
                                    fontWeight = if (isCurrentLine) FontWeight.ExtraBold else FontWeight.SemiBold,
                                    color = if (isCurrentLine) selectedSong.themeColor else Color(0xFF37474F),
                                    textAlign = TextAlign.Center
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

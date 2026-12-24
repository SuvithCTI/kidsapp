package com.example.kidsapp.ui.screens.game

import android.media.AudioManager
import android.media.ToneGenerator
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.MusicNote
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

data class PianoKey(
    val note: String,
    val name: String,
    val color: Color,
    val toneType: Int
)

@Composable
fun PianoGameScreen(navController: NavController) {
    val toneGenerator = remember {
        try {
            ToneGenerator(AudioManager.STREAM_MUSIC, 80)
        } catch (e: Exception) {
            null
        }
    }

    DisposableEffect(Unit) {
        onDispose {
            toneGenerator?.release()
        }
    }

    val keys = listOf(
        PianoKey("C", "Do", Color(0xFFE53935), ToneGenerator.TONE_DTMF_1),
        PianoKey("D", "Re", Color(0xFFFB8C00), ToneGenerator.TONE_DTMF_2),
        PianoKey("E", "Mi", Color(0xFFFDD835), ToneGenerator.TONE_DTMF_3),
        PianoKey("F", "Fa", Color(0xFF43A047), ToneGenerator.TONE_DTMF_4),
        PianoKey("G", "Sol", Color(0xFF1E88E5), ToneGenerator.TONE_DTMF_5),
        PianoKey("A", "La", Color(0xFF8E24AA), ToneGenerator.TONE_DTMF_6),
        PianoKey("B", "Ti", Color(0xFFEC407A), ToneGenerator.TONE_DTMF_7),
        PianoKey("C²", "Do!", Color(0xFFFFB300), ToneGenerator.TONE_DTMF_8)
    )

    var playedNotesHistory by remember { mutableStateOf("") }
    var score by remember { mutableIntStateOf(0) }

    fun playNote(key: PianoKey) {
        toneGenerator?.startTone(key.toneType, 200)
        score += 5
        playedNotesHistory = (playedNotesHistory + " " + key.note).takeLast(24)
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

            Column(
                modifier = Modifier.weight(1f),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                AppText(
                    text = "Kids Piano & Music 🎹",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color(0xFF673AB7),
                    textAlign = TextAlign.Center,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                AppText(
                    text = "Tap keys to make music!",
                    fontSize = 13.sp,
                    color = Color(0xFF7E57C2),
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

        Spacer(modifier = Modifier.height(20.dp))

        // Music Notes Showcase Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
        ) {
            Column(
                modifier = Modifier
                    .padding(20.dp)
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.MusicNote, contentDescription = "Music", tint = Color(0xFF673AB7))
                    Spacer(modifier = Modifier.width(8.dp))
                    AppText("Notes Played:", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color(0xFF673AB7))
                }

                Spacer(modifier = Modifier.height(10.dp))

                AppText(
                    text = playedNotesHistory.ifBlank { "Tap any key below to play tunes! 🎵" },
                    fontSize = 18.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color(0xFF512DA8),
                    textAlign = TextAlign.Center
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Xylophone Keyboard (Full Width Vertical Piano Keys)
        Text(
            text = "Xylophone Keys:",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF512DA8),
            modifier = Modifier.padding(bottom = 12.dp)
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            keys.forEach { key ->
                Card(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .bouncyClickable { playNote(key) },
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = key.color),
                    elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(vertical = 12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        AppText(
                            text = key.note,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Black,
                            color = Color.White
                        )

                        AppText(
                            text = key.name,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Easy Song Songbook Guide
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF9C4)),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(
                modifier = Modifier.padding(18.dp)
            ) {
                AppText("🎼 Easy Tunes to Play:", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color(0xFFE65100))
                Spacer(modifier = Modifier.height(8.dp))
                AppText("• Twinkle Star: C C G G A A G", fontSize = 14.sp, color = Color(0xFF333333))
                AppText("• Mary's Lamb: E D C D E E E", fontSize = 14.sp, color = Color(0xFF333333))
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}

package com.example.kidsapp.ui.screens.learn

import android.net.Uri
import androidx.annotation.OptIn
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
import androidx.compose.material.icons.filled.Replay
import androidx.compose.material.icons.filled.VolumeOff
import androidx.compose.material.icons.filled.VolumeUp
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
import androidx.compose.ui.viewinterop.AndroidView
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.common.util.UnstableApi
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView
import androidx.navigation.NavController
import com.example.kidsapp.R
import com.example.kidsapp.ui.components.AppText
import com.example.kidsapp.ui.components.bouncyClickable

@OptIn(UnstableApi::class)
@Composable
fun AbcLettersScreen(navController: NavController) {
    val context = LocalContext.current

    // Initialize ExoPlayer with raw video
    val exoPlayer = remember {
        ExoPlayer.Builder(context).build().apply {
            val videoUri = Uri.parse("android.resource://${context.packageName}/${R.raw.abc_letters}")
            val mediaItem = MediaItem.fromUri(videoUri)
            setMediaItem(mediaItem)
            prepare()
            repeatMode = Player.REPEAT_MODE_ONE
            playWhenReady = true
        }
    }

    var isPlaying by remember { mutableStateOf(true) }
    var isMuted by remember { mutableStateOf(false) }

    DisposableEffect(Unit) {
        onDispose {
            exoPlayer.release()
        }
    }

    // English Alphabets List (A to Z)
    val englishAlphabets = listOf(
        Pair("A", "Apple 🍎"),
        Pair("B", "Ball ⚽"),
        Pair("C", "Cat 🐱"),
        Pair("D", "Dog 🐶"),
        Pair("E", "Elephant 🐘"),
        Pair("F", "Fish 🐟"),
        Pair("G", "Giraffe 🦒"),
        Pair("H", "House 🏠"),
        Pair("I", "Ice Cream 🍦"),
        Pair("J", "Juice 🧃"),
        Pair("K", "Kite 🪁"),
        Pair("L", "Lion 🦁"),
        Pair("M", "Monkey 🐒"),
        Pair("N", "Nest 🪹"),
        Pair("O", "Orange 🍊"),
        Pair("P", "Pencil ✏️"),
        Pair("Q", "Queen 👑"),
        Pair("R", "Rabbit 🐰"),
        Pair("S", "Sun ☀️"),
        Pair("T", "Tree 🌳"),
        Pair("U", "Umbrella ☂️"),
        Pair("V", "Van 🚐"),
        Pair("W", "Watch ⌚"),
        Pair("X", "Xylophone 🎼"),
        Pair("Y", "Yak 🐂"),
        Pair("Z", "Zebra 🦓")
    )

    var selectedLetter by remember { mutableStateOf<Pair<String, String>?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFE8EAF6))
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
                    tint = Color(0xFF3F51B5)
                )
            }

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                AppText(
                    text = "ABC Alphabets",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color(0xFF3F51B5)
                )
                AppText(
                    text = "English Letters Video & Learn",
                    fontSize = 13.sp,
                    color = Color(0xFF5C6BC0)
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
                    AppText("⭐ 30", fontWeight = FontWeight.Bold, color = Color(0xFFE65100))
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Video Player Container Card
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.Black),
            elevation = CardDefaults.cardElevation(defaultElevation = 10.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(240.dp)
            ) {
                AndroidView(
                    factory = { ctx ->
                        PlayerView(ctx).apply {
                            player = exoPlayer
                            useController = true
                            setShowNextButton(false)
                            setShowPreviousButton(false)
                        }
                    },
                    modifier = Modifier.fillMaxSize()
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Playback Controls Row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Play / Pause Button
            Button(
                onClick = {
                    if (exoPlayer.isPlaying) {
                        exoPlayer.pause()
                        isPlaying = false
                    } else {
                        exoPlayer.play()
                        isPlaying = true
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF3F51B5)),
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier.bouncyClickable {
                    if (exoPlayer.isPlaying) {
                        exoPlayer.pause()
                        isPlaying = false
                    } else {
                        exoPlayer.play()
                        isPlaying = true
                    }
                }
            ) {
                Icon(
                    imageVector = if (isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                    contentDescription = if (isPlaying) "Pause" else "Play",
                    tint = Color.White
                )
                Spacer(modifier = Modifier.width(6.dp))
                AppText(if (isPlaying) "Pause" else "Play", color = Color.White, fontWeight = FontWeight.Bold)
            }

            // Replay Button
            Button(
                onClick = {
                    exoPlayer.seekTo(0)
                    exoPlayer.play()
                    isPlaying = true
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF9800)),
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier.bouncyClickable {
                    exoPlayer.seekTo(0)
                    exoPlayer.play()
                    isPlaying = true
                }
            ) {
                Icon(Icons.Default.Replay, contentDescription = "Replay", tint = Color.White)
                Spacer(modifier = Modifier.width(6.dp))
                AppText("Replay", color = Color.White, fontWeight = FontWeight.Bold)
            }

            // Mute / Unmute Button
            IconButton(
                onClick = {
                    if (isMuted) {
                        exoPlayer.volume = 1f
                        isMuted = false
                    } else {
                        exoPlayer.volume = 0f
                        isMuted = true
                    }
                },
                modifier = Modifier
                    .background(Color.White, CircleShape)
                    .bouncyClickable {
                        if (isMuted) {
                            exoPlayer.volume = 1f
                            isMuted = false
                        } else {
                            exoPlayer.volume = 0f
                            isMuted = true
                        }
                    }
            ) {
                Icon(
                    imageVector = if (isMuted) Icons.Default.VolumeOff else Icons.Default.VolumeUp,
                    contentDescription = "Mute Toggle",
                    tint = Color(0xFF3F51B5)
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Selected Letter Detail Banner
        selectedLetter?.let { letter ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF9C4))
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    AppText(
                        text = letter.first,
                        fontSize = 44.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFE65100)
                    )
                    Spacer(modifier = Modifier.width(16.dp))
                    Column {
                        AppText(
                            text = "Letter ${letter.first}",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF1A237E)
                        )
                        AppText(
                            text = letter.second,
                            fontSize = 16.sp,
                            color = Color(0xFF424242)
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }

        // Section Title
        AppText(
            text = "English Letters (A - Z)",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF3F51B5),
            modifier = Modifier.padding(bottom = 12.dp)
        )

        // Alphabets Grid
        val chunkedAlphabets = englishAlphabets.chunked(4)
        chunkedAlphabets.forEach { rowAlphabets ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                rowAlphabets.forEach { letter ->
                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .aspectRatio(1f)
                            .bouncyClickable { selectedLetter = letter },
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (selectedLetter?.first == letter.first) Color(0xFFFFD54F) else Color.White
                        ),
                        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(4.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            AppText(
                                text = letter.first,
                                fontSize = 28.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF3F51B5)
                            )
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(10.dp))
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Quiz Button
        Button(
            onClick = { navController.navigate("quiz") },
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp)
                .bouncyClickable { navController.navigate("quiz") },
            shape = RoundedCornerShape(28.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4CAF50))
        ) {
            AppText(
                "Take ABC Quiz 🎯",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}

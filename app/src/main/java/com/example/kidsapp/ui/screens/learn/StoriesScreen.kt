package com.example.kidsapp.ui.screens.learn

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Book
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

data class StoryInfo(
    val title: String,
    val emoji: String,
    val moral: String,
    val storyText: String
)

@Composable
fun StoriesScreen(navController: NavController) {
    val storiesList = listOf(
        StoryInfo(
            title = "The Tortoise & The Hare",
            emoji = "🐢🐇",
            moral = "Moral: Slow and steady wins the race!",
            storyText = "Once upon a time, a speedy Hare challenged a slow Tortoise to a race. 🏃‍♂️🐢\n\nThe Hare ran fast and took a long nap, thinking he was way ahead. 😴\n\nMeanwhile, the steady Tortoise kept walking step by step without stopping. 🚶‍♂️\n\nWhen the Hare woke up, the Tortoise was already crossing the finish line! 🎉"
        ),
        StoryInfo(
            title = "The Lion & The Mouse",
            emoji = "🦁🐭",
            moral = "Moral: Kindness is never wasted!",
            storyText = "A mighty Lion caught a tiny Mouse, but spared his life when the mouse asked nicely. 🦁🐭\n\nDays later, the Lion got trapped in a hunter's net! 🕸️\n\nThe brave little Mouse nibbled the ropes with his sharp teeth and freed the Lion! ✂️\n\nThey became best friends forever!"
        ),
        StoryInfo(
            title = "The Ant & The Grasshopper",
            emoji = "🐜🦗",
            moral = "Moral: Work hard today for tomorrow!",
            storyText = "All summer, the hardworking Ant stored food for winter. 🌾🐜\n\nThe lazy Grasshopper sang & played all day instead. 🎸🦗\n\nWhen cold winter came, the Ant had plenty of food in his warm home, while the Grasshopper learned to plan ahead!"
        )
    )

    var selectedStory by remember { mutableStateOf(storiesList.first()) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFF8E1))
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
                    tint = Color(0xFFF57F17)
                )
            }

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                AppText(
                    text = "Illustrated Stories 📖",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color(0xFFF57F17)
                )
                AppText(
                    text = "Read & learn moral values!",
                    fontSize = 13.sp,
                    color = Color(0xFFFBC02D)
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
                    AppText("35", fontWeight = FontWeight.Bold, color = Color(0xFFE65100))
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Story Showcase Card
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
                        .background(Color(0xFFFFF8E1), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    AppText(text = selectedStory.emoji, fontSize = 52.sp)
                }

                Spacer(modifier = Modifier.height(14.dp))

                AppText(
                    text = selectedStory.title,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color(0xFFE65100),
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(8.dp))

                Card(
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF3E0))
                ) {
                    AppText(
                        text = selectedStory.moral,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFE65100),
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))
                HorizontalDivider(color = Color(0xFFEEEEEE), thickness = 1.dp)
                Spacer(modifier = Modifier.height(14.dp))

                AppText(
                    text = selectedStory.storyText,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFF333333),
                    textAlign = TextAlign.Start,
                    lineHeight = 24.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Stories List
        AppText(
            text = "Choose a Story:",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFFE65100),
            modifier = Modifier.padding(bottom = 12.dp)
        )

        storiesList.forEach { story ->
            val isSelected = selectedStory.title == story.title
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(68.dp)
                    .bouncyClickable { selectedStory = story },
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (isSelected) Color(0xFFFFE082) else Color.White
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
                        AppText(text = story.emoji, fontSize = 32.sp)
                        Spacer(modifier = Modifier.width(14.dp))
                        AppText(
                            text = story.title,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFFE65100)
                        )
                    }

                    Icon(
                        Icons.Default.Book,
                        contentDescription = "Read",
                        tint = Color(0xFFE65100)
                    )
                }
            }
            Spacer(modifier = Modifier.height(10.dp))
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}

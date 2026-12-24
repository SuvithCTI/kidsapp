package com.example.kidsapp.ui.screens.learn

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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.kidsapp.ui.components.AppText
import com.example.kidsapp.ui.components.bouncyClickable

@Composable
fun TamilLettersScreen(navController: NavController) {
    // Tamil Vowels (உயிர் எழுத்துக்கள்)
    val vowels = listOf(
        Pair("அ", "அம்மா (Amma - Mother) 👩"),
        Pair("ஆ", "ஆடு (Aadu - Goat) 🐐"),
        Pair("இ", "இலை (Ilai - Leaf) 🍃"),
        Pair("ஈ", "ஈட்டி (Eeti - Spear) 🗡️"),
        Pair("உ", "உரல் (Ural - Mortar) 🥣"),
        Pair("ஊ", "ஊஞ்சல் (Oonjal - Swing) 🛝"),
        Pair("எ", "எலி (Eli - Rat) 🐀"),
        Pair("ஏ", "ஏணி (Eani - Ladder) 🪜"),
        Pair("ஐ", "ஐந்து (Ainthu - Five) 5️⃣"),
        Pair("ஒ", "ஒட்டகம் (Othagam - Camel) 🐪"),
        Pair("ஓ", "ஓடம் (Odam - Boat) ⛵"),
        Pair("ஃ", "ஆயுத எழுத்து (Ayutha Ezhuthu)")
    )

    // Tamil Consonants (மெய் எழுத்துக்கள்)
    val consonants = listOf(
        Pair("க்", "கொக்கு (Kokku - Crane) 🦩"),
        Pair("ங்", "சிங்கம் (Singam - Lion) 🦁"),
        Pair("ச்", "சக்கரம் (Chakkaram - Wheel) ☸️"),
        Pair("ஞ்", "ஞாயிறு (Gnayiru - Sun) ☀️"),
        Pair("ட்", "பட்டம் (Pattam - Kite) 🪁"),
        Pair("ண்", "கண் (Kan - Eye) 👁️"),
        Pair("த்", "தாமரை (Thamarai - Lotus) 🪷"),
        Pair("ந்", "நண்டு (Nandu - Crab) 🦀"),
        Pair("ப்", "பந்து (Panthu - Ball) ⚽"),
        Pair("ம்", "மரம் (Maram - Tree) 🌳"),
        Pair("ய்", "நாய் (Naai - Dog) 🐶"),
        Pair("ர்", "தேர் (Ther - Chariot) 🛺"),
        Pair("ல்", "வில் (Vil - Bow) 🏹"),
        Pair("வ்", "செவ்வாழை (Banana) 🍌"),
        Pair("ழ்", "தமிழ் (Tamil) 📜"),
        Pair("ள்", "வாள் (Vaal - Sword) ⚔️"),
        Pair("ற்", "புற்று (Purru - Ant Hill) 🐜"),
        Pair("ன்", "மீன் (Meen - Fish) 🐟")
    )

    var selectedLetter by remember { mutableStateOf<Pair<String, String>?>(vowels.first()) }
    var activeTab by remember { mutableIntStateOf(0) } // 0 for Vowels, 1 for Consonants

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
                    text = "தமிழ் எழுத்துக்கள்",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color(0xFF3F51B5)
                )
                AppText(
                    text = "Tamil Alphabets & Learn",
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
                    Icon(Icons.Default.Star, contentDescription = "Star", tint = Color(0xFFE65100), modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("30", fontWeight = FontWeight.Bold, color = Color(0xFFE65100))
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Selected Letter Showcase Card
        selectedLetter?.let { letter ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF9C4)),
                elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
            ) {
                Row(
                    modifier = Modifier.padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(80.dp)
                            .background(Color(0xFFFFB300), RoundedCornerShape(20.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = letter.first,
                            fontSize = 44.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White
                        )
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Column {
                        Text(
                            text = "எழுத்து: ${letter.first}",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF1A237E)
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = letter.second,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color(0xFF333333)
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(20.dp))
        }

        // Tab Row: Vowels vs Consonants
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Button(
                onClick = { activeTab = 0; selectedLetter = vowels.first() },
                modifier = Modifier
                    .weight(1f)
                    .height(52.dp)
                    .bouncyClickable { activeTab = 0; selectedLetter = vowels.first() },
                shape = RoundedCornerShape(16.dp),
                contentPadding = PaddingValues(horizontal = 4.dp, vertical = 4.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (activeTab == 0) Color(0xFF3F51B5) else Color.White,
                    contentColor = if (activeTab == 0) Color.White else Color(0xFF3F51B5)
                )
            ) {
                AppText(
                    text = "உயிர் எழுத்துக்கள்",
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp,
                    maxLines = 1,
                    softWrap = false
                )
            }

            Button(
                onClick = { activeTab = 1; selectedLetter = consonants.first() },
                modifier = Modifier
                    .weight(1f)
                    .height(52.dp)
                    .bouncyClickable { activeTab = 1; selectedLetter = consonants.first() },
                shape = RoundedCornerShape(16.dp),
                contentPadding = PaddingValues(horizontal = 4.dp, vertical = 4.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (activeTab == 1) Color(0xFF3F51B5) else Color.White,
                    contentColor = if (activeTab == 1) Color.White else Color(0xFF3F51B5)
                )
            ) {
                AppText(
                    text = "மெய் எழுத்துக்கள்",
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp,
                    maxLines = 1,
                    softWrap = false
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Grid of Letters
        val currentLetters = if (activeTab == 0) vowels else consonants
        val chunkedLetters = currentLetters.chunked(3)
        chunkedLetters.forEach { rowLetters ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                rowLetters.forEach { letter ->
                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .aspectRatio(1.1f)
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
                                .padding(8.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = letter.first,
                                fontSize = 32.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF3F51B5)
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = letter.second.split(" ").firstOrNull() ?: "",
                                fontSize = 11.sp,
                                color = Color(0xFF5C6BC0),
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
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
            Text(
                "Take Tamil Quiz 🎯",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}

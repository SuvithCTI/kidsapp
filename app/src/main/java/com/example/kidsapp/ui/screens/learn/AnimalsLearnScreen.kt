package com.example.kidsapp.ui.screens.learn

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.SportsEsports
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

data class AnimalInfo(
    val name: String,
    val emoji: String,
    val category: String,
    val sound: String,
    val funFact: String
)

@Composable
fun AnimalsLearnScreen(navController: NavController) {
    val animalsList = listOf(
        AnimalInfo("Lion", "🦁", "Wild", "ROAR! 🦁", "Lions are brave kings of the jungle!"),
        AnimalInfo("Dog", "🐶", "Pet", "WOOF WOOF! 🐶", "Dogs are loyal, loving best friends!"),
        AnimalInfo("Cat", "🐱", "Pet", "MEOW! 🐱", "Cats love purring and playing with yarn!"),
        AnimalInfo("Elephant", "🐘", "Wild", "TRUMPET! 🐘", "Elephants have huge ears & long trunks!"),
        AnimalInfo("Monkey", "🐒", "Wild", "OOH OOH AAH AAH! 🐒", "Monkeys love climbing trees & bananas!"),
        AnimalInfo("Frog", "🐸", "Wild", "RIBBIT! 🐸", "Frogs hop super high in rainwater!"),
        AnimalInfo("Cow", "🐮", "Farm", "MOO! 🐮", "Cows give us fresh healthy milk!"),
        AnimalInfo("Duck", "🦆", "Farm", "QUACK QUACK! 🦆", "Ducks love swimming in ponds!"),
        AnimalInfo("Bear", "🐻", "Wild", "GRRR! 🐻", "Bears love sweet honey & fish!"),
        AnimalInfo("Tiger", "🐅", "Wild", "ROAR! 🐅", "Tigers have beautiful orange & black stripes!")
    )

    var selectedAnimal by remember { mutableStateOf(animalsList.first()) }
    var filterTab by remember { mutableStateOf("All") }

    val filteredList = remember(filterTab) {
        if (filterTab == "All") animalsList else animalsList.filter { it.category == filterTab }
    }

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
                    text = "Animals & Sounds 🐶🦁",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color(0xFFF57F17)
                )
                AppText(
                    text = "Learn animal names & sounds!",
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
                    AppText("40", fontWeight = FontWeight.Bold, color = Color(0xFFE65100))
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Showcase Card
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
                        .size(110.dp)
                        .background(Color(0xFFFFF8E1), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    AppText(text = selectedAnimal.emoji, fontSize = 64.sp)
                }

                Spacer(modifier = Modifier.height(16.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    AppText(
                        text = selectedAnimal.name,
                        fontSize = 28.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(0xFFF57F17)
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    SuggestionChip(
                        onClick = {},
                        label = { AppText(selectedAnimal.category, fontWeight = FontWeight.Bold, fontSize = 12.sp) },
                        colors = SuggestionChipDefaults.suggestionChipColors(
                            containerColor = Color(0xFFFFF3E0),
                            labelColor = Color(0xFFE65100)
                        )
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                AppText(
                    text = "Sound: ${selectedAnimal.sound}",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFE65100)
                )

                Spacer(modifier = Modifier.height(10.dp))
                HorizontalDivider(color = Color(0xFFEEEEEE), thickness = 1.dp)
                Spacer(modifier = Modifier.height(10.dp))

                AppText(
                    text = selectedAnimal.funFact,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFF424242),
                    textAlign = TextAlign.Center
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Category Filter Row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            listOf("All", "Wild", "Farm", "Pet").forEach { tab ->
                val isSelected = filterTab == tab
                Button(
                    onClick = { filterTab = tab },
                    modifier = Modifier
                        .weight(1f)
                        .height(44.dp)
                        .bouncyClickable { filterTab = tab },
                    shape = RoundedCornerShape(16.dp),
                    contentPadding = PaddingValues(horizontal = 4.dp, vertical = 2.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isSelected) Color(0xFFF57F17) else Color.White,
                        contentColor = if (isSelected) Color.White else Color(0xFFF57F17)
                    )
                ) {
                    AppText(
                        text = tab,
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp,
                        maxLines = 1,
                        softWrap = false
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Animal Grid (3 per row)
        val chunkedAnimals = filteredList.chunked(3)
        chunkedAnimals.forEach { rowAnimals ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                rowAnimals.forEach { animal ->
                    val isSelected = selectedAnimal.name == animal.name
                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .aspectRatio(1f)
                            .bouncyClickable { selectedAnimal = animal },
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (isSelected) Color(0xFFFFE082) else Color.White
                        ),
                        elevation = CardDefaults.cardElevation(defaultElevation = if (isSelected) 6.dp else 2.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(8.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            AppText(text = animal.emoji, fontSize = 36.sp)
                            Spacer(modifier = Modifier.height(4.dp))
                            AppText(
                                text = animal.name,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFFF57F17),
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Play Whack-an-Animal Game Button
        Button(
            onClick = { navController.navigate("animal_game") },
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp)
                .bouncyClickable { navController.navigate("animal_game") },
            shape = RoundedCornerShape(28.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF57F17))
        ) {
            Icon(Icons.Default.SportsEsports, contentDescription = "Play", tint = Color.White)
            Spacer(modifier = Modifier.width(8.dp))
            AppText(
                "Play Whack-an-Animal Game 🔨",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}

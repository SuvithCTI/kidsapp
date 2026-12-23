package com.example.kidsapp.ui.screens.language

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.Icon
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.kidsapp.R
import com.example.kidsapp.UserProfile
import com.example.kidsapp.ui.components.bouncyClickable

@Composable
fun LanguageScreen(navController: NavController) {
    var selectedLanguage by remember { mutableStateOf<String?>(UserProfile.language.value.ifBlank { "English" }) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFE3F2FD))
    ) {
        // Fullscreen Artwork Background (language_page.webp)
        Image(
            painter = painterResource(id = R.drawable.language_page),
            contentDescription = "Language Background",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.FillBounds
        )

        // UI Overlay perfectly aligned over language_page.webp artwork
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp, vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Push down past the Globe & Title artwork header
            Spacer(modifier = Modifier.weight(1.35f))

            // 1. Tamil Card Overlay (NO FLAG)
            InvisibleCardButton(
                isSelected = selectedLanguage == "Tamil",
                onClick = {
                    selectedLanguage = "Tamil"
                    UserProfile.language.value = "Tamil"
                }
            )

            Spacer(modifier = Modifier.height(16.dp))

            // 2. English Card Overlay (NO FLAG)
            InvisibleCardButton(
                isSelected = selectedLanguage == "English",
                onClick = {
                    selectedLanguage = "English"
                    UserProfile.language.value = "English"
                }
            )

            Spacer(modifier = Modifier.height(16.dp))

            // 3. Hindi Card Overlay (NO FLAG)
            InvisibleCardButton(
                isSelected = selectedLanguage == "Hindi",
                onClick = {
                    selectedLanguage = "Hindi"
                    UserProfile.language.value = "Hindi"
                }
            )

            Spacer(modifier = Modifier.weight(1f))

            // Bottom Navigation Area (Back ← on Left, Next → on Right)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(80.dp)
                    .padding(bottom = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Invisible Back Button over bottom-left arrow graphic
                Box(
                    modifier = Modifier
                        .size(75.dp)
                        .clip(CircleShape)
                        .bouncyClickable { navController.popBackStack() }
                )

                // Invisible Next Button over bottom-right purple "Next ->" graphic
                Box(
                    modifier = Modifier
                        .width(185.dp)
                        .height(75.dp)
                        .clip(RoundedCornerShape(38.dp))
                        .bouncyClickable {
                            if (selectedLanguage != null) {
                                UserProfile.language.value = selectedLanguage!!
                                navController.navigate("avatar")
                            }
                        }
                )
            }
        }
    }
}

@Composable
fun InvisibleCardButton(isSelected: Boolean, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(90.dp)
            .clip(RoundedCornerShape(26.dp))
            .bouncyClickable(onClick),
        contentAlignment = Alignment.CenterEnd
    ) {
        if (isSelected) {
            Icon(
                imageVector = Icons.Default.CheckCircle,
                contentDescription = "Selected",
                tint = Color(0xFF1565C0),
                modifier = Modifier
                    .padding(end = 24.dp)
                    .size(36.dp)
            )
        }
    }
}

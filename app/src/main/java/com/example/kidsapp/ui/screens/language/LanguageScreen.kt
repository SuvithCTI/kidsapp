package com.example.kidsapp.ui.screens.language

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.foundation.Image
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import com.example.kidsapp.R
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.kidsapp.ui.components.bouncyClickable

@Composable
fun LanguageScreen(navController: NavController) {
    var selectedLanguage by remember { mutableStateOf<String?>(null) }

    Box(
        modifier = Modifier.fillMaxSize().background(Color(0xFFE3F2FD))
    ) {
        // Background Image
        Image(
            painter = painterResource(id = R.drawable.language_page),
            contentDescription = "Language Background",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.FillBounds
        )

        // Overlay UI for invisible clickable areas
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(300.dp)) // Push down to Tamil button area
            
            // Tamil Button
            InvisibleButton(isSelected = selectedLanguage == "Tamil") { selectedLanguage = "Tamil" }
            Spacer(modifier = Modifier.height(24.dp))
            
            // English Button
            InvisibleButton(isSelected = selectedLanguage == "English") { selectedLanguage = "English" }
            Spacer(modifier = Modifier.height(24.dp))
            
            // Hindi Button
            InvisibleButton(isSelected = selectedLanguage == "Hindi") { selectedLanguage = "Hindi" }
            
            Spacer(modifier = Modifier.weight(1f))
            
            // Bottom Row (Back and Next)
            Row(
                modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Invisible Back Button
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .bouncyClickable { navController.popBackStack() }
                )
                
                // Invisible Next Button
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .padding(start = 16.dp)
                        .height(80.dp)
                        .bouncyClickable { 
                            if (selectedLanguage != null) {
                                navController.navigate("avatar") 
                            }
                        }
                )
            }
        }
    }
}

@Composable
fun InvisibleButton(isSelected: Boolean, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(110.dp)
            .clip(RoundedCornerShape(32.dp))
            .bouncyClickable(onClick),
        contentAlignment = Alignment.CenterEnd
    ) {
        if (isSelected) {
            Icon(
                imageVector = Icons.Default.CheckCircle,
                contentDescription = "Selected",
                tint = Color.White,
                modifier = Modifier
                    .padding(end = 32.dp)
                    .size(40.dp)
            )
        }
    }
}

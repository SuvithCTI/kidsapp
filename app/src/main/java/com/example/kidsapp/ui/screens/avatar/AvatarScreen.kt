package com.example.kidsapp.ui.screens.avatar

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.kidsapp.UserProfile
import com.example.kidsapp.ui.components.VectorAvatar
import com.example.kidsapp.ui.components.bouncyClickable
import com.example.kidsapp.ui.components.AppText

@Composable
fun AvatarScreen(navController: NavController) {
    var name by remember { mutableStateOf("") }
    var selectedAvatar by remember { mutableStateOf<Int?>(1) }

    val backgroundGradient = Brush.verticalGradient(
        colors = listOf(Color(0xFF81D4FA), Color(0xFFE1F5FE))
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundGradient)
            .statusBarsPadding()
            .padding(24.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(16.dp))
        
        // Header
        AppText(
            text = "Choose Your Avatar",
            fontSize = 30.sp,
            fontWeight = FontWeight.ExtraBold,
            color = Color(0xFF1A237E),
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(4.dp))
        AppText(
            text = "Pick a character you like!",
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium,
            color = Color(0xFF0277BD),
            textAlign = TextAlign.Center
        )
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // Avatar Selection Grid (3x2)
        val avatars = listOf(1, 2, 3, 4, 5, 6)
        val chunkedAvatars = avatars.chunked(3)
        chunkedAvatars.forEach { rowAvatars ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                rowAvatars.forEach { id ->
                    Box(modifier = Modifier.weight(1f)) {
                        AvatarSelectionItem(
                            id = id,
                            isSelected = selectedAvatar == id,
                            onClick = { selectedAvatar = id }
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // Name Input
        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { AppText("Enter your name") },
            leadingIcon = { Icon(Icons.Default.Person, contentDescription = "User Icon", tint = Color(0xFF1976D2)) },
            shape = RoundedCornerShape(24.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFF1976D2),
                unfocusedBorderColor = Color.White,
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
            ),
            singleLine = true
        )
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // Continue Button
        Button(
            onClick = {
                if (name.isNotBlank() && selectedAvatar != null) {
                    UserProfile.name.value = name
                    UserProfile.avatarId.value = selectedAvatar!!
                    navController.navigate("home")
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp)
                .bouncyClickable {
                    if (name.isNotBlank() && selectedAvatar != null) {
                        UserProfile.name.value = name
                        UserProfile.avatarId.value = selectedAvatar!!
                        navController.navigate("home")
                    }
                },
            shape = RoundedCornerShape(32.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF9C27B0),
                disabledContainerColor = Color.Gray
            ),
            enabled = name.isNotBlank() && selectedAvatar != null
        ) {
            AppText("Continue", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color.White)
            Spacer(modifier = Modifier.width(8.dp))
            Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = "Continue", tint = Color.White)
        }
        
        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
fun AvatarSelectionItem(id: Int, isSelected: Boolean, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(1f)
            .clip(CircleShape)
            .background(if (isSelected) Color(0xFFFFF59D) else Color.White)
            .border(
                width = if (isSelected) 4.dp else 0.dp,
                color = if (isSelected) Color(0xFFFFB300) else Color.Transparent,
                shape = CircleShape
            )
            .bouncyClickable(onClick)
            .padding(12.dp),
        contentAlignment = Alignment.Center
    ) {
        VectorAvatar(id = id, modifier = Modifier.fillMaxSize())
        
        if (isSelected) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.BottomEnd
            ) {
                Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = "Selected",
                    tint = Color(0xFF1976D2),
                    modifier = Modifier
                        .size(28.dp)
                        .background(Color.White, CircleShape)
                )
            }
        }
    }
}

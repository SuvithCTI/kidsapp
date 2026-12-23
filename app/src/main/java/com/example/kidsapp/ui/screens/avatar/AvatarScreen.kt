package com.example.kidsapp.ui.screens.avatar

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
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

@Composable
fun AvatarScreen(navController: NavController) {
    var name by remember { mutableStateOf("") }
    var selectedAvatar by remember { mutableStateOf<Int?>(null) }

    // Playful background gradient
    val backgroundGradient = Brush.verticalGradient(
        colors = listOf(Color(0xFF81D4FA), Color(0xFFE1F5FE))
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundGradient)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(32.dp))
        
        // Header
        Text(
            text = "Choose Your Avatar",
            fontSize = 32.sp,
            fontWeight = FontWeight.ExtraBold,
            color = Color(0xFF1A237E),
            textAlign = TextAlign.Center
        )
        Text(
            text = "Pick a character you like!",
            fontSize = 18.sp,
            fontWeight = FontWeight.Medium,
            color = Color(0xFF0277BD),
            textAlign = TextAlign.Center
        )
        
        Spacer(modifier = Modifier.height(32.dp))
        
        // Avatar Selection Grid
        val avatars = listOf(1, 2, 3, 4, 5, 6)
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            horizontalArrangement = Arrangement.spacedBy(24.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp),
            modifier = Modifier.weight(1f)
        ) {
            items(avatars) { id ->
                AvatarSelectionItem(
                    id = id,
                    isSelected = selectedAvatar == id,
                    onClick = { selectedAvatar = id }
                )
            }
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // Name Input
        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("Enter your name") },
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
                .height(64.dp),
            shape = RoundedCornerShape(32.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF9C27B0), // Fun Purple
                disabledContainerColor = Color.Gray
            ),
            enabled = name.isNotBlank() && selectedAvatar != null
        ) {
            Text("Continue", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Color.White)
            Spacer(modifier = Modifier.width(8.dp))
            Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = "Continue", tint = Color.White)
        }
        
        Spacer(modifier = Modifier.height(16.dp))
    }
}

@Composable
fun AvatarSelectionItem(id: Int, isSelected: Boolean, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .aspectRatio(1f)
            .clip(CircleShape)
            .background(if (isSelected) Color(0xFFFFF59D) else Color.White)
            .border(
                width = if (isSelected) 4.dp else 0.dp,
                color = if (isSelected) Color(0xFFFFB300) else Color.Transparent,
                shape = CircleShape
            )
            .bouncyClickable(onClick)
            .padding(16.dp),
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
                    tint = Color(0xFF1976D2), // Blue Check
                    modifier = Modifier
                        .size(32.dp)
                        .background(Color.White, CircleShape)
                )
            }
        }
    }
}
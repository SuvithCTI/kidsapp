package com.example.kidsapp.ui.screens.avatar

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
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
import com.example.kidsapp.ui.components.AppText
import com.example.kidsapp.ui.components.AvatarDisplay
import com.example.kidsapp.ui.components.VectorAvatar
import com.example.kidsapp.ui.components.bouncyClickable
import com.example.kidsapp.ui.components.floatingBobbing
import com.example.kidsapp.ui.components.shimmerShine

@Composable
fun AvatarScreen(navController: NavController) {
    var name by remember { mutableStateOf(UserProfile.name.value) }
    var selectedAvatar by remember { mutableStateOf<Int?>(UserProfile.avatarId.value) }
    var hasCustomPhoto by remember { mutableStateOf(!UserProfile.customAvatarUri.value.isNullOrBlank()) }

    // Photo Gallery Launcher for Real-time Photo Avatar
    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri ->
        if (uri != null) {
            UserProfile.customAvatarUri.value = uri.toString()
            hasCustomPhoto = true
        }
    }

    val backgroundGradient = Brush.verticalGradient(
        colors = listOf(Color(0xFF81D4FA), Color(0xFFE1F5FE), Color(0xFFB3E5FC))
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundGradient)
            .statusBarsPadding()
            .padding(20.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(12.dp))
        
        // Header with Floating Star Badge
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Icon(
                Icons.Default.Star,
                contentDescription = null,
                tint = Color(0xFFFFB300),
                modifier = Modifier
                    .size(32.dp)
                    .floatingBobbing(4f, 1500)
            )
            Spacer(modifier = Modifier.width(8.dp))
            AppText(
                text = "Choose 3D Avatar",
                fontSize = 28.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color(0xFF1A237E),
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.width(8.dp))
            Icon(
                Icons.Default.Star,
                contentDescription = null,
                tint = Color(0xFFFFB300),
                modifier = Modifier
                    .size(32.dp)
                    .floatingBobbing(-4f, 1500)
            )
        }

        Spacer(modifier = Modifier.height(4.dp))
        AppText(
            text = "Pick your favorite 3D friend or take a live photo selfie! ✨",
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = Color(0xFF0277BD),
            textAlign = TextAlign.Center
        )
        
        Spacer(modifier = Modifier.height(18.dp))

        // Real-Time Custom Photo Avatar Card with Shimmer
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .shimmerShine(Color.White.copy(alpha = 0.3f), 2500),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(68.dp)
                            .clip(CircleShape)
                            .background(Color(0xFFFFF9C4), CircleShape)
                            .border(3.dp, Color(0xFFFFB300), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        AvatarDisplay(modifier = Modifier.fillMaxSize())
                    }
                    Spacer(modifier = Modifier.width(14.dp))
                    Column {
                        AppText(
                            text = if (hasCustomPhoto) "Realtime Selfie Photo! 📸" else "Use Real Photo",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF1A237E)
                        )
                        AppText(
                            text = if (hasCustomPhoto) "Custom photo active!" else "Take or pick a live photo",
                            fontSize = 12.sp,
                            color = Color(0xFF0277BD)
                        )
                    }
                }

                Surface(
                    onClick = { photoPickerLauncher.launch("image/*") },
                    shape = RoundedCornerShape(16.dp),
                    color = Color(0xFF1565C0),
                    modifier = Modifier.height(44.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.CameraAlt, contentDescription = "Camera", tint = Color.White, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        AppText("Photo", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    }
                }
            }
        }
        
        Spacer(modifier = Modifier.height(20.dp))

        AppText(
            text = "Select a 3D Kid Character:",
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1A237E),
            modifier = Modifier.align(Alignment.Start)
        )
        
        Spacer(modifier = Modifier.height(14.dp))
        
        // 6 Animal & Kid Avatars
        val avatars = listOf(
            1 to "Boy",
            2 to "Girl",
            3 to "Lion",
            4 to "Panda",
            5 to "Rabbit",
            6 to "Fox"
        )

        val chunkedAvatars = avatars.chunked(3)
        chunkedAvatars.forEach { rowAvatars ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                rowAvatars.forEach { (id, title) ->
                    Box(modifier = Modifier.weight(1f)) {
                        AvatarSelectionItem(
                            id = id,
                            title = title,
                            isSelected = !hasCustomPhoto && selectedAvatar == id,
                            onClick = {
                                selectedAvatar = id
                                UserProfile.customAvatarUri.value = null
                                hasCustomPhoto = false
                            }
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
                unfocusedContainerColor = Color.White
            ),
            singleLine = true
        )
        
        Spacer(modifier = Modifier.height(20.dp))
        
        // Continue Button
        Surface(
            onClick = {
                if (name.isNotBlank()) {
                    UserProfile.name.value = name
                    if (!hasCustomPhoto && selectedAvatar != null) {
                        UserProfile.avatarId.value = selectedAvatar!!
                    }
                    navController.navigate("home")
                }
            },
            enabled = name.isNotBlank(),
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp),
            shape = RoundedCornerShape(30.dp),
            color = if (name.isNotBlank()) Color(0xFF9C27B0) else Color(0xFFBDBDBD)
        ) {
            Row(
                modifier = Modifier.fillMaxSize(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                AppText("Continue", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color.White)
                Spacer(modifier = Modifier.width(8.dp))
                Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = "Continue", tint = Color.White)
            }
        }
        
        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
fun AvatarSelectionItem(
    id: Int,
    title: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxWidth()
            .bouncyClickable(onClick = onClick)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1f)
                .clip(CircleShape)
                .background(if (isSelected) Color(0xFFFFF9C4) else Color.White)
                .border(
                    width = if (isSelected) 5.dp else 2.dp,
                    color = if (isSelected) Color(0xFFFFC107) else Color(0xFFE0E0E0),
                    shape = CircleShape
                )
                .padding(6.dp),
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
        Spacer(modifier = Modifier.height(6.dp))
        AppText(
            text = title,
            fontSize = 12.sp,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
            color = if (isSelected) Color(0xFF1565C0) else Color(0xFF424242),
            textAlign = TextAlign.Center,
            maxLines = 1
        )
    }
}

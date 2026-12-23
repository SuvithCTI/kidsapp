package com.example.kidsapp.ui.screens.splash

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.kidsapp.R
import com.example.kidsapp.ui.components.bouncyClickable

@Composable
fun SplashScreen(navController: NavController) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF81D4FA))
    ) {
        // Background Image
        Image(
            painter = painterResource(id = R.drawable.first_page),
            contentDescription = "Background",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.FillBounds
        )

        // Overlay UI
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Bottom
        ) {
            
            Button(
                onClick = { navController.navigate("language") },
                modifier = Modifier
                    .fillMaxWidth(0.9f)
                    .height(72.dp)
                    .bouncyClickable { navController.navigate("language") },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF9800)), 
                shape = RoundedCornerShape(36.dp),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 8.dp)
            ) {
                Text("Let's Start 🚀", fontSize = 24.sp, fontWeight = FontWeight.ExtraBold, color = Color.White)
                Spacer(modifier = Modifier.width(8.dp))
                Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = "Start", tint = Color.White)
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Page indicator dots
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Box(modifier = Modifier.size(10.dp).background(Color(0xFFFFCA28), CircleShape))
                Box(modifier = Modifier.size(10.dp).background(Color.White, CircleShape))
                Box(modifier = Modifier.size(10.dp).background(Color.White, CircleShape))
            }
            
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

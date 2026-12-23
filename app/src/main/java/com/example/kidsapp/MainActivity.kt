package com.example.kidsapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.kidsapp.ui.screens.avatar.AvatarScreen
import com.example.kidsapp.ui.screens.dashboard.ParentDashboardScreen
import com.example.kidsapp.ui.screens.home.HomeScreen
import com.example.kidsapp.ui.screens.language.LanguageScreen
import com.example.kidsapp.ui.screens.learn.AbcLettersScreen
import com.example.kidsapp.ui.screens.learn.AnimalsLearnScreen
import com.example.kidsapp.ui.screens.learn.BodyPartsLearnScreen
import com.example.kidsapp.ui.screens.learn.ColorsLearnScreen
import com.example.kidsapp.ui.screens.learn.FruitsLearnScreen
import com.example.kidsapp.ui.screens.learn.LearnScreen
import com.example.kidsapp.ui.screens.learn.NumbersLearnScreen
import com.example.kidsapp.ui.screens.learn.RhymesScreen
import com.example.kidsapp.ui.screens.learn.ShapesLearnScreen
import com.example.kidsapp.ui.screens.learn.StoriesScreen
import com.example.kidsapp.ui.screens.learn.TamilLettersScreen
import com.example.kidsapp.ui.screens.quiz.QuizScreen
import com.example.kidsapp.ui.screens.splash.SplashScreen
import com.example.kidsapp.ui.screens.game.AnimalWhackGameScreen
import com.example.kidsapp.ui.screens.game.BodyPartsGameScreen
import com.example.kidsapp.ui.screens.game.BubbleGameScreen
import com.example.kidsapp.ui.screens.game.ColorMatchGameScreen
import com.example.kidsapp.ui.screens.game.GamesHubScreen
import com.example.kidsapp.ui.screens.game.MathGameScreen
import com.example.kidsapp.ui.screens.game.MemoryGameScreen
import com.example.kidsapp.ui.screens.game.PianoGameScreen
import com.example.kidsapp.ui.screens.game.ShapeCatchGameScreen
import com.example.kidsapp.ui.theme.KidsAppTheme

import androidx.compose.runtime.mutableStateOf

// Simple global state for prototype purposes
object UserProfile {
    var name = mutableStateOf("Little Star")
    var age = mutableStateOf("")
    var avatarId = mutableStateOf(1)
    var customAvatarUri = mutableStateOf<String?>(null)
    var language = mutableStateOf("English")
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KidsAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    AppNavigation(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun AppNavigation(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    
    // Smooth transitions between screens
    NavHost(
        navController = navController, 
        startDestination = "splash", 
        modifier = modifier,
        enterTransition = { scaleIn(initialScale = 0.9f) + fadeIn(tween(300)) },
        exitTransition = { scaleOut(targetScale = 1.1f) + fadeOut(tween(300)) },
        popEnterTransition = { scaleIn(initialScale = 1.1f) + fadeIn(tween(300)) },
        popExitTransition = { scaleOut(targetScale = 0.9f) + fadeOut(tween(300)) }
    ) {
        composable("splash") { SplashScreen(navController) }
        composable("language") { LanguageScreen(navController) }
        composable("avatar") { AvatarScreen(navController) }
        composable("home") { HomeScreen(navController) }
        composable("learn") { LearnScreen(navController) }
        composable("abc_letters") { AbcLettersScreen(navController) }
        composable("tamil_letters") { TamilLettersScreen(navController) }
        composable("numbers_learn") { NumbersLearnScreen(navController) }
        composable("shapes_learn") { ShapesLearnScreen(navController) }
        composable("colors_learn") { ColorsLearnScreen(navController) }
        composable("fruits_learn") { FruitsLearnScreen(navController) }
        composable("animals_learn") { AnimalsLearnScreen(navController) }
        composable("body_parts_learn") { BodyPartsLearnScreen(navController) }
        composable("games_hub") { GamesHubScreen(navController) }
        composable("memory_game") { MemoryGameScreen(navController) }
        composable("piano_game") { PianoGameScreen(navController) }
        composable("math_game") { MathGameScreen(navController) }
        composable("quiz") { QuizScreen(navController) }
        composable("realtime_game") { BubbleGameScreen(navController) }
        composable("shape_game") { ShapeCatchGameScreen(navController) }
        composable("color_game") { ColorMatchGameScreen(navController) }
        composable("animal_game") { AnimalWhackGameScreen(navController) }
        composable("body_parts_game") { BodyPartsGameScreen(navController) }
        composable("rhymes") { RhymesScreen(navController) }
        composable("stories") { StoriesScreen(navController) }
        composable("dashboard") { ParentDashboardScreen(navController) }
    }
}

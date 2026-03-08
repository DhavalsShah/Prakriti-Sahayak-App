package com.prakriti.sahayak.presentation.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.prakriti.sahayak.data.remote.speech.SpeechRecognitionService
import com.prakriti.sahayak.data.remote.speech.TextToSpeechService
import com.prakriti.sahayak.presentation.ai.AIQueryScreen
import com.prakriti.sahayak.presentation.calculator.CalculatorScreen
import com.prakriti.sahayak.presentation.farm.MyFarmScreen
import com.prakriti.sahayak.presentation.onboarding.OnboardingScreen
import com.prakriti.sahayak.presentation.pest.PestDiseaseScreen
import com.prakriti.sahayak.presentation.tasks.DailyTasksScreen
import com.prakriti.sahayak.presentation.timeline.TimelineDashboardScreen

sealed class Screen(val route: String) {
    object Onboarding : Screen("onboarding")
    object Timeline : Screen("timeline")
    object Calculator : Screen("calculator")
    object AIQuery : Screen("ai_query")
    object MyFarm : Screen("my_farm")
    object DailyTasks : Screen("daily_tasks")
    object PestDisease : Screen("pest_disease")
}

@Composable
fun NavGraph(
    navController: NavHostController,
    speechRecognitionService: SpeechRecognitionService,
    textToSpeechService: TextToSpeechService
) {
    val currentRoute = navController.currentBackStackEntry?.destination?.route
    val showBottomBar = currentRoute != Screen.Onboarding.route
    
    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                BottomNavigationBar(navController = navController)
            }
        }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = Screen.Onboarding.route,
            modifier = if (showBottomBar) Modifier.padding(paddingValues) else Modifier
        ) {
            composable(Screen.Onboarding.route) {
                OnboardingScreen(
                    onComplete = { farmerProfile ->
                        // TODO: Save farmer profile to database
                        navController.navigate(Screen.Timeline.route) {
                            popUpTo(Screen.Onboarding.route) { inclusive = true }
                        }
                    }
                )
            }
            
            composable(Screen.Timeline.route) {
                TimelineDashboardScreen(
                    onNavigateToCalculator = {
                        navController.navigate(Screen.Calculator.route)
                    },
                    onNavigateToAI = {
                        navController.navigate(Screen.AIQuery.route)
                    }
                )
            }

            composable(Screen.Calculator.route) {
                CalculatorScreen(
                    onNavigateBack = {
                        navController.popBackStack()
                    }
                )
            }

            composable(Screen.AIQuery.route) {
                AIQueryScreen(
                    onNavigateBack = {
                        navController.popBackStack()
                    },
                    speechRecognitionService = speechRecognitionService,
                    textToSpeechService = textToSpeechService
                )
            }
            
            composable(Screen.MyFarm.route) {
                MyFarmScreen()
            }
            
            composable(Screen.DailyTasks.route) {
                DailyTasksScreen(
                    onNavigateBack = {
                        navController.popBackStack()
                    }
                )
            }
            
            composable(Screen.PestDisease.route) {
                PestDiseaseScreen(
                    onNavigateBack = {
                        navController.popBackStack()
                    }
                )
            }
        }
    }
}

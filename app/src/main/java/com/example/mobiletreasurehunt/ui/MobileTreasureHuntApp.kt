package com.example.mobiletreasurehunt

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.mobiletreasurehunt.ui.CountUpTimer
import com.example.mobiletreasurehunt.ui.CurrentTreasureLocationScreen
import com.example.mobiletreasurehunt.ui.MobileTreasureHuntEndScreen
import com.example.mobiletreasurehunt.ui.MobileTreasureHuntHomeScreen
import com.example.mobiletreasurehunt.ui.MobileTreasureHuntViewModel
// Assignment 7: Mobile Treasure Hunt
// Ronson Imfeld
// imfeldr@oregonstate.edu
// CS 492 Oregon State University
enum class TreasureHuntScreen{
    Homescreen,
    CurrentLocation,
    EndScreen
}

@Composable
fun MobileTreasureHuntApp(
    navController: NavHostController = rememberNavController(),
    modifier: Modifier = Modifier
) {
    val viewModel: MobileTreasureHuntViewModel = viewModel()
    val uiState by viewModel.uiState.collectAsState()
    val elapsedTime by viewModel.timerElapsedTime.collectAsState()

    Scaffold{ innerPadding ->
        Box(
            modifier = Modifier.padding(innerPadding),
            contentAlignment = Alignment.Center
        ) {

            Column() {
                CountUpTimer(
                    viewModel = viewModel

                )

                NavHost(
                    navController = navController,
                    startDestination = TreasureHuntScreen.Homescreen.name,
                    modifier = modifier.padding(innerPadding)
                ) {
                    composable(route = TreasureHuntScreen.Homescreen.name) {
                        MobileTreasureHuntHomeScreen(
                            viewModel = viewModel,
                            onStartHunt = {
                                viewModel.startHunt()
                                // Start the timer when the hunt begins
                                if (!viewModel.timerIsRunning.value) {
                                    viewModel.toggleTimer()
                                }
                                navController.navigate(TreasureHuntScreen.CurrentLocation.name)
                            },
                            onContinueHunt = {
                                navController.navigate(TreasureHuntScreen.CurrentLocation.name)
                            },
                            treasureHuntUiState = uiState
                        )
                    }
                    composable(route = TreasureHuntScreen.CurrentLocation.name) {
                        LaunchedEffect(uiState.huntComplete) {
                            if (uiState.huntComplete) {
                                navController.navigate(TreasureHuntScreen.EndScreen.name) {
                                    popUpTo(TreasureHuntScreen.Homescreen.name)
                                }
                            }
                        }

                        CurrentTreasureLocationScreen(
                            viewModel = viewModel,
                            onHintClick = { viewModel.showHint() },
                            onGuessClick = { targetLat, targetLon ->
                                if (viewModel.hasLocationPermission()) {
                                    try {
                                        viewModel.checkGuess(targetLat, targetLon)
                                    }
                                    catch (e: SecurityException)
                                    {

                                    }

                                }
                            },
                            onNextClick = { viewModel.nextLocation() },
                            onQuitClick = { 
                                viewModel.resetTimer()
                                navController.navigate(TreasureHuntScreen.Homescreen.name) {
                                    popUpTo(TreasureHuntScreen.Homescreen.name) { inclusive = true }
                                }
                            },
                            onDismissPopup = { viewModel.dismissIncorrectGuessPopup() }
                        )
                    }
                    composable(route = TreasureHuntScreen.EndScreen.name) {
                        MobileTreasureHuntEndScreen(
                            elapsedTime = elapsedTime,
                            onRestartClick = {
                                viewModel.resetTimer()
                                viewModel.startHunt()
                                navController.navigate(TreasureHuntScreen.Homescreen.name) {
                                    popUpTo(TreasureHuntScreen.Homescreen.name) { inclusive = true }
                                }
                            }
                        )
                    }
                }

            }
        }
    }
}

package com.example.mobiletreasurehunt.ui


import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier

// Assignment 7: Mobile Treasure Hunt
// Ronson Imfeld
// imfeldr@oregonstate.edu
// CS 492 Oregon State University
@Composable
fun CurrentTreasureLocationScreen(
    viewModel: MobileTreasureHuntViewModel,
    onHintClick: () -> Unit,
    onGuessClick: (Double, Double) -> Unit,
    onNextClick: () -> Unit,
    onDismissPopup: () -> Unit,
    onQuitClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsState()


    if (uiState.showLocation) { // if Location is found show location info content
        CurrentTreasureLocationFoundContent(
            uiState = uiState,
            onNextClick = onNextClick,
            modifier = modifier
        )
    } else {
        CurrentTreasureLocationContent( // else show location clue/hint content
            uiState = uiState,
            onHintClick = onHintClick,
            onGuessClick = onGuessClick,
            onDismissPopup = onDismissPopup,
            onQuitClick = onQuitClick,
            modifier = modifier
        )
    }
}

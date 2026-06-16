package com.example.mobiletreasurehunt.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
// Assignment 7: Mobile Treasure Hunt
// Ronson Imfeld
// imfeldr@oregonstate.edu
// CS 492 Oregon State University
@Composable
fun MobileTreasureHuntHomeScreen(
    viewModel: MobileTreasureHuntViewModel,
    onStartHunt: () -> Unit,
    onContinueHunt: () -> Unit,
    treasureHuntUiState: MobileTreasureHuntUiState,
    modifier: Modifier = Modifier
) {
    MobileTreasureHuntAppContent(
        viewModel = viewModel,
        treasureHuntUiState = treasureHuntUiState,
        onStartHunt = onStartHunt,
        onContinueHunt = onContinueHunt,
        modifier = modifier
    )
}

@Composable
fun MobileTreasureHuntAppContent(
    viewModel: MobileTreasureHuntViewModel,
    treasureHuntUiState: MobileTreasureHuntUiState,
    modifier: Modifier = Modifier,
    onStartHunt: () -> Unit,
    onContinueHunt: () -> Unit
) {
    MobileTreasureHuntHomeContent(
        viewModel = viewModel,
        treasureHuntUiState = treasureHuntUiState,
        onStartHunt = onStartHunt,
        onContinueHunt = onContinueHunt,
        modifier = modifier
    )
}

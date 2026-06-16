package com.example.mobiletreasurehunt.ui


import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

// Assignment 7: Mobile Treasure Hunt
// Ronson Imfeld
// imfeldr@oregonstate.edu
// CS 492 Oregon State University
@Composable
fun CurrentTreasureLocationContent(
    uiState: MobileTreasureHuntUiState,
    onHintClick: () -> Unit,
    onGuessClick: (Double, Double) -> Unit,
    onDismissPopup: () -> Unit,
    onQuitClick: () -> Unit,
    modifier: Modifier = Modifier
) {

    if (uiState.showIncorrectGuessPopup) {
        AlertDialog(
            onDismissRequest = onDismissPopup,
            title = { Text(text = "Incorrect Guess") },
            text = { Text(text = "You are not at the correct location yet. Keep searching! (You can click the 'Hint' button if you need another clue") },
            confirmButton = {
                Button(onClick = onDismissPopup) {
                    Text("OK")
                }
            }
        )
    }
    if (uiState.checkingLocation) {
        AlertDialog(
            onDismissRequest = onDismissPopup,
            title = { Text(text = "Checking Location") },
            text = { Text(text = "Checking Location... Please wait") },
            confirmButton = {
            }
        )
    }
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = "Location #${uiState.currentLocationIndex + 1}",
            style = MaterialTheme.typography.headlineMedium
        )

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.Center
        ) {
            OutlinedCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                val clue = uiState.currentLocation?.stringResourceClueId?.let { stringResource(it) } ?: "No clue available"
                Text(
                    text = clue,
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.padding(24.dp),
                    textAlign = TextAlign.Center
                )
            }

            if (uiState.showHint) {
                val hint = uiState.currentLocation?.stringResourceHintId?.let { stringResource(it) } ?: "No hint available"
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Hint: $hint",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.secondary,
                    modifier = Modifier.padding(horizontal = 16.dp),
                    textAlign = TextAlign.Center
                )
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(onClick = onQuitClick, enabled = !uiState.checkingLocation) {
                Text("Quit")
            }
            Button(enabled = !uiState.checkingLocation, onClick = onHintClick) {
                Text("Hint")
            }
            val targetLat = uiState.currentLocation?.stringResourceLatitudeId?.let { stringResource(it) } ?: "No guess available"
            val targetLon = uiState.currentLocation?.stringResourceLongitudeId?.let { stringResource(it) } ?: "No guess available"
            Button(enabled = !uiState.checkingLocation, onClick = { onGuessClick(targetLat.toDouble(), targetLon.toDouble()) }) {
                Text("Guess")
            }
        }
    }
}


@Composable
fun CurrentTreasureLocationFoundContent(
    uiState: MobileTreasureHuntUiState,
    onNextClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = "Location #${uiState.currentLocationIndex + 1} Found!",
            style = MaterialTheme.typography.headlineMedium
        )
        val name = uiState.currentLocation?.stringResourceNameId?.let { stringResource(it) } ?: "No name available"
        Text(
            text = name,
            style = MaterialTheme.typography.headlineMedium
        )
        if (uiState.currentLocationIndex == 3)
        {
            Text(
                text = "The treasure is so close you can smell it!",
                style = MaterialTheme.typography.headlineSmall

            )
        }
        else
        {
        Text(
            text = "Good job you are one step closer to the treasure!",
            style = MaterialTheme.typography.headlineSmall

        )
        }

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.Center
        ) {
            val image  = uiState.currentLocation?.imageResourceId?.let { painterResource(it) }
            Image(painter = image!!, contentDescription = null)
            Spacer(modifier = Modifier.height(16.dp))
            OutlinedCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                val description = uiState.currentLocation?.stringResourceDescriptionId?.let { stringResource(it) } ?: "No description available"
                Text(
                    text = description,
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.padding(24.dp),
                    textAlign = TextAlign.Center
                )
            }


        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {

            Button(onClick = onNextClick) {
                Text("Next")
            }
        }
    }
}

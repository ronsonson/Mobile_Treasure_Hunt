package com.example.mobiletreasurehunt.ui

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat

// Assignment 7: Mobile Treasure Hunt
// Ronson Imfeld
// imfeldr@oregonstate.edu
// CS 492 Oregon State University
@Composable
fun MobileTreasureHuntHomeContent(
    viewModel: MobileTreasureHuntViewModel,
    treasureHuntUiState: MobileTreasureHuntUiState,
    modifier: Modifier = Modifier,
    onStartHunt: () -> Unit,
    onContinueHunt: () -> Unit
) {
    val context = LocalContext.current
    val permission = Manifest.permission.ACCESS_FINE_LOCATION

    val launcher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {

            onStartHunt()
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Treasure Hunt!",
            style = MaterialTheme.typography.headlineLarge
        )
        Spacer(modifier = Modifier.height(32.dp))
        Text(text = "This is a treasure hunt game where you will be given a series of clues and optional hints to guide you to target locations. " +
                "When you think you are at the correct location hit the 'guess' button to see if you are. Upon finding the correct location you will learn a little about " +
                "that location and receive a clue to the next location in the hunt. Good luck! \n NOTE: This app requires location permissions to work. You will be prompted for location permissions " +
                "upon clicking the start button.")
        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                when (PackageManager.PERMISSION_GRANTED) {
                    ContextCompat.checkSelfPermission(context, permission) -> {
                        onStartHunt()
                    }
                    else -> {
                        launcher.launch(permission)
                    }
                }
            }
        ) {
            Text(text = "Start Hunt")
        }
    }
}

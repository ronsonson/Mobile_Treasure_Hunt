package com.example.mobiletreasurehunt.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.mobiletreasurehunt.R
// Assignment 7: Mobile Treasure Hunt
// Ronson Imfeld
// imfeldr@oregonstate.edu
// CS 492 Oregon State University
@Composable
fun MobileTreasureHuntEndScreen(
    elapsedTime: Long, // time in ms
    modifier: Modifier = Modifier,
    onRestartClick: () -> Unit
) {
    val seconds = elapsedTime / 1000 // convert to seconds
    val minutes = seconds / 60
    val remainingSeconds = seconds % 60
    val timeString = if (minutes > 0) "${minutes}m ${remainingSeconds}s" else "${remainingSeconds}s"

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Congratulations!",
            style = MaterialTheme.typography.headlineLarge
        )
        Text(
            text = "You've found the treasure!",
            style = MaterialTheme.typography.headlineSmall
        )
        Text(
            text = "You completed the hunt in $timeString!",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.primary
        )
        
        Spacer(modifier = Modifier.height(24.dp))
        
        Image(
            painter = painterResource(id = R.drawable.lowell_recreation_area),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .padding(bottom = 16.dp),

        )

        Text(
            text = "Now have some fun in the sun! Go for a swim, try your luck fishing, play a game of basketball, or just relax by the lake!",
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.bodyLarge
        )
        
        Spacer(modifier = Modifier.height(32.dp))
        
        Button(onClick = onRestartClick) {
            Text(text = "Restart Hunt")
        }
    }
}

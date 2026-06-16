package com.example.mobiletreasurehunt.ui

import com.example.mobiletreasurehunt.data.Datasource
import com.example.mobiletreasurehunt.model.TreasureLocation
// Assignment 7: Mobile Treasure Hunt
// Ronson Imfeld
// imfeldr@oregonstate.edu
// CS 492 Oregon State University
data class MobileTreasureHuntUiState (
    val currentLocation: TreasureLocation? = null,
    val locations: List<TreasureLocation> = Datasource().loadLocations(),
    val currentLocationIndex: Int = 0,
    val showHint : Boolean = false,
    val showClue : Boolean = false,
    val showLocation : Boolean = false,
    val huntComplete : Boolean = false,
    val guessCorrect: Boolean = false,
    val timerPaused: Boolean = true,
    val locationPermissions : Boolean = false,
    val checkingLocation : Boolean = false,
    val showIncorrectGuessPopup: Boolean = false
)

package com.example.mobiletreasurehunt.ui

import android.Manifest
import android.app.Application
import android.content.pm.PackageManager
import android.location.Location
import androidx.annotation.RequiresPermission
import androidx.core.content.ContextCompat
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.math.*

// Assignment 7: Mobile Treasure Hunt
// Ronson Imfeld
// imfeldr@oregonstate.edu
// CS 492 Oregon State University
private const val MAXIMUM_DISTANCE_FROM_LOCATION = 0.06; // Distance for checking proximity to target locations in km


class MobileTreasureHuntViewModel(application: Application) : AndroidViewModel(application) {
    private val _uiState = MutableStateFlow(MobileTreasureHuntUiState())
    val uiState: StateFlow<MobileTreasureHuntUiState> = _uiState
    private val fusedLocationClient = LocationServices.getFusedLocationProviderClient(application)


    // Count up timer logic
    private val elapsedTime = MutableStateFlow(0L) // milliseconds
    val timerElapsedTime: StateFlow<Long> = elapsedTime.asStateFlow()
    private val isRunning = MutableStateFlow(false)
    val timerIsRunning: StateFlow<Boolean> = isRunning.asStateFlow()
    private var startTime: Long = 0

    fun toggleTimer() {
        if (isRunning.value) {
            isRunning.value = false
        } else {
            startTime = System.currentTimeMillis() - elapsedTime.value
            isRunning.value = true
            viewModelScope.launch {
                while (isRunning.value && !_uiState.value.timerPaused) {
                    elapsedTime.value = System.currentTimeMillis() - startTime
                    delay(1000L) // Update every 1000ms
                }
            }
        }
    }

    fun resetTimer() {
        isRunning.value = false
        elapsedTime.value = 0L
        startTime = 0
    }



    // Haversine Formula for location calculation


    // Function to calculate the distance between two locations using the Haversine formula
    fun calculateDistance(lat1: Double, lon1: Double, lat2: Double, lon2: Double): Double {
        val EARTH_RADIUS_KM = 6371.0
        val dLat = Math.toRadians(lat2 - lat1)
        val dLon = Math.toRadians(lon2 - lon1)

        val a = sin(dLat / 2).pow(2) +
                cos(Math.toRadians(lat1)) * cos(Math.toRadians(lat2)) *
                sin(dLon / 2).pow(2)

        val c = 2 * atan2(sqrt(a), sqrt(1 - a))

        // Return distance in kilometers
        return EARTH_RADIUS_KM * c
    }

    fun startHunt() {
        _uiState.update {
            it.copy(
                currentLocation = it.locations.first(),
                currentLocationIndex = 0,
                showHint = false,
                showClue = false,
                showLocation = false,
                huntComplete = false,
                timerPaused = false,
                locationPermissions = true

            )
        }
    }
    fun showHint() {
        _uiState.update {
            it.copy(
                showHint = true
            )
        }
    }
    fun nextLocation() {
        _uiState.update { currentState ->
            val nextIndex = currentState.currentLocationIndex + 1
            if (nextIndex < currentState.locations.size) {
                currentState.copy(
                    showHint = false,
                    showClue = true,
                    currentLocationIndex = nextIndex,
                    currentLocation = currentState.locations[nextIndex],
                    showLocation = false,
                    timerPaused = false
                )
            }
            else {
                currentState.copy(
                    huntComplete = true,

                    )
            }
        }
        if (!_uiState.value.huntComplete)
        {
            toggleTimer()
        }
    }

    fun dismissIncorrectGuessPopup() {
        _uiState.update {
            it.copy(showIncorrectGuessPopup = false)
        }
    }

    fun onQuitClick()
    {
        _uiState.update {
            it.copy(
                currentLocation = null,
                currentLocationIndex = 0,
                showHint = false,
                showClue = false,
                showLocation = false,
                huntComplete = false,
                timerPaused = true,
                checkingLocation = false,
                showIncorrectGuessPopup = false,


                )
        }

    }

    fun hasLocationPermission(): Boolean {
        return ContextCompat.checkSelfPermission(
            getApplication(),
            Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED || ContextCompat.checkSelfPermission(
            getApplication(),
            Manifest.permission.ACCESS_COARSE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED
    }


    fun checkGuess(targetLat: Double, targetLon: Double)
    {



            _uiState.update {
                it.copy(checkingLocation = true)
            }

            try {
                fusedLocationClient.getCurrentLocation(
                    Priority.PRIORITY_HIGH_ACCURACY,
                    null
                ).addOnSuccessListener { loc: Location? ->

                    if (loc != null) {
                        val distance = calculateDistance(
                            loc.latitude,
                            loc.longitude,
                            targetLat,
                            targetLon
                        )

                        if (distance <= MAXIMUM_DISTANCE_FROM_LOCATION) {
                            _uiState.update {
                                it.copy(
                                    showLocation = true,
                                    timerPaused = true,
                                    checkingLocation = false
                                )
                            }
                            toggleTimer()
                        } else {
                            _uiState.update {
                                it.copy(showIncorrectGuessPopup = true, checkingLocation = false)
                            }


                        }
                    }
                }


            } catch (e: SecurityException) {
                _uiState.update {
                    it.copy(checkingLocation = false)
                }
            }


    }


}

package com.example.mobiletreasurehunt.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
// Assignment 7: Mobile Treasure Hunt
// Ronson Imfeld
// imfeldr@oregonstate.edu
// CS 492 Oregon State University
data class TreasureLocation (
    @StringRes val stringResourceNameId: Int,
    @StringRes val stringResourceDescriptionId: Int,
    @StringRes val stringResourceLatitudeId: Int,
    @StringRes val stringResourceLongitudeId: Int,
    @StringRes val stringResourceHintId: Int,
    @StringRes val stringResourceClueId: Int,
    @DrawableRes val imageResourceId: Int
)

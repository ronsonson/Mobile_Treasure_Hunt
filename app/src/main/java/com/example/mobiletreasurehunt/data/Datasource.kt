package com.example.mobiletreasurehunt.data

import com.example.mobiletreasurehunt.R
import com.example.mobiletreasurehunt.model.TreasureLocation
// Assignment 7: Mobile Treasure Hunt
// Ronson Imfeld
// imfeldr@oregonstate.edu
// CS 492 Oregon State University
class Datasource() {

    fun loadLocations(): List<TreasureLocation>
    {
        return listOf<TreasureLocation>(
            TreasureLocation( R.string.TreasureLocation_1, R.string.Location_1_Description, R.string.Location_1_Latitude, R.string.Location_1_Longitude, R.string.Location_1_Hint, R.string.Location_1_Clue, R.drawable.ic_launcher_foreground),
            TreasureLocation( R.string.TreasureLocation_2, R.string.Location_2_Description, R.string.Location_2_Latitude, R.string.Location_2_Longitude, R.string.Location_2_Hint, R.string.Location_2_Clue, R.drawable.ic_launcher_foreground),
            TreasureLocation( R.string.TreasureLocation_3, R.string.Location_3_Description, R.string.Location_3_Latitude, R.string.Location_3_Longitude, R.string.Location_3_Hint, R.string.Location_3_Clue, R.drawable.ic_launcher_foreground),
            TreasureLocation( R.string.TreasureLocation_4, R.string.Location_4_Description, R.string.Location_4_Latitude, R.string.Location_4_Longitude, R.string.Location_4_Hint, R.string.Location_4_Clue, R.drawable.ic_launcher_foreground),

        )

    }
}
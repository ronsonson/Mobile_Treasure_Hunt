# Mobile Treasure Hunt

An Android mobile application developed with Kotlin and Jetpack compose. 
This project was made as a final project for my Android Development class at Oregon State University. 

# Steps to run

After cloning the repo the project needs to have its string resources provided in the app/src/main/res/values/strings.xml file. In this file you will find the definitions for various string resources used accross the project. 
Replace these placholder values with locations and clues custom to your treasure hunt. In this file you will also need to provide the longitude and latitude of the locations pertinent to your treasure hunt. 
This is used to determine if a user has made it to the location. In the app/src/main/res/drawables folder you can place image resources for the application to use and display in the treasure hunt. 
Currently it just uses default android images as placeholders. You can adjust the proximity required for a user to be recognized as in the current location in the MobileTreasureHuntViewModel file by
adjusting the constant MAXIMUM_DISTANCE_FROM_LOCATION. This is used in the calculation along with the treasure hunt location's coordinates to determine if a user is at a location. By default this constant is set to 0.6 and is measured in kilometers.

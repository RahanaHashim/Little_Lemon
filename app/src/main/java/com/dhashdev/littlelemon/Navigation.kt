package com.dhashdev.littlelemon

// Sealed class keeps all route strings in one place
sealed class Destinations(val route:String) {
    object OnBoarding : Destinations("onboarding")
    object Home : Destinations("home")
    object Profile : Destinations("profile")
}
package com.dhashdev.littlelemon

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

@Composable
fun NavigationComposable(navController: NavHostController, isLoggedIn: Boolean) {

    // Decide start destination based on login state
    val startDestination = if(isLoggedIn) Destinations.Home.route
                            else Destinations.OnBoarding.route

    NavHost(navController = navController, startDestination = startDestination){
        composable(Destinations.OnBoarding.route){
            Onboarding { firstName, lastName, email ->
                navController.navigate(Destinations.Home.route){
                    popUpTo(Destinations.OnBoarding.route){inclusive = true}
                }
            }
        }
        composable(Destinations.Home.route) {
            Home(
                onNavigateToProfile = {
                    navController.navigate(Destinations.Profile.route)
                }
            )
        }
        composable(Destinations.Profile.route) {
            Profile(
                onLogout = {
                    navController.navigate(Destinations.OnBoarding.route) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }
    }
}

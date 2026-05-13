package com.example.gokulahealth

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            val navController = rememberNavController()

            NavHost(
                navController = navController,
                startDestination = "home"
            ) {

                composable("home") {
                    HomeScreen(navController)
                }

                composable("register") {
                    RegisterCowScreen(navController)
                }

                composable("milk") {
                    MilkDiaryScreen(navController)
                }

                composable("vaccination") {
                    VaccinationScreen(navController)
                }

                composable("yield") {
                    YieldGraphScreen(navController)
                }

                composable("records") {
                    CattleRecordsScreen(navController)
                }

                composable("profile") {
                    FarmerProfileScreen(navController)
                }
            }
        }
    }
}
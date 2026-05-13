package com.example.gokulahealth

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

@Composable
fun MilkDiaryScreen(navController: NavHostController) {

    var morningMilk by remember { mutableStateOf("") }
    var eveningMilk by remember { mutableStateOf("") }
    var totalMilk by remember { mutableStateOf("") }

    Column(

        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),

        horizontalAlignment = Alignment.CenterHorizontally

    ) {

        Button(
            onClick = {
                navController.popBackStack()
            }
        ) {
            Text(text = "Back")
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Milk Diary",
            fontSize = 28.sp
        )

        Spacer(modifier = Modifier.height(30.dp))

        OutlinedTextField(
            value = morningMilk,
            onValueChange = {
                morningMilk = it
            },
            label = {
                Text("Morning Milk (Liters)")
            }
        )

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = eveningMilk,
            onValueChange = {
                eveningMilk = it
            },
            label = {
                Text("Evening Milk (Liters)")
            }
        )

        Spacer(modifier = Modifier.height(30.dp))

        Button(

            onClick = {

                val morning = morningMilk.toDoubleOrNull() ?: 0.0
                val evening = eveningMilk.toDoubleOrNull() ?: 0.0

                totalMilk = "Total Milk Yield: ${morning + evening} Liters"

            },

            modifier = Modifier.fillMaxWidth()

        ) {

            Text(text = "Calculate Total")

        }

        Spacer(modifier = Modifier.height(30.dp))

        Text(
            text = totalMilk,
            fontSize = 20.sp
        )

    }
}
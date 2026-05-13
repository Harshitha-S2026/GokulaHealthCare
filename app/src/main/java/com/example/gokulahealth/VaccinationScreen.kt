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
fun VaccinationScreen(navController: NavHostController) {

    var vaccineStatus by remember {
        mutableStateOf("")
    }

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
            text = "💉 Vaccination Alert",
            fontSize = 28.sp
        )

        Spacer(modifier = Modifier.height(30.dp))

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {

            Column(
                modifier = Modifier.padding(20.dp)
            ) {

                Text(
                    text = "Upcoming Vaccinations",
                    fontSize = 22.sp
                )

                Spacer(modifier = Modifier.height(20.dp))

                Text(text = "• FMD Vaccine - 10 May")
                Spacer(modifier = Modifier.height(10.dp))

                Text(text = "• Brucellosis Vaccine - 18 May")
                Spacer(modifier = Modifier.height(10.dp))

                Text(text = "• Deworming - 25 May")

            }

        }

        Spacer(modifier = Modifier.height(30.dp))

        Button(

            onClick = {

                vaccineStatus =
                    "Vaccination Reminder Saved Successfully"

            },

            modifier = Modifier.fillMaxWidth()

        ) {

            Text(text = "Save Reminder")

        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = vaccineStatus,
            fontSize = 18.sp
        )

    }
}
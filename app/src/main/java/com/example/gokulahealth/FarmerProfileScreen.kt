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
fun FarmerProfileScreen(navController: NavHostController) {

    var farmerName by remember { mutableStateOf("") }
    var village by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var cattleCount by remember { mutableStateOf("") }
    var savedMessage by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),

        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                navController.popBackStack()
            }
        ) {
            Text("Back")
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Farmer Profile",
            fontSize = 26.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = farmerName,
            onValueChange = { farmerName = it },
            label = { Text("Farmer Name") }
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = village,
            onValueChange = { village = it },
            label = { Text("Village") }
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = phone,
            onValueChange = { phone = it },
            label = { Text("Phone Number") }
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = cattleCount,
            onValueChange = { cattleCount = it },
            label = { Text("Total Cattle") }
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {

                savedMessage =
                    "Profile Saved\n" +
                            "Name: $farmerName\n" +
                            "Village: $village\n" +
                            "Phone: $phone\n" +
                            "Total Cattle: $cattleCount"
            },

            modifier = Modifier.fillMaxWidth()

        ) {

            Text("Save Profile")

        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = savedMessage,
            fontSize = 18.sp
        )
    }
}
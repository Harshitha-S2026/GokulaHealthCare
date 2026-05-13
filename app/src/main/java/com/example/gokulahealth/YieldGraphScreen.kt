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
fun YieldGraphScreen(navController: NavHostController) {

    var milk1 by remember { mutableStateOf("") }
    var milk2 by remember { mutableStateOf("") }
    var milk3 by remember { mutableStateOf("") }

    var average by remember { mutableStateOf("") }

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
            Text(text = "Back")
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Milk Yield Analysis",
            fontSize = 26.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = milk1,
            onValueChange = { milk1 = it },
            label = { Text("Day 1 Milk") }
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = milk2,
            onValueChange = { milk2 = it },
            label = { Text("Day 2 Milk") }
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = milk3,
            onValueChange = { milk3 = it },
            label = { Text("Day 3 Milk") }
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {

                val total =
                    milk1.toInt() +
                            milk2.toInt() +
                            milk3.toInt()

                val avg = total / 3

                average =
                    "Average Milk Yield = $avg Liters"

            },
            modifier = Modifier.fillMaxWidth()
        ) {

            Text(text = "Calculate Average")

        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = average,
            fontSize = 20.sp
        )
    }
}
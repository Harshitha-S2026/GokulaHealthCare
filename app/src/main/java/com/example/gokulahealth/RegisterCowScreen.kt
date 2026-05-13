package com.example.gokulahealth

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

@Composable
fun RegisterCowScreen(navController: NavHostController) {

    var cowName by remember { mutableStateOf("") }
    var earTag by remember { mutableStateOf("") }
    var breed by remember { mutableStateOf("") }
    var age by remember { mutableStateOf("") }
    var savedMessage by remember { mutableStateOf("") }

    Column(

        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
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
            text = "Register Cow",
            fontSize = 26.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = cowName,
            onValueChange = { cowName = it },
            label = { Text("Cow Name") }
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = earTag,
            onValueChange = { earTag = it },
            label = { Text("Ear Tag ID") }
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = breed,
            onValueChange = { breed = it },
            label = { Text("Breed") }
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = age,
            onValueChange = { age = it },
            label = { Text("Age") }
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {

                savedMessage =
                    "Cow Registered: $cowName | Tag: $earTag"

            },
            modifier = Modifier.fillMaxWidth()
        ) {

            Text(text = "Save Cow")

        }

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = savedMessage,
            fontSize = 18.sp,
            modifier = Modifier.padding(top = 10.dp)
        )
    }
}
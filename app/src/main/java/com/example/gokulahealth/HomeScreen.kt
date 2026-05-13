package com.example.gokulahealth

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

@Composable
fun HomeScreen(navController: NavHostController) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F2F7))
            .padding(20.dp),

        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(30.dp))

        Text(
            text = "Gokula Health Dashboard",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(30.dp))

        DashboardCard("🐄 Register Cow") {
            navController.navigate("register")
        }

        DashboardCard("🥛 Milk Diary") {
            navController.navigate("milk")
        }

        DashboardCard("💉 Vaccination Alert") {
            navController.navigate("vaccination")
        }

        DashboardCard("📈 Yield Graph") {
            navController.navigate("yield")
        }

        DashboardCard("📋 Cattle Records") {
            navController.navigate("records")
        }

        DashboardCard("👨‍🌾 Farmer Profile") {
            navController.navigate("profile")
        }
    }
}

@Composable
fun DashboardCard(
    title: String,
    onClick: () -> Unit
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp)
            .padding(vertical = 10.dp)
            .clickable {
                onClick()
            },

        shape = RoundedCornerShape(20.dp),

        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFE8E1EA)
        )
    ) {

        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.CenterStart
        ) {

            Text(
                text = title,
                fontSize = 24.sp,
                modifier = Modifier.padding(start = 25.dp)
            )
        }
    }
}
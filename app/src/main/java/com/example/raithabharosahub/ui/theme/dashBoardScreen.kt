package com.example.raithabharosahub.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.raithabharosahub.utils.DataGenerator
import com.example.raithabharosahub.viewmodel.FarmViewModel

@Composable
fun DashboardScreen(viewModel: FarmViewModel) {

    val moisture = DataGenerator.generateMoisture()
    val temperature = DataGenerator.generateTemperature()

    val status by viewModel.status.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),

        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Raitha-Bharosa Hub",
            fontSize = 28.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Crop: Ragi",
            fontSize = 22.sp
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Moisture Level: $moisture%",
            fontSize = 22.sp
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Temperature: $temperature°C",
            fontSize = 22.sp
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Sowing Index: 78%",
            fontSize = 22.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                viewModel.checkSoil(moisture)
            }
        ) {
            Text("Check Sowing")
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = status,
            fontSize = 20.sp,
            color =
                if (status == "Good for sowing")
                    Color.Green
                else
                    Color.Red
        )
    }
}
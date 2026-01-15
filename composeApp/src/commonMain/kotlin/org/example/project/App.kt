package org.example.project

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import org.jetbrains.compose.ui.tooling.preview.Preview
import kotlin.math.roundToInt

@Composable
@Preview
fun App(locationClient: LocationClient) {
    MaterialTheme {
        val viewModel = viewModel {
            RunningViewModel(locationClient)
        }
        val location by viewModel.location.collectAsState()
        val totalDistance by viewModel.totalDistanceMeters.collectAsState()
        val seconds by viewModel.elapsedSeconds.collectAsState()
        val isRunning by viewModel.isRunning.collectAsState()

        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "\uD83C\uDFC3 러닝 트래커",
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(32.dp))

            Text(
                text = TimeFormatter.format(seconds),
                style = MaterialTheme.typography.headlineLarge,
            )

            val km = totalDistance / 1000.0
            Text(
                text = "${(km * 100).roundToInt() / 100.0} km",
                style = MaterialTheme.typography.headlineLarge,
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = { viewModel.toggleRun() },
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isRunning) Color.Red else Color.Green,
                    contentColor = Color.White,
                ),
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = if (isRunning) "일시 정지 (Pause)" else "시작 (Start)",
                    style = MaterialTheme.typography.headlineSmall
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            if (location != null)
                Text(
                    text = "(${location?.latitute}, ${location?.longitude})",
                    style = MaterialTheme.typography.labelMedium
                )
        }
    }
}
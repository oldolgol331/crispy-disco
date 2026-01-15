package org.example.project

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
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

        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "\uD83C\uDFC3 러닝 트래커",
                style = MaterialTheme.typography.headlineMedium
            )

            Text(
                text = TimeFormatter.format(seconds),
                style = MaterialTheme.typography.headlineLarge,
                modifier = Modifier.padding(16.dp)
            )

            val km = totalDistance / 1000.0
            Text(
                text = "${(km * 100).roundToInt() / 100.0} km",
                style = MaterialTheme.typography.headlineLarge,
                color = Color.Gray
            )

            if (location != null)
                Text(
                    text = "(${location?.latitute}, ${location?.longitude})",
                    style = MaterialTheme.typography.labelMedium
                )
            else
                Text(
                    text = "GPS 수신 중...",
                    style = MaterialTheme.typography.labelMedium,
                )
        }
    }
}
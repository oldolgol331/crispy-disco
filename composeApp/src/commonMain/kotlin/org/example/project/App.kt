package org.example.project

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun App(locationClient: LocationClient) {
    MaterialTheme {
        val viewModel = viewModel {
            RunningViewModel(locationClient)
        }

        val location by viewModel.location.collectAsState()

        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "\uD83C\uDFC3 러닝 트래커",
                style = MaterialTheme.typography.headlineLarge
            )

            if (location != null) {
                Text("위도: ${location?.latitute}")
                Text("경도: ${location?.longitude}")
            } else
                Text("GPS 신호를 찾는 중...")
        }
    }
}
package org.example.project

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.MapUiSettings
import com.google.maps.android.compose.Polyline
import com.google.maps.android.compose.rememberCameraPositionState

/**
 * PackageName : org.example.project
 * FileName    : RunningMap
 * Author      : oldolgol331
 * Date        : 26. 1. 15.
 * Description :
 * =====================================================================================================================
 * DATE          AUTHOR               DESCRIPTION
 * ---------------------------------------------------------------------------------------------------------------------
 * 26. 1. 15.    oldolgol331          Initial creation
 */
@Composable
actual fun RunningMap(
    modifier: Modifier,
    pathPoints: List<LocationModel>
) {
    val cameraPositionState = rememberCameraPositionState()

    LaunchedEffect(pathPoints) {
        if (pathPoints.isNotEmpty()) {
            val lastPoint = pathPoints.last()
            cameraPositionState.animate(
                CameraUpdateFactory.newLatLngZoom(
                    LatLng(lastPoint.latitute, lastPoint.longitude),
                    17f
                )
            )
        }
    }

    GoogleMap(
        modifier = modifier,
        cameraPositionState = cameraPositionState,
        uiSettings = MapUiSettings(zoomControlsEnabled = false)
    ) {
        val latLngList = pathPoints.map { LatLng(it.latitute, it.longitude) }

        Polyline(
            points = latLngList,
            color = Color.Red,
            width = 15f
        )
    }
}
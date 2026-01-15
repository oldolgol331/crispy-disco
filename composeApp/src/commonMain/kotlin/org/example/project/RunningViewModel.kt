package org.example.project

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * PackageName : org.example.project
 * FileName    : RunningViewModel
 * Author      : oldolgol331
 * Date        : 26. 1. 15.
 * Description :
 * =====================================================================================================================
 * DATE          AUTHOR               DESCRIPTION
 * ---------------------------------------------------------------------------------------------------------------------
 * 26. 1. 15.    oldolgol331          Initial creation
 */
class RunningViewModel(
    private val locationClient: LocationClient
) : ViewModel() {

    private val _location = MutableStateFlow<LocationModel?>(null)
    val location = _location.asStateFlow()

    private val _totalDistanceMeters = MutableStateFlow(0.0)
    val totalDistanceMeters = _totalDistanceMeters.asStateFlow()

    private val _elapsedSeconds = MutableStateFlow(0L)
    val elapsedSeconds = _elapsedSeconds.asStateFlow()

    private val _isRunning = MutableStateFlow(false)
    val isRunning = _isRunning.asStateFlow()

    private val _pathPoints = MutableStateFlow<List<LocationModel>>(emptyList())
    val pathPoints = _pathPoints.asStateFlow()

    init {
        startTrackingLoops()
    }

    fun toggleRun() {
        _isRunning.value = !_isRunning.value
    }

    private fun startTrackingLoops() {
        viewModelScope.launch {
            locationClient.getLocationUpdates().collect { newLocation ->
                if (_isRunning.value) {
                    val currentLocation = _location.value
                    if (currentLocation != null) {
                        val distance = DistanceCalculator.calculateDistance(
                            currentLocation.latitute, currentLocation.longitude,
                            newLocation.latitute, newLocation.longitude
                        )
                        if (distance > 1.0)
                            _totalDistanceMeters.value += distance
                    }
                    val currentList = _pathPoints.value.toMutableList()
                    currentList.add(newLocation)
                    _pathPoints.value = currentList
                }
                _location.value = newLocation
            }
        }

        viewModelScope.launch {
            while (true) {
                delay(1000L)
                if (_isRunning.value)
                    _elapsedSeconds.value += 1L
            }
        }
    }

}
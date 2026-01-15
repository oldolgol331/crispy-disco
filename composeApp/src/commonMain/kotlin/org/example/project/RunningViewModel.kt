package org.example.project

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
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

    init {
        startTracking()
    }

    private fun startTracking() {
        viewModelScope.launch {
            locationClient.getLocationUpdates().collect { newLocation ->
                _location.value = newLocation
                println("위치 업데이트: ${newLocation.latitute}, ${newLocation.longitude}")
            }
        }
    }

}
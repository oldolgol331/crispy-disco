package org.example.project

import kotlinx.coroutines.flow.Flow

/**
 * PackageName : org.example.project
 * FileName    : LocationClient
 * Author      : oldolgol331
 * Date        : 26. 1. 15.
 * Description :
 * =====================================================================================================================
 * DATE          AUTHOR               DESCRIPTION
 * ---------------------------------------------------------------------------------------------------------------------
 * 26. 1. 15.    oldolgol331          Initial creation
 */
interface LocationClient {
    fun getLocationUpdates(): Flow<LocationModel>
    class LocationException(message: String) : Exception(message)
}
package org.example.project

import kotlin.math.*

/**
 * PackageName : org.example.project
 * FileName    : DistanceCalculator
 * Author      : oldolgol331
 * Date        : 26. 1. 15.
 * Description :
 * =====================================================================================================================
 * DATE          AUTHOR               DESCRIPTION
 * ---------------------------------------------------------------------------------------------------------------------
 * 26. 1. 15.    oldolgol331          Initial creation
 */
object DistanceCalculator {

    private const val EARTH_RADIUS_METERS = 6371000.0

    fun calculateDistance(
        lat1: Double, lon1: Double,
        lat2: Double, lon2: Double
    ): Double {
        val dLat = toRadians(lat2 - lat1)
        val dLon = toRadians(lon2 - lon1)

        val a = sin(dLat / 2).pow(2) + cos(toRadians(lat1)) * cos(toRadians(lat2)) * sin(dLon / 2).pow(2)
        val c = 2 * atan2(sqrt(a), sqrt(1 - a))

        return EARTH_RADIUS_METERS * c
    }

    private fun toRadians(deg: Double) = deg / 180.0 * PI

}
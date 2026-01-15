package org.example.project

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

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
expect fun RunningMap(
    modifier: Modifier = Modifier,
    pathPoints: List<LocationModel>
)
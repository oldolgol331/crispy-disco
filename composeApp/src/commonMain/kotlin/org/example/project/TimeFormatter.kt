package org.example.project

/**
 * PackageName : org.example.project
 * FileName    : TimeFormatter
 * Author      : oldolgol331
 * Date        : 26. 1. 15.
 * Description :
 * =====================================================================================================================
 * DATE          AUTHOR               DESCRIPTION
 * ---------------------------------------------------------------------------------------------------------------------
 * 26. 1. 15.    oldolgol331          Initial creation
 */
object TimeFormatter {
    fun format(seconds: Long): String {
        val hours = seconds / 3600
        val minutes = (seconds % 3600) / 60
        val remainingSeconds = seconds % 60

        return "${hours.toString().padStart(2, '0')}:" +
                "${minutes.toString().padStart(2, '0')}:" +
                "${remainingSeconds.toString().padStart(2, '0')}"
    }
}
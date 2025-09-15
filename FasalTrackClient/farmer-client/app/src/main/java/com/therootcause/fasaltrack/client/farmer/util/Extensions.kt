package com.therootcause.fasaltrack.client.farmer.util

fun String.toTitleCase(): String {
    return split(" ").joinToString(" ") {
        this.lowercase().replaceFirstChar { char ->
            if (char.isLowerCase()) char.titlecase() else char.toString()
        }
    }
}
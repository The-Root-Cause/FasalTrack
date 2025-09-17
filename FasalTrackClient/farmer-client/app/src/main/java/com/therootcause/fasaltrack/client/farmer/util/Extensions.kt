package com.therootcause.fasaltrack.client.farmer.util

import java.math.BigDecimal

fun String.toTitleCase(): String {
    return split(" ").joinToString(" ") {
        this.lowercase().replaceFirstChar { char ->
            if (char.isLowerCase()) char.titlecase() else char.toString()
        }
    }
}


val String.bd : BigDecimal
    get() = BigDecimal(this)
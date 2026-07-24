package com.example.greentasty.uikit.foundation.palette

private const val HASH_MULTIPLIER = 31
private const val HUE_RANGE = 360

fun String.uniqueHue(): Int {
    val hash = fold(0) { acc, char ->
        HASH_MULTIPLIER * acc + char.code
    }

    return (hash and Int.MAX_VALUE) % HUE_RANGE
}

package com.example.greentasty.core.common.util


fun Double.toCleanString(): String {
    return if (this % 1.0 == 0.0) {
        this.toInt().toString()
    } else {
        this.toString()
    }
}

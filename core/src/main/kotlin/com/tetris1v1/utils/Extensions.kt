package com.tetris1v1.utils

import com.badlogic.gdx.graphics.Color

fun Color.toHex(): String {
    return String.format("#%02x%02x%02x%02x", (r * 255).toInt(), (g * 255).toInt(), (b * 255).toInt(), (a * 255).toInt())
}

fun Long.toSeconds(): Float = this / 1000f

package com.tetris1v1.game

class ScoreManager {
    var score: Long = 0
    var lines: Int = 0
    var level: Int = 1

    fun addScore(points: Long) {
        score += points
    }

    fun reportLineClear(linesCleared: Int, isTSpin: Boolean, isB2B: Boolean) {
        lines += linesCleared
        level = (lines / 10) + 1
        
        var base = when (linesCleared) {
            1 -> if (isTSpin) 800 else 100
            2 -> if (isTSpin) 1200 else 300
            3 -> if (isTSpin) 1600 else 500
            4 -> 800
            else -> 0
        }
        
        var total = base.toLong() * level
        if (isB2B && (linesCleared == 4 || isTSpin)) {
            total = (total * 1.5).toLong()
        }
        score += total
    }

    fun reset() {
        score = 0
        lines = 0
        level = 1
    }
}

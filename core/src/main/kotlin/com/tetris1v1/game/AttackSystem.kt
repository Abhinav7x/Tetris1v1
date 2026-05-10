package com.tetris1v1.game

import com.tetris1v1.utils.Constants

class AttackSystem {
    var combo: Int = 0
    var backToBack: Boolean = false

    fun calculateAttack(linesCleared: Int, isTSpin: Boolean, isPerfectClear: Boolean): Int {
        if (linesCleared == 0) {
            combo = 0
            return 0
        }

        var attack = 0
        when (linesCleared) {
            1 -> attack = if (isTSpin) Constants.GARBAGE_TSPIN_SINGLE else Constants.GARBAGE_SINGLE
            2 -> attack = if (isTSpin) Constants.GARBAGE_TSPIN_DOUBLE else Constants.GARBAGE_DOUBLE
            3 -> attack = if (isTSpin) Constants.GARBAGE_TSPIN_TRIPLE else Constants.GARBAGE_TRIPLE
            4 -> attack = Constants.GARBAGE_TETRIS
        }

        // Back-to-back
        val difficult = linesCleared == 4 || isTSpin
        if (difficult) {
            if (backToBack) {
                attack += 1 // B2B bonus
            }
            backToBack = true
        } else {
            backToBack = false
        }

        // Combo
        if (combo < Constants.COMBO_GARBAGE_TABLE.size) {
            attack += Constants.COMBO_GARBAGE_TABLE[combo]
        } else {
            attack += 5
        }
        combo++

        // Perfect Clear
        if (isPerfectClear) {
            attack += 10
        }

        return attack
    }
}

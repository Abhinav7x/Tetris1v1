package com.tetris1v1.game

enum class PieceType(val id: Int, val colorIndex: Int) {
    EMPTY(0, 0), I(1, 1), O(2, 2), T(3, 3), S(4, 4), Z(5, 5), J(6, 6), L(7, 7), GARBAGE(8, 9)
}

class Piece(val type: PieceType) {
    var rotation = 0 // 0, 1, 2, 3
    var x = 0
    var y = 0

    companion object {
        // 4x4 matrices for each piece and rotation. 1 = occupied.
        val SHAPES = mapOf(
            PieceType.I to arrayOf(
                arrayOf(intArrayOf(0,0,0,0), intArrayOf(1,1,1,1), intArrayOf(0,0,0,0), intArrayOf(0,0,0,0)), // 0
                arrayOf(intArrayOf(0,0,1,0), intArrayOf(0,0,1,0), intArrayOf(0,0,1,0), intArrayOf(0,0,1,0)), // 1
                arrayOf(intArrayOf(0,0,0,0), intArrayOf(0,0,0,0), intArrayOf(1,1,1,1), intArrayOf(0,0,0,0)), // 2
                arrayOf(intArrayOf(0,1,0,0), intArrayOf(0,1,0,0), intArrayOf(0,1,0,0), intArrayOf(0,1,0,0))  // 3
            ),
            PieceType.O to arrayOf(
                arrayOf(intArrayOf(0,1,1,0), intArrayOf(0,1,1,0), intArrayOf(0,0,0,0), intArrayOf(0,0,0,0)), // 0, 1, 2, 3 are same
                arrayOf(intArrayOf(0,1,1,0), intArrayOf(0,1,1,0), intArrayOf(0,0,0,0), intArrayOf(0,0,0,0)),
                arrayOf(intArrayOf(0,1,1,0), intArrayOf(0,1,1,0), intArrayOf(0,0,0,0), intArrayOf(0,0,0,0)),
                arrayOf(intArrayOf(0,1,1,0), intArrayOf(0,1,1,0), intArrayOf(0,0,0,0), intArrayOf(0,0,0,0))
            ),
            PieceType.T to arrayOf(
                arrayOf(intArrayOf(0,1,0,0), intArrayOf(1,1,1,0), intArrayOf(0,0,0,0), intArrayOf(0,0,0,0)), // 0
                arrayOf(intArrayOf(0,1,0,0), intArrayOf(0,1,1,0), intArrayOf(0,1,0,0), intArrayOf(0,0,0,0)), // 1
                arrayOf(intArrayOf(0,0,0,0), intArrayOf(1,1,1,0), intArrayOf(0,1,0,0), intArrayOf(0,0,0,0)), // 2
                arrayOf(intArrayOf(0,1,0,0), intArrayOf(1,1,0,0), intArrayOf(0,1,0,0), intArrayOf(0,0,0,0))  // 3
            ),
            PieceType.S to arrayOf(
                arrayOf(intArrayOf(0,1,1,0), intArrayOf(1,1,0,0), intArrayOf(0,0,0,0), intArrayOf(0,0,0,0)), // 0
                arrayOf(intArrayOf(0,1,0,0), intArrayOf(0,1,1,0), intArrayOf(0,0,1,0), intArrayOf(0,0,0,0)), // 1
                arrayOf(intArrayOf(0,0,0,0), intArrayOf(0,1,1,0), intArrayOf(1,1,0,0), intArrayOf(0,0,0,0)), // 2
                arrayOf(intArrayOf(1,0,0,0), intArrayOf(1,1,0,0), intArrayOf(0,1,0,0), intArrayOf(0,0,0,0))  // 3
            ),
            PieceType.Z to arrayOf(
                arrayOf(intArrayOf(1,1,0,0), intArrayOf(0,1,1,0), intArrayOf(0,0,0,0), intArrayOf(0,0,0,0)), // 0
                arrayOf(intArrayOf(0,0,1,0), intArrayOf(0,1,1,0), intArrayOf(0,1,0,0), intArrayOf(0,0,0,0)), // 1
                arrayOf(intArrayOf(0,0,0,0), intArrayOf(1,1,0,0), intArrayOf(0,1,1,0), intArrayOf(0,0,0,0)), // 2
                arrayOf(intArrayOf(0,1,0,0), intArrayOf(1,1,0,0), intArrayOf(1,0,0,0), intArrayOf(0,0,0,0))  // 3
            ),
            PieceType.J to arrayOf(
                arrayOf(intArrayOf(1,0,0,0), intArrayOf(1,1,1,0), intArrayOf(0,0,0,0), intArrayOf(0,0,0,0)), // 0
                arrayOf(intArrayOf(0,1,1,0), intArrayOf(0,1,0,0), intArrayOf(0,1,0,0), intArrayOf(0,0,0,0)), // 1
                arrayOf(intArrayOf(0,0,0,0), intArrayOf(1,1,1,0), intArrayOf(0,0,1,0), intArrayOf(0,0,0,0)), // 2
                arrayOf(intArrayOf(0,1,0,0), intArrayOf(0,1,0,0), intArrayOf(1,1,0,0), intArrayOf(0,0,0,0))  // 3
            ),
            PieceType.L to arrayOf(
                arrayOf(intArrayOf(0,0,1,0), intArrayOf(1,1,1,0), intArrayOf(0,0,0,0), intArrayOf(0,0,0,0)), // 0
                arrayOf(intArrayOf(0,1,0,0), intArrayOf(0,1,0,0), intArrayOf(0,1,1,0), intArrayOf(0,0,0,0)), // 1
                arrayOf(intArrayOf(0,0,0,0), intArrayOf(1,1,1,0), intArrayOf(1,0,0,0), intArrayOf(0,0,0,0)), // 2
                arrayOf(intArrayOf(1,1,0,0), intArrayOf(0,1,0,0), intArrayOf(0,1,0,0), intArrayOf(0,0,0,0))  // 3
            )
        )

        // SRS Wall Kick Tables
        // 0: spawn, 1: 90deg CW, 2: 180deg, 3: 90deg CCW
        // Format: [current_rotation][new_rotation] = arrayOf(offset pairs)
        val KICK_TABLE_NORMAL = mapOf(
            0 to mapOf(1 to arrayOf(0 to 0, -1 to 0, -1 to 1, 0 to -2, -1 to -2), 3 to arrayOf(0 to 0, 1 to 0, 1 to 1, 0 to -2, 1 to -2)),
            1 to mapOf(0 to arrayOf(0 to 0, 1 to 0, 1 to -1, 0 to 2, 1 to 2), 2 to arrayOf(0 to 0, 1 to 0, 1 to -1, 0 to 2, 1 to 2)),
            2 to mapOf(1 to arrayOf(0 to 0, -1 to 0, -1 to 1, 0 to -2, -1 to -2), 3 to arrayOf(0 to 0, 1 to 0, 1 to 1, 0 to -2, 1 to -2)),
            3 to mapOf(2 to arrayOf(0 to 0, -1 to 0, -1 to -1, 0 to 2, -1 to 2), 0 to arrayOf(0 to 0, -1 to 0, -1 to -1, 0 to 2, -1 to 2))
        )

        val KICK_TABLE_I = mapOf(
            0 to mapOf(1 to arrayOf(0 to 0, -2 to 0, 1 to 0, -2 to -1, 1 to 2), 3 to arrayOf(0 to 0, -1 to 0, 2 to 0, -1 to 2, 2 to -1)),
            1 to mapOf(0 to arrayOf(0 to 0, 2 to 0, -1 to 0, 2 to 1, -1 to -2), 2 to arrayOf(0 to 0, -1 to 0, 2 to 0, -1 to 2, 2 to -1)),
            2 to mapOf(1 to arrayOf(0 to 0, 1 to 0, -2 to 0, 1 to -2, -2 to 1), 3 to arrayOf(0 to 0, 2 to 0, -1 to 0, 2 to 1, -1 to -2)),
            3 to mapOf(2 to arrayOf(0 to 0, -2 to 0, 1 to 0, -2 to -1, 1 to 2), 0 to arrayOf(0 to 0, 1 to 0, -2 to 0, 1 to -2, -2 to 1))
        )
    }

    fun getShape(rot: Int = rotation): Array<IntArray> = SHAPES[type]!![rot]
}

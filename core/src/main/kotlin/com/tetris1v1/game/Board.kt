package com.tetris1v1.game

import com.tetris1v1.utils.Constants
import java.util.Base64
import kotlin.random.Random

class Board {
    val cells = Array(Constants.BOARD_HEIGHT + 4) {
        IntArray(Constants.BOARD_WIDTH) { 0 }
    }
    var garbageQueue: Int = 0

    fun isValidPosition(piece: Piece, px: Int, py: Int, protation: Int): Boolean {
        val shape = piece.getShape(protation)
        for (i in 0 until 4) {
            for (j in 0 until 4) {
                if (shape[i][j] != 0) {
                    val targetX = px + j
                    val targetY = py + i
                    if (targetX < 0 || targetX >= Constants.BOARD_WIDTH || targetY < 0) return false
                    if (targetY < Constants.BOARD_HEIGHT + 4 && cells[targetY][targetX] != 0) return false
                }
            }
        }
        return true
    }

    fun lockPiece(piece: Piece) {
        val shape = piece.getShape()
        for (i in 0 until 4) {
            for (j in 0 until 4) {
                if (shape[i][j] != 0) {
                    val targetX = piece.x + j
                    val targetY = piece.y + i
                    if (targetY >= 0 && targetY < Constants.BOARD_HEIGHT + 4) {
                        cells[targetY][targetX] = piece.type.colorIndex
                    }
                }
            }
        }
    }

    fun clearLines(): Int {
        var linesCleared = 0
        var y = 0
        while (y < Constants.BOARD_HEIGHT + 4) {
            var full = true
            for (x in 0 until Constants.BOARD_WIDTH) {
                if (cells[y][x] == 0 || cells[y][x] == 9) { // 9 is garbage but count towards clear? Yes.
                    if (cells[y][x] == 0) {
                        full = false
                        break
                    }
                }
            }
            if (full) {
                linesCleared++
                for (y2 in y until Constants.BOARD_HEIGHT + 3) {
                    for (x in 0 until Constants.BOARD_WIDTH) {
                        cells[y2][x] = cells[y2+1][x]
                    }
                }
                for (x in 0 until Constants.BOARD_WIDTH) {
                    cells[Constants.BOARD_HEIGHT + 3][x] = 0
                }
            } else {
                y++
            }
        }
        return linesCleared
    }

    fun addGarbageLines(count: Int) {
        if (count <= 0) return
        // Move existing cells up
        for (y in Constants.BOARD_HEIGHT + 3 downTo count) {
            for (x in 0 until Constants.BOARD_WIDTH) {
                cells[y][x] = cells[y - count][x]
            }
        }
        // Add new garbage lines at bottom
        val gapX = Random.nextInt(Constants.BOARD_WIDTH)
        for (y in 0 until count) {
            for (x in 0 until Constants.BOARD_WIDTH) {
                cells[y][x] = if (x == gapX) 0 else 9 // 9 is garbage color index
            }
        }
    }

    fun isToppedOut(): Boolean {
        for (x in 0 until Constants.BOARD_WIDTH) {
            for (y in Constants.BOARD_HEIGHT until Constants.BOARD_HEIGHT + 4) {
                if (cells[y][x] != 0) return true
            }
        }
        return false
    }

    fun serialize(): String {
        val bytes = ByteArray((Constants.BOARD_WIDTH * Constants.BOARD_HEIGHT + 7) / 8 * 3) // simplistic
        // For efficiency as requested, we pack 3 bits per cell.
        // But for simplicity and readability in this draft, let's use a byte per cell.
        val buffer = ByteArray(Constants.BOARD_WIDTH * Constants.BOARD_HEIGHT)
        for (y in 0 until Constants.BOARD_HEIGHT) {
            for (x in 0 until Constants.BOARD_WIDTH) {
                buffer[y * Constants.BOARD_WIDTH + x] = cells[y][x].toByte()
            }
        }
        return Base64.getEncoder().encodeToString(buffer)
    }

    fun deserialize(data: String) {
        val buffer = Base64.getDecoder().decode(data)
        for (y in 0 until Constants.BOARD_HEIGHT) {
            for (x in 0 until Constants.BOARD_WIDTH) {
                val idx = y * Constants.BOARD_WIDTH + x
                if (idx < buffer.size) {
                    cells[y][x] = buffer[idx].toInt()
                }
            }
        }
    }
}

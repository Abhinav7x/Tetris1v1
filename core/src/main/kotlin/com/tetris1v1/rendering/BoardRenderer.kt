package com.tetris1v1.rendering

import com.badlogic.gdx.graphics.Color
import com.badlogic.gdx.graphics.g2d.SpriteBatch
import com.badlogic.gdx.graphics.g2d.TextureRegion
import com.tetris1v1.game.Board
import com.tetris1v1.utils.Constants

class BoardRenderer(private val batch: SpriteBatch, private val blockTexture: TextureRegion) {
    // blockTexture is assumed to be a 32x32 block from the skin's atlas
    // In a real implementation, we'd sample based on color index.
    
    fun draw(board: Board, offsetX: Float, offsetY: Float, scale: Float = 1.0f) {
        val blockSize = Constants.BLOCK_SIZE_PX * scale
        
        // Draw background
        batch.color = Color.BLACK
        batch.draw(blockTexture, offsetX, offsetY, Constants.BOARD_WIDTH * blockSize, Constants.BOARD_HEIGHT * blockSize)
        
        // Draw grid
        batch.color = Color(1f, 1f, 1f, 0.1f)
        for (x in 0..Constants.BOARD_WIDTH) {
            // vertical lines - placeholder using block texture stretched
            batch.draw(blockTexture, offsetX + x * blockSize, offsetY, 1f, Constants.BOARD_HEIGHT * blockSize)
        }
        for (y in 0..Constants.BOARD_HEIGHT) {
            // horizontal lines
            batch.draw(blockTexture, offsetX, offsetY + y * blockSize, Constants.BOARD_WIDTH * blockSize, 1f)
        }

        // Draw cells
        for (y in 0 until Constants.BOARD_HEIGHT) {
            for (x in 0 until Constants.BOARD_WIDTH) {
                val colorIdx = board.cells[y][x]
                if (colorIdx != 0) {
                    batch.color = getColor(colorIdx)
                    batch.draw(blockTexture, offsetX + x * blockSize, offsetY + y * blockSize, blockSize, blockSize)
                }
            }
        }
        batch.color = Color.WHITE
    }

    private fun getColor(idx: Int): Color {
        return when (idx) {
            1 -> Color.CYAN
            2 -> Color.YELLOW
            3 -> Color.PURPLE
            4 -> Color.GREEN
            5 -> Color.RED
            6 -> Color.BLUE
            7 -> Color.ORANGE
            8 -> Color.GRAY
            9 -> Color.LIGHT_GRAY
            else -> Color.WHITE
        }
    }
}

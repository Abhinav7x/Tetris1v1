package com.tetris1v1.rendering

import com.badlogic.gdx.graphics.Color
import com.badlogic.gdx.graphics.g2d.SpriteBatch
import com.badlogic.gdx.graphics.g2d.TextureRegion
import com.tetris1v1.game.Piece
import com.tetris1v1.utils.Constants

class PieceRenderer(private val batch: SpriteBatch, private val blockTexture: TextureRegion) {
    
    fun draw(piece: Piece, offsetX: Float, offsetY: Float, scale: Float = 1.0f, alpha: Float = 1.0f) {
        val blockSize = Constants.BLOCK_SIZE_PX * scale
        val shape = piece.getShape()
        val color = getColor(piece.type.colorIndex).cpy().apply { a = alpha }
        batch.color = color
        
        for (i in 0 until 4) {
            for (j in 0 until 4) {
                if (shape[i][j] != 0) {
                    batch.draw(blockTexture, offsetX + (piece.x + j) * blockSize, offsetY + (piece.y + i) * blockSize, blockSize, blockSize)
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
            else -> Color.WHITE
        }
    }
}

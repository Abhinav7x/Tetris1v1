package com.tetris1v1.rendering

import com.badlogic.gdx.graphics.g2d.BitmapFont
import com.badlogic.gdx.graphics.g2d.SpriteBatch
import com.tetris1v1.game.ScoreManager

class HUDRenderer(private val batch: SpriteBatch, private val font: BitmapFont) {
    
    fun draw(scoreManager: ScoreManager, x: Float, y: Float) {
        font.draw(batch, "SCORE: ${scoreManager.score}", x, y)
        font.draw(batch, "LEVEL: ${scoreManager.level}", x, y - 40)
        font.draw(batch, "LINES: ${scoreManager.lines}", x, y - 80)
    }

    fun drawOpponentStatus(name: String, score: Int, x: Float, y: Float) {
        font.draw(batch, "OPPONENT: $name", x, y)
        font.draw(batch, "SCORE: $score", x, y - 40)
    }
}

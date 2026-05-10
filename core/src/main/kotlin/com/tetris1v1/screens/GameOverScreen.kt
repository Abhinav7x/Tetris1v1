package com.tetris1v1.screens

import com.badlogic.gdx.Gdx
import com.badlogic.gdx.ScreenAdapter
import com.badlogic.gdx.graphics.GL20
import com.tetris1v1.TetrisGame

class GameOverScreen(val game: TetrisGame, val message: String) : ScreenAdapter() {
    override fun render(delta: Float) {
        Gdx.gl.glClearColor(0.04f, 0.04f, 0.06f, 1f)
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT)

        game.batch.begin()
        game.font.draw(game.batch, "GAME OVER", 100f, 400f)
        game.font.draw(game.batch, message, 100f, 300f)
        game.font.draw(game.batch, "TAP TO RETURN TO MENU", 100f, 200f)
        game.batch.end()

        if (Gdx.input.justTouched()) {
            game.screen = MainMenuScreen(game)
        }
    }
}

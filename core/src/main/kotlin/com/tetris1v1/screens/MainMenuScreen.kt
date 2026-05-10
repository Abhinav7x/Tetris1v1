package com.tetris1v1.screens

import com.badlogic.gdx.Gdx
import com.badlogic.gdx.ScreenAdapter
import com.badlogic.gdx.graphics.GL20
import com.tetris1v1.TetrisGame

class MainMenuScreen(val game: TetrisGame) : ScreenAdapter() {
    override fun render(delta: Float) {
        Gdx.gl.glClearColor(0.04f, 0.04f, 0.06f, 1f)
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT)

        game.batch.begin()
        game.font.draw(game.batch, "RETRO 1V1 TETRIS", 100f, 400f)
        game.font.draw(game.batch, "TAP TO START MATCHMAKING", 100f, 300f)
        game.font.draw(game.batch, "SHOP", 100f, 200f)
        game.batch.end()

        if (Gdx.input.justTouched()) {
            val y = Gdx.graphics.height - Gdx.input.y
            if (y > 250) {
                game.screen = MatchmakingScreen(game)
            } else if (y < 250 && y > 150) {
                game.screen = ShopScreen(game)
            }
        }
    }
}

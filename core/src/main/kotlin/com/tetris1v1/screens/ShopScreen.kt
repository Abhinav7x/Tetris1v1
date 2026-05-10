package com.tetris1v1.screens

import com.badlogic.gdx.Gdx
import com.badlogic.gdx.ScreenAdapter
import com.badlogic.gdx.graphics.GL20
import com.tetris1v1.TetrisGame

class ShopScreen(val game: TetrisGame) : ScreenAdapter() {
    private var status = "SELECT A SKIN"

    override fun render(delta: Float) {
        Gdx.gl.glClearColor(0.04f, 0.04f, 0.06f, 1f)
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT)

        game.batch.begin()
        game.font.draw(game.batch, "SKIN SHOP", 100f, 450f)
        game.font.draw(game.batch, "1. NEON SKIN ($1.99)", 100f, 350f)
        game.font.draw(game.batch, "2. PASTEL SKIN ($1.99)", 100f, 250f)
        game.font.draw(game.batch, "BACK", 100f, 150f)
        game.font.draw(game.batch, status, 100f, 50f)
        game.batch.end()

        if (Gdx.input.justTouched()) {
            val y = Gdx.graphics.height - Gdx.input.y
            if (y > 300 && y < 400) {
                buy("neon")
            } else if (y > 200 && y < 300) {
                buy("pastel")
            } else if (y > 100 && y < 200) {
                game.screen = MainMenuScreen(game)
            }
        }
    }

    private fun buy(id: String) {
        status = "PURCHASING..."
        game.paymentManager.purchaseSkin(id, {
            status = "PURCHASE SUCCESSFUL!"
            game.skinManager.currentSkinId = id
        }, { err ->
            status = "FAILED: $err"
        })
    }
}

package com.tetris1v1.screens

import com.badlogic.gdx.Gdx
import com.badlogic.gdx.ScreenAdapter
import com.badlogic.gdx.graphics.GL20
import com.tetris1v1.TetrisGame
import com.tetris1v1.network.MatchResult
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MatchmakingScreen(val game: TetrisGame) : ScreenAdapter() {
    private var status = "SEARCHING FOR OPPONENT..."

    init {
        CoroutineScope(Dispatchers.Main).launch {
            val result = game.matchmakingManager.findMatch(game.firebase.currentUserId ?: "anon", game.firebase.displayName)
            when (result) {
                is MatchResult.Matched -> {
                    game.screen = GameScreen(game, result.matchId, result.playerSlot, result.opponentName)
                }
                is MatchResult.Timeout -> {
                    status = "TIMEOUT. TAP TO RETURN."
                }
                else -> {}
            }
        }
    }

    override fun render(delta: Float) {
        Gdx.gl.glClearColor(0.04f, 0.04f, 0.06f, 1f)
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT)

        game.batch.begin()
        game.font.draw(game.batch, status, 100f, 300f)
        game.batch.end()

        if (status.contains("TIMEOUT") && Gdx.input.justTouched()) {
            game.screen = MainMenuScreen(game)
        }
    }
}

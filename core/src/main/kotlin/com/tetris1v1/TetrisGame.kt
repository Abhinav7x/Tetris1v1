package com.tetris1v1

import com.badlogic.gdx.Game
import com.badlogic.gdx.assets.AssetManager
import com.badlogic.gdx.graphics.g2d.BitmapFont
import com.badlogic.gdx.graphics.g2d.SpriteBatch
import com.tetris1v1.assets.SkinManager
import com.tetris1v1.network.FirebaseManager
import com.tetris1v1.network.MatchmakingManager
import com.tetris1v1.network.RealtimeSyncProvider
import com.tetris1v1.payments.DodoPaymentManager
import com.tetris1v1.screens.MainMenuScreen

class TetrisGame(
    val firebase: FirebaseManager,
    val matchmakingProvider: com.tetris1v1.network.MatchmakingProvider,
    val syncProvider: RealtimeSyncProvider,
    val paymentProvider: com.tetris1v1.payments.DodoPaymentProvider
) : Game() {
    lateinit var batch: SpriteBatch
    lateinit var font: BitmapFont
    lateinit var assetManager: AssetManager
    lateinit var skinManager: SkinManager
    lateinit var matchmakingManager: MatchmakingManager
    lateinit var paymentManager: DodoPaymentManager

    override fun create() {
        batch = SpriteBatch()
        font = BitmapFont() // Should load Press Start 2P in real implementation
        assetManager = AssetManager()
        skinManager = SkinManager()
        matchmakingManager = MatchmakingManager(matchmakingProvider)
        paymentManager = DodoPaymentManager(paymentProvider)

        setScreen(MainMenuScreen(this))
    }

    override fun dispose() {
        batch.dispose()
        font.dispose()
        assetManager.dispose()
    }
}

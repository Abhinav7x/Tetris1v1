package com.tetris1v1.screens

import com.badlogic.gdx.Gdx
import com.badlogic.gdx.Input
import com.badlogic.gdx.ScreenAdapter
import com.badlogic.gdx.graphics.GL20
import com.tetris1v1.TetrisGame
import com.tetris1v1.game.*
import com.tetris1v1.network.PlayerSnapshot
import com.tetris1v1.network.RealtimeSync
import com.tetris1v1.rendering.*

class GameScreen(val game: TetrisGame, val matchId: String, val playerSlot: String, val opponentName: String) : ScreenAdapter() {
    private val board = Board()
    private val opponentBoard = Board()
    private val queue = PieceQueue()
    private val score = ScoreManager()
    private val attack = AttackSystem()
    private val logic = GameLogic(board, queue, score, attack)
    private val sync = RealtimeSync(matchId, playerSlot, game.syncProvider)
    
    private lateinit var boardRenderer: BoardRenderer
    private lateinit var pieceRenderer: PieceRenderer
    private lateinit var hudRenderer: HUDRenderer
    private lateinit var crtOverlay: CRTOverlay

    private var opponentData = PlayerSnapshot()
    private var syncTimer = 0f

    override fun show() {
        boardRenderer = BoardRenderer(game.batch, game.skinManager.getBlockTexture())
        pieceRenderer = PieceRenderer(game.batch, game.skinManager.getBlockTexture())
        hudRenderer = HUDRenderer(game.batch, game.font)
        crtOverlay = CRTOverlay(game.batch)
        crtOverlay.init()

        sync.listenToOpponent { data ->
            opponentData = data
            opponentBoard.deserialize(data.board)
        }

        sync.listenForIncomingGarbage { lines ->
            board.garbageQueue += lines
        }
    }

    override fun render(delta: Float) {
        handleInput(delta)
        logic.update(delta)

        syncTimer += delta
        if (syncTimer >= 0.1f) {
            sync.pushBoardState(board, score.score.toInt(), score.level, score.lines)
            syncTimer = 0f
        }

        if (logic.isGameOver) {
            sync.reportDeath()
            game.screen = GameOverScreen(game, "YOU LOST")
        } else if (!opponentData.isAlive) {
            game.screen = GameOverScreen(game, "YOU WON!")
        }

        crtOverlay.begin()
        Gdx.gl.glClearColor(0.04f, 0.04f, 0.06f, 1f)
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT)

        game.batch.begin()
        // Draw own board
        boardRenderer.draw(board, 100f, 50f)
        logic.currentPiece?.let { pieceRenderer.draw(it, 100f, 50f) }
        
        // Draw ghost piece
        val ghostY = logic.getGhostY()
        logic.currentPiece?.let {
            val ghost = Piece(it.type).apply { x = it.x; y = ghostY; rotation = it.rotation }
            pieceRenderer.draw(ghost, 100f, 50f, alpha = 0.3f)
        }

        // Draw opponent board (scaled)
        boardRenderer.draw(opponentBoard, 600f, 100f, 0.5f)

        // HUD
        hudRenderer.draw(score, 20f, 450f)
        hudRenderer.drawOpponentStatus(opponentName, opponentData.score, 600f, 450f)
        
        game.batch.end()
        crtOverlay.end()
    }

    private fun handleInput(delta: Float) {
        if (Gdx.input.isKeyJustPressed(Input.Keys.LEFT)) logic.movePiece(-1, 0)
        if (Gdx.input.isKeyJustPressed(Input.Keys.RIGHT)) logic.movePiece(1, 0)
        if (Gdx.input.isKeyJustPressed(Input.Keys.UP)) logic.rotatePiece(true)
        if (Gdx.input.isKeyJustPressed(Input.Keys.Z)) logic.rotatePiece(false)
        if (Gdx.input.isKeyJustPressed(Input.Keys.SPACE)) logic.hardDrop()
        if (Gdx.input.isKeyJustPressed(Input.Keys.C)) logic.hold()
        logic.isSoftDropping = Gdx.input.isKeyPressed(Input.Keys.DOWN)
    }

    override fun dispose() {
        sync.cleanup()
        crtOverlay.dispose()
    }
}

package com.tetris1v1.network

import com.tetris1v1.game.Board

data class PlayerSnapshot(
    val uid: String = "",
    val board: String = "",
    val score: Int = 0,
    val level: Int = 1,
    val lines: Int = 0,
    val garbagePending: Int = 0,
    val isAlive: Boolean = true
)

interface RealtimeSyncProvider {
    fun pushBoardState(matchId: String, playerSlot: String, snapshot: PlayerSnapshot)
    fun listenToOpponent(matchId: String, opponentSlot: String, onUpdate: (PlayerSnapshot) -> Unit)
    fun sendGarbage(matchId: String, opponentSlot: String, lines: Int)
    fun listenForIncomingGarbage(matchId: String, playerSlot: String, onGarbage: (Int) -> Unit)
    fun reportDeath(matchId: String, playerSlot: String)
    fun detachAllListeners()
}

class RealtimeSync(private val matchId: String, private val playerSlot: String, private val provider: RealtimeSyncProvider) {
    private val opponentSlot = if (playerSlot == "player1") "player2" else "player1"

    fun pushBoardState(board: Board, score: Int, level: Int, lines: Int) {
        val snapshot = PlayerSnapshot(
            board = board.serialize(),
            score = score,
            level = level,
            lines = lines
        )
        provider.pushBoardState(matchId, playerSlot, snapshot)
    }

    fun listenToOpponent(onUpdate: (PlayerSnapshot) -> Unit) {
        provider.listenToOpponent(matchId, opponentSlot, onUpdate)
    }

    fun sendGarbage(lines: Int) {
        provider.sendGarbage(matchId, opponentSlot, lines)
    }

    fun listenForIncomingGarbage(onGarbage: (Int) -> Unit) {
        provider.listenForIncomingGarbage(matchId, playerSlot, onGarbage)
    }

    fun reportDeath() {
        provider.reportDeath(matchId, playerSlot)
    }

    fun cleanup() {
        provider.detachAllListeners()
    }
}

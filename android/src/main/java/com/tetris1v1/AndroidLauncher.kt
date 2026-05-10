package com.tetris1v1

import android.os.Bundle
import com.badlogic.gdx.backends.android.AndroidApplication
import com.badlogic.gdx.backends.android.AndroidApplicationConfiguration
import com.tetris1v1.network.*
import com.tetris1v1.payments.*

class AndroidLauncher : AndroidApplication() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        val config = AndroidApplicationConfiguration()
        
        val firebaseManager = FirebaseManager().apply {
            currentUserId = "guest_${System.currentTimeMillis()}"
            displayName = "Guest"
        }

        val matchmakingProvider = object : MatchmakingProvider {
            override suspend fun joinQueue(uid: String, displayName: String): MatchResult {
                // Mock matchmaking
                return MatchResult.Waiting(uid)
            }
            override suspend fun pollStatus(uid: String): MatchResult {
                // Mock match found after a delay? No, just keep waiting for now or mock a match.
                return MatchResult.Waiting(uid)
            }
        }

        val syncProvider = object : RealtimeSyncProvider {
            override fun pushBoardState(matchId: String, playerSlot: String, snapshot: PlayerSnapshot) {
                // Mock: do nothing
            }

            override fun listenToOpponent(matchId: String, opponentSlot: String, onUpdate: (PlayerSnapshot) -> Unit) {
                // Mock: return empty update
                onUpdate(PlayerSnapshot(isAlive = true, score = 0))
            }

            override fun sendGarbage(matchId: String, opponentSlot: String, lines: Int) {
                // Mock: do nothing
            }

            override fun listenForIncomingGarbage(matchId: String, playerSlot: String, onGarbage: (Int) -> Unit) {
                // Mock: do nothing
            }

            override fun reportDeath(matchId: String, playerSlot: String) {
                // Mock: do nothing
            }

            override fun detachAllListeners() {
                // Mock: do nothing
            }
        }

        val paymentProvider = object : DodoPaymentProvider {
            override fun initialize(publishableKey: String) {}
            override fun purchaseSkin(productId: String, onSuccess: () -> Unit, onFailure: (String) -> Unit) {
                onSuccess() // Mock success
            }
            override fun restorePurchases(onRestored: (List<String>) -> Unit) {
                onRestored(emptyList())
            }
        }

        initialize(TetrisGame(firebaseManager, matchmakingProvider, syncProvider, paymentProvider), config)
    }
}

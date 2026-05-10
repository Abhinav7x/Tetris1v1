package com.tetris1v1.network

import com.tetris1v1.utils.Constants
import kotlinx.coroutines.delay

sealed class MatchResult {
    data class Waiting(val queueId: String) : MatchResult()
    data class Matched(val matchId: String, val playerSlot: String, val opponentName: String) : MatchResult()
    object Timeout : MatchResult()
}

interface MatchmakingProvider {
    suspend fun joinQueue(uid: String, displayName: String): MatchResult
    suspend fun pollStatus(uid: String): MatchResult
}

class MatchmakingManager(private val provider: MatchmakingProvider) {
    suspend fun findMatch(uid: String, displayName: String): MatchResult {
        var result = provider.joinQueue(uid, displayName)
        if (result is MatchResult.Waiting) {
            val startTime = System.currentTimeMillis()
            while (System.currentTimeMillis() - startTime < 30000) {
                delay(2000)
                result = provider.pollStatus(uid)
                if (result is MatchResult.Matched) return result
            }
            return MatchResult.Timeout
        }
        return result
    }
}

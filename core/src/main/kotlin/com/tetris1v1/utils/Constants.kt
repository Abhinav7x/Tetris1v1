package com.tetris1v1.utils

object Constants {
    const val BOARD_WIDTH = 10
    const val BOARD_HEIGHT = 20
    const val VISIBLE_HEIGHT = 20
    const val BLOCK_SIZE_PX = 32          // pixels per block cell
    const val GRAVITY_INTERVAL_MS = 800L  // ms per gravity tick at level 1
    const val LOCK_DELAY_MS = 500L
    const val SOFT_DROP_MULTIPLIER = 20
    const val GARBAGE_SINGLE = 0
    const val GARBAGE_DOUBLE = 1
    const val GARBAGE_TRIPLE = 2
    const val GARBAGE_TETRIS = 4
    const val GARBAGE_TSPIN_SINGLE = 2
    const val GARBAGE_TSPIN_DOUBLE = 4
    const val GARBAGE_TSPIN_TRIPLE = 6
    const val COMBO_GARBAGE_TABLE_SIZE = 12
    val COMBO_GARBAGE_TABLE = intArrayOf(0, 0, 1, 1, 2, 2, 3, 3, 4, 4, 4, 5)
    const val FIREBASE_MATCHES_NODE = "matches"
    const val FIREBASE_QUEUE_NODE = "matchmaking_queue"
    const val SKIN_DEFAULT = "default"
    const val SKIN_NEON = "neon"
    const val SKIN_PASTEL = "pastel"
    const val BACKEND_URL = "https://YOUR_RAILWAY_URL.up.railway.app"
}

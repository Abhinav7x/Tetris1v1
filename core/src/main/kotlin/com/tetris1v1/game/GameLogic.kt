package com.tetris1v1.game

import com.tetris1v1.utils.Constants
import kotlin.math.max

class GameLogic(val board: Board, val pieceQueue: PieceQueue, val scoreManager: ScoreManager, val attackSystem: AttackSystem) {
    var currentPiece: Piece? = null
    var gravityTimer = 0f
    var lockTimer = 0f
    var lockResets = 0
    var isGameOver = false
    var isSoftDropping = false

    init {
        spawnPiece()
    }

    fun update(delta: Float) {
        if (isGameOver) return

        val gravityInterval = max(100f, Constants.GRAVITY_INTERVAL_MS / (1.0f + (scoreManager.level - 1) * 0.8f)) / 1000f
        val effectiveGravity = if (isSoftDropping) gravityInterval / Constants.SOFT_DROP_MULTIPLIER else gravityInterval

        gravityTimer += delta
        if (gravityTimer >= effectiveGravity) {
            gravityTimer = 0f
            if (!movePiece(0, -1)) {
                // Potential lock
            } else if (isSoftDropping) {
                scoreManager.addScore(1)
            }
        }

        // Lock delay logic
        if (!board.isValidPosition(currentPiece!!, currentPiece!!.x, currentPiece!!.y - 1, currentPiece!!.rotation)) {
            lockTimer += delta
            if (lockTimer >= Constants.LOCK_DELAY_MS / 1000f) {
                lockPiece()
            }
        } else {
            lockTimer = 0f
        }
    }

    fun spawnPiece() {
        val type = pieceQueue.next()
        currentPiece = Piece(type)
        currentPiece!!.x = Constants.BOARD_WIDTH / 2 - 2
        currentPiece!!.y = Constants.BOARD_HEIGHT - 1
        
        if (!board.isValidPosition(currentPiece!!, currentPiece!!.x, currentPiece!!.y, currentPiece!!.rotation)) {
            isGameOver = true
        }
        
        gravityTimer = 0f
        lockTimer = 0f
        lockResets = 0
    }

    fun movePiece(dx: Int, dy: Int): Boolean {
        if (isGameOver) return false
        if (board.isValidPosition(currentPiece!!, currentPiece!!.x + dx, currentPiece!!.y + dy, currentPiece!!.rotation)) {
            currentPiece!!.x += dx
            currentPiece!!.y += dy
            if (dy < 0) gravityTimer = 0f
            
            // Reset lock delay on move if below was touching
            if (lockResets < 15) {
                lockTimer = 0f
                lockResets++
            }
            return true
        }
        return false
    }

    fun rotatePiece(clockwise: Boolean): Boolean {
        if (isGameOver) return false
        val oldRot = currentPiece!!.rotation
        val newRot = if (clockwise) (oldRot + 1) % 4 else (oldRot + 3) % 4
        
        val kicks = if (currentPiece!!.type == PieceType.I) Piece.KICK_TABLE_I else Piece.KICK_TABLE_NORMAL
        val offsets = kicks[oldRot]?.get(newRot) ?: arrayOf(0 to 0)

        for (offset in offsets) {
            if (board.isValidPosition(currentPiece!!, currentPiece!!.x + offset.first, currentPiece!!.y + offset.second, newRot)) {
                currentPiece!!.x += offset.first
                currentPiece!!.y += offset.second
                currentPiece!!.rotation = newRot
                
                if (lockResets < 15) {
                    lockTimer = 0f
                    lockResets++
                }
                return true
            }
        }
        return false
    }

    fun hardDrop() {
        if (isGameOver) return
        var dropCount = 0
        while (movePiece(0, -1)) {
            dropCount++
        }
        scoreManager.addScore(dropCount.toLong() * 2)
        lockPiece()
    }

    private fun lockPiece() {
        board.lockPiece(currentPiece!!)
        
        // T-spin detection (simplified 3-corner rule)
        val isTSpin = detectTSpin()
        
        val linesCleared = board.clearLines()
        val attack = attackSystem.calculateAttack(linesCleared, isTSpin, board.cells.all { row -> row.all { it == 0 } })
        
        scoreManager.reportLineClear(linesCleared, isTSpin, attackSystem.backToBack)
        
        // Handle incoming garbage before spawning next
        if (board.garbageQueue > 0) {
            board.addGarbageLines(board.garbageQueue)
            board.garbageQueue = 0
        }

        spawnPiece()
    }

    private fun detectTSpin(): Boolean {
        if (currentPiece!!.type != PieceType.T) return false
        // Simplified: check if 3 of 4 corners are occupied
        var corners = 0
        val cx = currentPiece!!.x + 1
        val cy = currentPiece!!.y + 1
        val cornerOffsets = arrayOf(-1 to -1, -1 to 1, 1 to -1, 1 to 1)
        for (off in cornerOffsets) {
            val tx = cx + off.first
            val ty = cy + off.second
            if (tx < 0 || tx >= Constants.BOARD_WIDTH || ty < 0 || (ty < Constants.BOARD_HEIGHT + 4 && board.cells[ty][tx] != 0)) {
                corners++
            }
        }
        return corners >= 3
    }

    fun hold() {
        if (isGameOver) return
        val currentType = currentPiece!!.type
        val heldType = pieceQueue.swapHold(currentType)
        if (heldType != null) {
            currentPiece = Piece(heldType)
            currentPiece!!.x = Constants.BOARD_WIDTH / 2 - 2
            currentPiece!!.y = Constants.BOARD_HEIGHT - 1
            gravityTimer = 0f
            lockTimer = 0f
            lockResets = 0
        } else if (pieceQueue.holdPiece == null) {
            // First time holding
            spawnPiece()
        }
    }

    fun getGhostY(): Int {
        var ghostY = currentPiece!!.y
        while (board.isValidPosition(currentPiece!!, currentPiece!!.x, ghostY - 1, currentPiece!!.rotation)) {
            ghostY--
        }
        return ghostY
    }
}

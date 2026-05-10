package com.tetris1v1.game

import java.util.*

class PieceQueue {
    private val bag = mutableListOf<PieceType>()
    private val queue = ArrayDeque<PieceType>()
    var holdPiece: PieceType? = null
    var canHold = true

    init {
        refillBag()
        repeat(5) { queue.add(pullFromBag()) }
    }

    private fun refillBag() {
        val items = PieceType.values().filter { it != PieceType.EMPTY && it != PieceType.GARBAGE }.toMutableList()
        items.shuffle()
        bag.addAll(items)
    }

    private fun pullFromBag(): PieceType {
        if (bag.isEmpty()) refillBag()
        return bag.removeAt(0)
    }

    fun next(): PieceType {
        val next = queue.poll()
        queue.add(pullFromBag())
        canHold = true
        return next
    }

    fun getPreview(): List<PieceType> = queue.toList()

    fun swapHold(current: PieceType): PieceType? {
        if (!canHold) return null
        val temp = holdPiece
        holdPiece = current
        canHold = false
        return temp
    }
}

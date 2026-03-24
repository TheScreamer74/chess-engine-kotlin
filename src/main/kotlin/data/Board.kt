package com.thomashuyghues.data

import com.thomashuyghues.data.Piece

object Board {
    var board: Array<Piece?> = Array(64) { null }
    fun move(piece: Piece, to: Int) {
        val from = board.indexOf(piece)
        board[from] = null
        board[to] = piece
    }
    fun place(piece: Piece, to: Int) {
        board[to] = piece
    }
    fun resetBoard() {
        board = arrayOf(
            Piece.RW, Piece.KnW, Piece.BW, Piece.QW, Piece.KiW, Piece.BW, Piece.KnW,Piece.RW,
            Piece.PW, Piece.PW, Piece.PW, Piece.PW, Piece.PW, Piece.PW, Piece.PW, Piece.PW,
            null, null, null, null, null, null, null, null,
            null, null, null, null, null, null, null, null,
            null, null, null, null, null, null, null, null,
            null, null, null, null, null, null, null, null,
            Piece.PB, Piece.PB, Piece.PB, Piece.PB, Piece.PB, Piece.PB, Piece.PB, Piece.PB,
            Piece.RB, Piece.KnB, Piece.BB, Piece.QB, Piece.KiB, Piece.BB, Piece.KnB,Piece.RB,
        )
    }
}

fun Piece.symbol(): String = when (this) {
    Piece.BB -> "BB"
    Piece.BW -> "BW"
    Piece.KiB -> "KiB"
    Piece.KiW -> "KiW"
    Piece.KnB -> "KnB"
    Piece.KnW -> "KnW"
    Piece.PB -> "PB"
    Piece.PW -> "PW"
    Piece.QB -> "QB"
    Piece.QW -> "QW"
    Piece.RB -> "RB"
    Piece.RW -> "RW"
}

fun Board.printBoard() {
    for (rank in 7 downTo 0) {
        for (file in 0..7) {
            val index = rank * 8 + file
            val piece = board[index]
            val symbol = piece?.symbol() ?: '.'
            print("$symbol ")
        }
        println()
    }
    println("  a b c d e f g h")
}
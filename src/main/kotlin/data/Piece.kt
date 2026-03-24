package com.thomashuyghues.data

sealed class Piece  {
    data object KiW : Piece()
    data object QW : Piece()
    data object BW : Piece()
    data object KnW : Piece()
    data object RW : Piece()
    data object PW : Piece()

    data object KiB : Piece()
    data object QB : Piece()
    data object BB : Piece()
    data object KnB : Piece()
    data object RB : Piece()
    data object PB : Piece()
}

fun Piece.isWhite(): Boolean = when(this) {
    Piece.KiW, Piece.QW, Piece.RW,
    Piece.BW, Piece.KnW, Piece.PW -> true
    else -> false
}
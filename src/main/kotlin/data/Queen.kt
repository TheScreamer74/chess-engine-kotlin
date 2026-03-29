package com.thomashuyghues.data

fun Piece.queenMoves(from: Square, board: Board) =
    slidingMoves(from, board, listOf(
        1 to 0, -1 to 0, 0 to 1, 0 to -1,
        1 to 1, 1 to -1, -1 to 1, -1 to -1
    ))
package com.thomashuyghues.data

fun Piece.bishopMoves(from: Square, board: Board) =
    slidingMoves(from, board, listOf(
        1 to 1, 1 to -1, -1 to 1, -1 to -1
    ))
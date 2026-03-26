package com.thomashuyghues.data.moves

import com.thomashuyghues.data.Board
import com.thomashuyghues.data.Piece
import com.thomashuyghues.data.Square
import com.thomashuyghues.data.slidingMoves

fun Piece.queenMoves(from: Square, board: Board) =
    slidingMoves(from, board, listOf(
        1 to 0, -1 to 0, 0 to 1, 0 to -1,
        1 to 1, 1 to -1, -1 to 1, -1 to -1
    ))
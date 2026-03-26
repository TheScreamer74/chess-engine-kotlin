package com.thomashuyghues.data.moves

import com.thomashuyghues.data.Board
import com.thomashuyghues.data.Piece
import com.thomashuyghues.data.Square
import com.thomashuyghues.data.slidingMoves

fun Piece.bishopMoves(from: Square, board: Board) =
    slidingMoves(from, board, listOf(
        1 to 1, 1 to -1, -1 to 1, -1 to -1
    ))
package com.thomashuyghues.data.moves

import com.thomashuyghues.data.Board
import com.thomashuyghues.data.Piece
import com.thomashuyghues.data.Square
import com.thomashuyghues.data.file
import com.thomashuyghues.data.inBounds
import com.thomashuyghues.data.rank
import com.thomashuyghues.data.squareOf

fun Piece.knightMoves(from: Square, board: Board): List<Square> {
    val moves = mutableListOf<Square>()
    val offsets = listOf(
        2 to 1, 2 to -1, -2 to 1, -2 to -1,
        1 to 2, 1 to -2, -1 to 2, -1 to -2
    )

    val f = from.file()
    val r = from.rank()

    for ((df, dr) in offsets) {
        val nf = f + df
        val nr = r + dr

        if (!inBounds(nf, nr)) continue

        val target = squareOf(nf, nr)
        val piece = board.board[target.index]

        if (piece == null || piece.color != color) {
            moves.add(target)
        }
    }

    return moves
}
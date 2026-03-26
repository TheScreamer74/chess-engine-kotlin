package com.thomashuyghues.data.moves

import com.thomashuyghues.data.Board
import com.thomashuyghues.data.Piece
import com.thomashuyghues.data.Square
import com.thomashuyghues.data.file
import com.thomashuyghues.data.inBounds
import com.thomashuyghues.data.rank
import com.thomashuyghues.data.squareOf

fun Piece.kingMoves(from: Square, board: Board): List<Square> {
    val moves = mutableListOf<Square>()
    val directions = listOf(
        1 to 0, -1 to 0, 0 to 1, 0 to -1,
        1 to 1, 1 to -1, -1 to 1, -1 to -1
    )

    val f = from.file()
    val r = from.rank()

    for ((df, dr) in directions) {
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
package com.thomashuyghues.data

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
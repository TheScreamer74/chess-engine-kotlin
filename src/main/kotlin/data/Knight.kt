package com.thomashuyghues.data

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
package com.thomashuyghues.data

fun Piece.pawnMoves(from: Square, board: Board): List<Square> {
    val moves = mutableListOf<Square>()
    val dir = if (color == Color.WHITE) 1 else -1

    val f = from.file()
    val r = from.rank()

    val forward = r + dir

    if (inBounds(f, forward)) {
        val forwardSquare = squareOf(f, forward)
        if (board.board[forwardSquare.index] == null) {
            moves.add(forwardSquare)
        }
    }

    // captures
    for (df in listOf(-1, 1)) {
        val nf = f + df
        if (inBounds(nf, forward)) {
            val target = squareOf(nf, forward)
            val piece = board.board[target.index]
            if (piece != null && piece.color != color) {
                moves.add(target)
            }
        }
    }

    return moves
}
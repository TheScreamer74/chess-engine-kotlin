package com.thomashuyghues.data

object Board {
    var board: Array<Piece?> = Array(64) { null }

    fun move(from: Square, to: Square) {
        val piece = board[from.index] ?: return
        board[to.index] = piece
        board[from.index] = null
    }

    fun place(piece: Piece, square: Square) {
        board[square.index] = piece
    }

    fun remove(square: Square) {
        board[square.index] = null
    }

    fun resetBoard() {
        board = Array(64) { null }

        val white = Color.WHITE
        val black = Color.BLACK

        val backRank = arrayOf(
            PieceType.ROOK, PieceType.KNIGHT, PieceType.BISHOP,
            PieceType.QUEEN, PieceType.KING, PieceType.BISHOP,
            PieceType.KNIGHT, PieceType.ROOK
        )

        for (i in 0..7) {
            board[i] = Piece(backRank[i], white)
            board[8 + i] = Piece(PieceType.PAWN, white)

            board[48 + i] = Piece(PieceType.PAWN, black)
            board[56 + i] = Piece(backRank[i], black)
        }
    }

    fun availableMovesFlat(): List<Move> {
        val moves = mutableListOf<Move>()

        board.forEachIndexed { index, piece ->
            if (piece != null) {
                val from = Square.entries[index]

                piece.possibleMoves(from, this).forEach { to ->
                    moves.add(Move(from, to))
                }
            }
        }

        return moves
    }

    fun printBoard() {
        for (rank in 7 downTo 0) {
            for (file in 0..7) {
                val index = rank * 8 + file
                val symbol = board[index]?.symbol() ?: ".."
                print("$symbol ")
            }
            println()
        }
        println(" a  b  c  d  e  f  g  h")
    }
}
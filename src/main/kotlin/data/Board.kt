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
}

enum class Square(val index: Int) {
    A1(0), B1(1), C1(2), D1(3), E1(4), F1(5), G1(6), H1(7),
    A2(8), B2(9), C2(10), D2(11), E2(12), F2(13), G2(14), H2(15),
    A3(16), B3(17), C3(18), D3(19), E3(20), F3(21), G3(22), H3(23),
    A4(24), B4(25), C4(26), D4(27), E4(28), F4(29), G4(30), H4(31),
    A5(32), B5(33), C5(34), D5(35), E5(36), F5(37), G5(38), H5(39),
    A6(40), B6(41), C6(42), D6(43), E6(44), F6(45), G6(46), H6(47),
    A7(48), B7(49), C7(50), D7(51), E7(52), F7(53), G7(54), H7(55),
    A8(56), B8(57), C8(58), D8(59), E8(60), F8(61), G8(62), H8(63);

    companion object {
        fun fromString(coord: String): Square {
            return valueOf(coord.uppercase())
        }
    }
}

data class Move(val from: Square, val to: Square)

fun Board.availableMovesFlat(): List<Move> {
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

fun Board.printBoard() {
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
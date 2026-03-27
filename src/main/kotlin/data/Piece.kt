package com.thomashuyghues.data

import com.thomashuyghues.data.moves.bishopMoves
import com.thomashuyghues.data.moves.kingMoves
import com.thomashuyghues.data.moves.knightMoves
import com.thomashuyghues.data.moves.pawnMoves
import com.thomashuyghues.data.moves.queenMoves
import com.thomashuyghues.data.moves.rookMoves

enum class Color {
    WHITE, BLACK
}

enum class PieceType {
    KING, QUEEN, ROOK, BISHOP, KNIGHT, PAWN
}

data class Piece(
    val type: PieceType,
    val color: Color
) {
    fun isWhite() = color == Color.WHITE

    fun possibleMoves(from: Square, board: Board): List<Square> {
        return when (type) {
            PieceType.PAWN -> pawnMoves(from, board)
            PieceType.KNIGHT -> knightMoves(from, board)
            PieceType.BISHOP -> bishopMoves(from, board)
            PieceType.ROOK -> rookMoves(from, board)
            PieceType.QUEEN -> queenMoves(from, board)
            PieceType.KING -> kingMoves(from, board)
        }
    }

    fun symbol(): String {
        val prefix = if (color == Color.WHITE) "W" else "B"
        val typeSymbol = when (type) {
            PieceType.KING -> "Ki"
            PieceType.QUEEN -> "Q"
            PieceType.ROOK -> "R"
            PieceType.BISHOP -> "B"
            PieceType.KNIGHT -> "Kn"
            PieceType.PAWN -> "P"
        }
        return "$typeSymbol$prefix"
    }
}

fun Piece.slidingMoves(
    from: Square,
    board: Board,
    directions: List<Pair<Int, Int>>
): List<Square> {
    val moves = mutableListOf<Square>()
    val f = from.file()
    val r = from.rank()

    for ((df, dr) in directions) {
        var nf = f + df
        var nr = r + dr

        while (inBounds(nf, nr)) {
            val target = squareOf(nf, nr)
            val piece = board.board[target.index]

            if (piece == null) {
                moves.add(target)
            } else {
                if (piece.color != color) moves.add(target)
                break
            }

            nf += df
            nr += dr
        }
    }

    return moves
}

fun Square.file() = index % 8
fun Square.rank() = index / 8

fun inBounds(file: Int, rank: Int) = file in 0..7 && rank in 0..7

fun squareOf(file: Int, rank: Int): Square {
    return Square.entries.first { it.index == rank * 8 + file }
}
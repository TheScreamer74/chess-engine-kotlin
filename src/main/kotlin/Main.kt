package com.thomashuyghues

import com.thomashuyghues.data.Board
import com.thomashuyghues.data.Move
import com.thomashuyghues.data.Square
import com.thomashuyghues.data.availableMovesFlat
import com.thomashuyghues.data.file
import com.thomashuyghues.data.printBoard
import com.thomashuyghues.data.rank
import kotlin.system.measureNanoTime


fun main() {
    val board = Board
    board.resetBoard()

    while (true) {
        board.printBoard()

        lateinit var moves: List<Move>

        val timeNs = measureNanoTime {
            moves = board.availableMovesFlat()
        }

        println("Generated ${moves.size} moves in ${timeNs / 1_000_000.0} ms")

        if (moves.isEmpty()) {
            println("No available moves. Game over.")
            break
        }

        println("\nAvailable moves:")
        moves.printSelectable()

        print("\nSelect move (number) or 'exit': ")
        val input = readlnOrNull() ?: break
        if (input.lowercase() == "exit") break

        val choice = input.toIntOrNull()
        if (choice == null || choice !in 1..moves.size) {
            println("Invalid choice, try again.\n")
            continue
        }

        val move = moves[choice - 1]
        board.move(move.from, move.to)
    }
}

fun List<Move>.printSelectable() {
    forEachIndexed { index, move ->
        println("${index + 1}. ${move.from.toChess()} -> ${move.to.toChess()}")
    }
}

fun Square.toChess(): String {
    val fileChar = 'a' + file()
    val rankChar = '1' + rank()
    return "$fileChar$rankChar"
}
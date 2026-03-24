package com.thomashuyghues

import com.thomashuyghues.data.Board
import com.thomashuyghues.data.printBoard

fun main() {
    val board = Board
    board.resetBoard()
    board.printBoard()

    while(true) {
        print("Enter move (e.g. e2 e4) or 'exit': ")
        val input = readLine() ?: break
        if (input.lowercase() == "exit") break

        val parts = input.split(" ")
        if (parts.size != 2) {
            println("Invalid input, try again.")
            continue
        }

        val from = algebraicToIndex(parts[0])
        val to = algebraicToIndex(parts[1])

        val piece = board.board[from]
        if (piece == null) {
            println("No piece at ${parts[0]}")
            continue
        }

        board.move(piece, to)
        board.printBoard()
    }
}

fun algebraicToIndex(square: String): Int {
    val file = square[0].lowercaseChar() - 'a'
    val rank = square[1] - '1'
    return rank * 8 + file
}
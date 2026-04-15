package tictactoe

import kotlin.math.abs

fun readBoard():List<List<Char>>{
    val grid = listOf(
        mutableListOf('_','_','_'),
        mutableListOf('_','_','_'),
        mutableListOf('_','_','_')
    )
    val validSet = setOf('_','X','O')
    val validLength = grid.size*grid.first().size
    var invalidInput = true

    while(invalidInput){
        val inputString = readln()

        for (char in inputString){
            if (char !in validSet || inputString.length != validLength) {
                invalidInput = true
                break
            }
            invalidInput = false
        }

        if (invalidInput) {
            println("Incorrect input, try again")
        }
        else{
            for (i in grid.indices){
                for (j in grid[i].indices){
                    grid[i][j] = inputString[grid.first().size*i+j]
                }
            }
        }
    }
    return grid
}

fun printBoard(grid: List<List<Char>>) {
    println("""
        ---------
        | ${grid[0][0]} ${grid[0][1]} ${grid[0][2]} |
        | ${grid[1][0]} ${grid[1][1]} ${grid[1][2]} |
        | ${grid[2][0]} ${grid[2][1]} ${grid[2][2]} |
        ---------
    """.trimIndent())
}

fun getGameState(grid: List<List<Char>>): String {
    var xInARow = false
    var oInARow = false
    var emptyCellsExist = false
    var xCells = 0
    var oCells = 0

    val col = mutableListOf(0,0,0)
    val diag = mutableListOf(0,0)
    for (i in grid.indices){
        var row = 0
        for (j in grid[i].indices){
            when (grid[i][j]){
                'X'->{
                    xCells++
                    row++
                    col[j]++
                    if (i-j==0){
                        diag[0]++
                    }
                    if (i+j==2){
                        diag[1]++
                    }
                }
                'O'->{
                    oCells++
                    row--
                    col[j]--
                    if (i-j==0){
                        diag[0]--
                    }
                    if (i+j==2){
                        diag[1]--
                    }
                }
                '_'->emptyCellsExist=true
            }
        }
        if (row == 3){
            xInARow = true
        }
        if (row == -3){
            oInARow = true
        }
    }

    if (col.contains(3)){
        xInARow = true
    }
    if (col.contains(-3)){
        oInARow = true
    }
    if (diag.contains(3)){
        xInARow = true
    }
    if (diag.contains(-3)){
        oInARow = true
    }

    return when{
        xInARow && oInARow || abs(xCells - oCells) >= 2 -> "Impossible"
        xInARow -> "X wins"
        oInARow -> "O wins"
        !emptyCellsExist -> "Draw"
        else -> "Game not finished"
    }
}

fun main() {
    val board = readBoard()
    printBoard(board)
    println(getGameState(board))
}
package tictactoe

fun makeBoard(): Array<CharArray>{
    val grid = arrayOf(
        charArrayOf('_','_','_'),
        charArrayOf('_','_','_'),
        charArrayOf('_','_','_')
    )
    return grid
}

fun printBoard(grid: Array<CharArray>) {
    println("""
        ---------
        | ${grid[0][0]} ${grid[0][1]} ${grid[0][2]} |
        | ${grid[1][0]} ${grid[1][1]} ${grid[1][2]} |
        | ${grid[2][0]} ${grid[2][1]} ${grid[2][2]} |
        ---------
    """.trimIndent())
}

fun getGameState(grid: Array<CharArray>): String {
    var xInARow = false
    var oInARow = false
    var emptyCellsExist = false
    var xCells = 0
    var oCells = 0

    val col = IntArray(3){0}
    val diag = IntArray(2){0}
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

    val diff = xCells - oCells

    return when {
        xInARow && oInARow || diff !in 0..1 -> "Impossible"
        xInARow && diff != 1 -> "Impossible"
        oInARow && diff != 0 -> "Impossible"
        xInARow -> "Player 1 wins"
        oInARow -> "Player 2 wins"
        !emptyCellsExist -> "Draw"
        else -> "Game not finished"
    }
}

fun makeMove(grid: Array<CharArray>, isPlayerOne: Boolean){
    val symbol = if (isPlayerOne) 'X' else 'O'
    val playerName = if (isPlayerOne) "Player 1" else "Player 2"

    println("$playerName input your move:")

    while(true){
        val input = readln().trim().split(Regex("\\s+"))
        val x = input.getOrNull(0)?.toIntOrNull()
        val y = input.getOrNull(1)?.toIntOrNull()

        if (x == null || y == null){
            println("You should enter 2 numbers!")
            continue
        }

        val outOfBounds = x !in 1..3 || y !in 1..3

        if (outOfBounds){
            println("Coordinates should be from 1 to 3!")
            continue
        }

        val cellIsOccupied = grid[x-1][y-1] != '_'

        if (cellIsOccupied) {
            println("This cell is occupied! Choose another one!")
            continue
        }

        grid[x-1][y-1] = symbol

        break
    }
}

fun main() {
    val board = makeBoard()

    var isPlayerOne = true

    printBoard(board)

    var currentGameState = getGameState(board)

    while(currentGameState == "Game not finished") {
        makeMove(board, isPlayerOne)

        printBoard(board)

        isPlayerOne = !isPlayerOne

        currentGameState = getGameState(board)
    }

    println(currentGameState)
}
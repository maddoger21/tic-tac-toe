package tictactoe

fun display(inputString: String) {
    println("""
        ---------
        | ${inputString[0]} ${inputString[1]} ${inputString[2]} |
        | ${inputString[3]} ${inputString[4]} ${inputString[5]} |
        | ${inputString[6]} ${inputString[7]} ${inputString[8]} |
        ---------
    """.trimIndent())
}

fun main() {
    val inputString = readln()
    display(inputString)
}
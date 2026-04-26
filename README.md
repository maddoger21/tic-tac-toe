# Tic-Tac-Toe

A Kotlin console project created as part of my learning process.

## Overview

This project is being developed step by step while I study Kotlin.
At the current stage, the program starts with an empty 3x3 board, lets two players make moves from the console, prints the board after each turn, and determines the final game state.

## Current Features

- Creates an empty Tic-Tac-Toe board
- Alternates turns between `Player 1` (`X`) and `Player 2` (`O`)
- Accepts move coordinates from `1` to `3`
- Re-prompts the user when coordinates are invalid or a cell is already occupied
- Displays the board with borders after each move
- Detects the current game result:
  - `Player 1 wins`
  - `Player 2 wins`
  - `Draw`
  - `Game not finished`
  - `Impossible`

## Tech Stack

- Kotlin

## Running the Project

1. Open the project in IntelliJ IDEA
2. Run `Main.kt`
3. Enter two coordinates for each move

Example session:

```text
---------
| _ _ _ |
| _ _ _ |
| _ _ _ |
---------
Player 1 input your move:
1 1
---------
| X _ _ |
| _ _ _ |
| _ _ _ |
---------
Player 2 input your move:
1 2
---------
| X _ _ |
| O _ _ |
| _ _ _ |
---------
```

## Project Status

This project is still in progress.
It currently focuses on turn-based gameplay, board display, input validation, and game state analysis.
More gameplay features and code improvements will be added over time.

## Learning Goal

The goal of this project is to practice Kotlin fundamentals, problem solving, and step-by-step project development.

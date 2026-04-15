# Tic-Tac-Toe

A Kotlin console project created as part of my learning process.

## Overview

This project is being developed step by step while I study Kotlin.
At the current stage, the program reads a Tic-Tac-Toe board from console input, validates the entered board, prints it as a 3x3 grid, and evaluates the game state.

## Current Features

- Reads a 9-character board state from console input
- Accepts `X`, `O`, and `_` as valid symbols
- Re-prompts the user when the input is invalid
- Displays the board with borders
- Detects the current game result:
  - `X wins`
  - `O wins`
  - `Draw`
  - `Game not finished`
  - `Impossible`

## Tech Stack

- Kotlin

## Running the Project

1. Open the project in IntelliJ IDEA
2. Run `Main.kt`
3. Enter a 9-character string using `X`, `O`, and `_`

Example input:

```text
XOXOOX___
```

Example output:

```text
---------
| X O X |
| O O X |
| _ _ _ |
---------
Game not finished
```

## Project Status

This project is still in progress.
It currently focuses on board input, validation, display, and game state analysis.
More gameplay features and code improvements will be added over time.

## Learning Goal

The goal of this project is to practice Kotlin fundamentals, problem solving, and step-by-step project development.

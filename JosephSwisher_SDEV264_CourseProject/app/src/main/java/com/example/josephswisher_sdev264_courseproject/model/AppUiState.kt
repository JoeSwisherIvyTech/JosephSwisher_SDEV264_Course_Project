package com.example.josephswisher_sdev264_courseproject.model

import kotlin.random.Random

data class AppUiState(
    val score: Int = 0,
    val boardSize: BoardSize = BoardSize.THREEBYTHREE,
    val boardTheme: BoardTheme = BoardTheme.YELLOW,
    val boardThemeDaily: BoardTheme = BoardTheme.BLUE,
    val gridSize: Int = 3,
    val gameWon: Boolean = false,
    val movesTaken: Int = 0,
//    Generate a random 3x3 board by default.
     val boardState: List<List<Boolean>> = List(3) {
         List(3) {
             Random.nextBoolean()
         }
     }
)

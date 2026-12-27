package com.smoothsm.boostcamp_problem.oop_board_game.domain

data class Position(val row: Int, val col: Int) {
    init {
        require(row in 1..5) { "보드는 1행부터 5행까지 있습니다." }
        require(col in 1..6) { "보드는 1열부터 6열까지 있습니다." }
    }
}
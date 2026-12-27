package com.smoothsm.boostcamp_problem.oop_board_game.domain

// 캐릭터 공통 사항
abstract class Hero(
    initialHp: Int,
    val atk: Int,
    val team: Team,
    initialPosition: Position,
    var stone: Stone? = null
) {
    var hp: Int = initialHp
        private set
    var position: Position = initialPosition
        protected set

    abstract fun move(): Position
}

enum class Team {
    USER,
    COMPUTER;
}

enum class Stone {
    WHITE,
    BLUE,
    RED,
    GREEN,
    ORANGE,
    VIOLET;
}
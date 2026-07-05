package com.example.lab2_g10_mad.domain.model

enum class Difficulty(val value: Int){
    EASY(0),
    MEDIUM(1),
    HARD(2);

    companion object {
        fun fromInt(value: Int) = entries.find { it.value == value } ?: EASY
    }
}
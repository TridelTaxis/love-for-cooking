package com.example.lab2_g10_mad.ui.model

enum class CourseTypeUI(val value: Int = 0, val label: String = "") {
    APPETIZER(0, "Appetizer"),
    MAIN_COURSE(1, "Main Course"),
    SIDE(2, "Side"),
    DESSERT(3, "Dessert");

    companion object {
        fun fromInt(value: Int) = entries.find { it.value == value } ?: APPETIZER
    }

}
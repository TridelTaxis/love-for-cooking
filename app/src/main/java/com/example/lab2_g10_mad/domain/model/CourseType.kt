package com.example.lab2_g10_mad.domain.model

enum class CourseType(val value: Int) {
    APPETIZER(0),
    MAIN_COURSE(1),
    SIDE(2),
    DESSERT(3);

    companion object {
        fun fromInt(value: Int) = entries.find { it.value == value } ?: APPETIZER
    }
}
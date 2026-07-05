package com.example.lab2_g10_mad.ui.model

enum class CostRangeUI(val value: Int, val label: String) {
    LOW(0,    "0–5€"),
    MEDIUM(1, "5–10€"),
    HIGH(2,   "+10€");

    companion object {
        fun fromInt(value: Int) = entries.find { it.value == value } ?: LOW
    }
}
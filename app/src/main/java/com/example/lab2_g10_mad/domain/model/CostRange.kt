package com.example.lab2_g10_mad.domain.model

enum class CostRange(val value: Int) {
    LOW(0),
    MEDIUM(1),
    HIGH(2);

    companion object {
        fun fromInt(value: Int) = entries.find { it.value == value } ?: LOW
    }

    enum class CostRange(val value: Int) {
        LOW(0),
        MEDIUM(1),
        HIGH(2);

        companion object {
            fun fromInt(value: Int) = entries.find { it.value == value } ?: LOW

            fun toCostLabel(costRange: CostRange): String {
                return when (costRange) {
                    LOW -> "< 5 $"
                    MEDIUM -> "5-10 $"
                    HIGH -> "10+ $"
                }
            }
        }
    }
}



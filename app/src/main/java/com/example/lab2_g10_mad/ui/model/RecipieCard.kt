package com.example.lab2_g10_mad.ui.model

import com.example.lab2_g10_mad.domain.model.Difficulty
import com.example.lab2_g10_mad.domain.model.Recipe

enum class DifficultyUI(val value: Int, val label: String) {
    EASY(value = 0, label = "Easy"),
    MEDIUM(value = 1, label = "Medium"),
    HARD(value = 2, label = "Hard");

    companion object {
        fun fromInt(value: Int): DifficultyUI {
            return entries.find { it.value == value } ?: EASY
        }
    }
}

data class RecipeCard(
    val id: String = "",
    val recipeName: String = "",
    val subTitle: String = "",
    val rating: Float? = -1f,
    val difficulty: DifficultyUI = DifficultyUI.fromInt(0),
    val prepTime: Int = -1,
    val imageURL: String = "",
    val isSaved: Boolean = false,
    val courseType: String = "",
    val dietaryNeeds: List<String> = emptyList(),
    val reviewCount: Int = 0,
)



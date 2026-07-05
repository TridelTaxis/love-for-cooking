package com.example.lab2_g10_mad.ui.model

import com.example.lab2_g10_mad.ui.`interface`.SelectableItem
import com.example.lab2_g10_mad.ui.screens.CuisineIngredient

data class CuisineUI(
    override val id: String = "",
    override val name: String = "",
    override val description: String = "",
    override val imageURL: String = "",
    override val isSelected: Boolean = false
): SelectableItem, CuisineIngredient
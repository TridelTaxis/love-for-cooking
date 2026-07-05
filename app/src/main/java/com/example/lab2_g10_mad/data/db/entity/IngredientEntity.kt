package com.example.lab2_g10_mad.data.db.entity

import com.example.lab2_g10_mad.data.db.util.Entity

data class IngredientEntity(
    override val id: String = "",
    val name: String = "",
    val imageURL: String = "",
    val unitMeasure: String = "",
): Entity
package com.example.lab2_g10_mad.data.mapper

import com.example.lab2_g10_mad.data.db.entity.IngredientEntity
import com.example.lab2_g10_mad.domain.model.Ingredient
import com.example.lab2_g10_mad.domain.model.IngredientWithQuantity
import com.example.lab2_g10_mad.ui.model.IngredientUI

fun IngredientEntity.toDomain(): Ingredient {
    return Ingredient(
        id = this.id,
        name = this.name,
        imageURL = this.imageURL,
        unitMeasure = this.unitMeasure
    )
}

fun Ingredient.toUIModel() : IngredientUI {
    return IngredientUI(
        id = this.id,
        name = this.name,
        imageURL = this.imageURL,
        isSelected = false,
        unitMeasure = this.unitMeasure
    )
}

fun Ingredient.toUIModel(isSelected: Boolean): IngredientUI{
return IngredientUI(
    id = this.id,
    name = this.name,
    imageURL = this.imageURL,
    isSelected = isSelected,
    unitMeasure = this.unitMeasure
)
}

fun IngredientUI.toIngredientWithQuantity() = IngredientWithQuantity(
    ingredient = Ingredient(
        id = this.id,
        name = this.name,
        imageURL = this.imageURL,
        unitMeasure = this.unitMeasure
    ),
    quantity = this.quantity
)
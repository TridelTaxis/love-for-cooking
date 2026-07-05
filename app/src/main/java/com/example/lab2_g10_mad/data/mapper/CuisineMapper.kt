package com.example.lab2_g10_mad.data.mapper

import com.example.lab2_g10_mad.data.db.entity.CuisineEntity
import com.example.lab2_g10_mad.domain.model.Cuisine
import com.example.lab2_g10_mad.ui.model.CuisineUI

fun Cuisine.toUIModel(): CuisineUI{
    return CuisineUI(
        id = this.id,
        name = this.name,
        description = this.description,
        imageURL = this.imageURL,
        isSelected = false
    )
}

fun Cuisine.toUIModel(isSelected: Boolean): CuisineUI{
    return CuisineUI(
        id = this.id,
        name = this.name,
        description = this.description,
        imageURL = this.imageURL,
        isSelected = isSelected
    )
}


fun CuisineEntity.toDomain(): Cuisine{
    return Cuisine(
        id = this.id,
        name = this.name,
        imageURL = this.imageURL,
        description = this.description
    )
}

fun CuisineUI.toDomain(): Cuisine{
    return Cuisine(
        id = this.id,
        name = this.name,
        imageURL = this.imageURL,
        description = this.description
    )
}

fun Cuisine.toEntity(): CuisineEntity{
    return CuisineEntity(
        id = this.id,
        name = this.name,
        imageURL = this.imageURL,
        description = this.description
    )
}
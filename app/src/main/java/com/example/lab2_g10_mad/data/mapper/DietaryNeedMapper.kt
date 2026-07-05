package com.example.lab2_g10_mad.data.mapper

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.outlined.Eco
import androidx.compose.material.icons.outlined.Favorite
import androidx.compose.material.icons.outlined.Grain
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Spa
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material.icons.outlined.WaterDrop
import com.example.lab2_g10_mad.data.db.entity.DietaryNeedEntity
import com.example.lab2_g10_mad.domain.model.DietaryNeed
import com.example.lab2_g10_mad.ui.model.DietaryNeedUI

val DietaryOptionsIcons = mapOf(
    "Gluten-Free" to Icons.Outlined.Grain,
    "Vegetarian" to Icons.Outlined.Eco,
    "Vegan" to Icons.Outlined.Spa,
    "Lactose-Free" to Icons.Outlined.WaterDrop
)

fun DietaryNeed.toEntity(): DietaryNeedEntity {
    return DietaryNeedEntity(
        id = this.id,
        name = this.name
    )
}


fun DietaryNeedEntity.toDomain(): DietaryNeed {
    return DietaryNeed(
        id = this.id,
        name = this.name
    )
}
fun DietaryNeed.toUIModel(): DietaryNeedUI {
    return DietaryNeedUI(
        id = this.id,
        name = this.name,
        isSelected = false,
        icon = Icons.Default.Info
    )
}

fun DietaryNeed.toUIModel(isSelected: Boolean): DietaryNeedUI{

    val icon = DietaryOptionsIcons[this.name] ?: Icons.Outlined.Info

    return DietaryNeedUI(
        id = this.id,
        name = this.name,
        isSelected = isSelected,
        icon = icon
    )
}

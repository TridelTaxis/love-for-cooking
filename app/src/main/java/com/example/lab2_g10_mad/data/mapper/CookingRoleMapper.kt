package com.example.lab2_g10_mad.data.mapper

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.outlined.Favorite
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Star
import com.example.lab2_g10_mad.data.db.entity.CookingRoleEntity
import com.example.lab2_g10_mad.domain.model.CookingRole
import com.example.lab2_g10_mad.ui.model.CookingRoleUI

private val cookingRoleIcons = mapOf(
    "Professional Chef" to Icons.Outlined.Person,
    "Content Creator" to Icons.Outlined.Star,
    "Home Cook" to Icons.Outlined.Home,
    "Food Lover" to Icons.Outlined.Favorite
)

fun CookingRoleEntity.toDomain(): CookingRole{
    return CookingRole(
        id = this.id,
        name = this.name,
        description = this.description
    )
}

fun CookingRole.toUIModel(): CookingRoleUI {

    val icon = cookingRoleIcons[this.name] ?: Icons.Default.Info

    return CookingRoleUI(
        id = this.id,
        name = this.name,
        description = this.description,
        icon = icon
    )
}

fun CookingRoleUI.toEntity(): CookingRoleEntity {
    return CookingRoleEntity(
        id = this.id,
        name = this.name,
        description = this.description
    )
}

fun CookingRole.toEntity(): CookingRoleEntity {
    return CookingRoleEntity(
        id = this.id,
        name = this.name,
        description = this.description
    )
}

fun CookingRoleUI.toDomain(): CookingRole{
    return CookingRole(
        id = this.id,
        name = this.name,
        description = this.description
    )
}
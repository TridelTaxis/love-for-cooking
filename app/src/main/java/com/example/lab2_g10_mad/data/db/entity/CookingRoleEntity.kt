package com.example.lab2_g10_mad.data.db.entity

import com.example.lab2_g10_mad.data.db.util.Entity

data class CookingRoleEntity(
    override val id: String = "",
    val name: String = "",
    val description: String = "",
): Entity

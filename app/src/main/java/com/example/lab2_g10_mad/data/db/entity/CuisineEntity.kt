package com.example.lab2_g10_mad.data.db.entity

import com.example.lab2_g10_mad.data.db.util.Entity

data class CuisineEntity(
    override val id: String = "",
    val name: String = "",
    val description: String = "",
    val imageURL: String = ""
): Entity

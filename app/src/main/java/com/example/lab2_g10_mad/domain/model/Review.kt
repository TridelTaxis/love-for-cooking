package com.example.lab2_g10_mad.domain.model

data class Review(
    val id: String = "",
    val reviewerName: String = "",
    val reviewerImageURL: String = "",
    val cookingRole: String = "",
    val description: String = "",
    val photoListURL: List<String> = emptyList(),
    val rating: Int = -1,
)
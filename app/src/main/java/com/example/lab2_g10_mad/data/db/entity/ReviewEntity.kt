package com.example.lab2_g10_mad.data.db.entity

// should not be used, use ReviewDomainModel instead
// TODO() needs to be removed after merge conflict resolution
data class ReviewEntity(
    val id: String = "",
    val reviewerName: String = "",
    val reviewerImageURL: String = "",
    val cookingRoleName: String = "",
    val description: String = "",
    val photoListURL: List<String> = emptyList(),
    val rating: Int = -1,
)

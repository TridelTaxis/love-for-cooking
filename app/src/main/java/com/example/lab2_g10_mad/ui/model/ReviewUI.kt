package com.example.lab2_g10_mad.ui.model

data class ReviewUI(
    val id: String = "",
    val authorName: String = "",
    val authorTag: String = "",
    val authorImageUrl: String = "",
    val description: String = "",
    val score: Int = -1,
    val photoList: List<String> = emptyList()
)

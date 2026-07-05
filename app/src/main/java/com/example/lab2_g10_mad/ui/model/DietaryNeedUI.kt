package com.example.lab2_g10_mad.ui.model

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.ui.graphics.vector.ImageVector

data class DietaryNeedUI (
    val id: String = "",
    val name: String = "",
    val isSelected: Boolean = false,
    val icon: ImageVector = Icons.Default.Info
)
package com.example.lab2_g10_mad.ui.model

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.ui.graphics.vector.ImageVector

data class CookingRoleUI(
    val id: String = "",
    val name: String = "",
    val description: String = "",
    val icon: ImageVector = Icons.Default.Info
)
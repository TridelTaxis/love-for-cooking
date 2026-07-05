package com.example.lab2_g10_mad.ui.model

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.lab2_g10_mad.data.auth.SessionManager
import com.example.lab2_g10_mad.navigation.ExploreScreen
import com.example.lab2_g10_mad.navigation.HomeScreen
import com.example.lab2_g10_mad.navigation.ProfileRoute
import com.example.lab2_g10_mad.navigation.RecipeEditorRoute
import com.example.lab2_g10_mad.ui.viewmodel.EditorMode

enum class BottomBarDestination(
    val icon: ImageVector,
    val label: String,
    val route: Any
) {
    HOME(Icons.Default.Home, "Home", HomeScreen),
    EXPLORE(Icons.Default.Search, "Explore", ExploreScreen),
    CREATE(Icons.Default.AddCircle, "Create", RecipeEditorRoute(mode = EditorMode.CREATE)),
    PROFILE(Icons.Default.Person, "Profile", ProfileRoute())
}
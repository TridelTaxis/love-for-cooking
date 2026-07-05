package com.example.lab2_g10_mad.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hasRoute
import com.example.lab2_g10_mad.ui.model.BottomBarDestination
import com.example.lab2_g10_mad.ui.theme.FourthTextcolor
import com.example.lab2_g10_mad.ui.theme.JakartaPlusSans
import com.example.lab2_g10_mad.ui.theme.SecondaryTextColor

@Composable
fun BottomNavBar(
    navController: NavController,
    currentDestination: NavDestination
) {
    NavigationBar(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(topStart = 40.dp, topEnd = 40.dp)),
        containerColor = Color(0xFFFDF0ED).copy(alpha = 0.25f),
        tonalElevation = 8.dp,
        windowInsets = NavigationBarDefaults.windowInsets
    ) {
        BottomBarDestination.entries.forEach { destination ->
            val isSelected = currentDestination.hasRoute(destination.route::class)

            NavigationBarItem(
                selected = isSelected,
                label = { Text(
                    destination.label,
                    fontSize = 11.sp,
                    fontFamily = JakartaPlusSans,
                    fontWeight = if (isSelected) FontWeight.ExtraBold else FontWeight.Bold,
                    color = if (isSelected) FourthTextcolor else SecondaryTextColor.copy(alpha = 0.6f)
                ) },
                icon = { Icon(
                    destination.icon,
                    contentDescription = destination.label,
                    //tint = if (isSelected) FourthTextcolor else SecondaryTextColor.copy(alpha = 0.6f)
                ) },
                onClick = {
                    navController.navigate(destination.route) {
                        popUpTo(navController.graph.startDestinationId) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                colors = NavigationBarItemDefaults.colors(
                    indicatorColor = FourthTextcolor.copy(alpha = 0.25f),
                    selectedIconColor = FourthTextcolor,
                    unselectedIconColor = SecondaryTextColor.copy(alpha = 0.6f),
                    selectedTextColor = FourthTextcolor,
                    unselectedTextColor = SecondaryTextColor.copy(alpha = 0.6f)
                )
            )
        }
    }
}

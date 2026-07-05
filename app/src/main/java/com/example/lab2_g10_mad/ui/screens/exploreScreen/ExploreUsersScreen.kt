package com.example.lab2_g10_mad.ui.screens.exploreScreen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lab2_g10_mad.R
import com.example.lab2_g10_mad.ui.theme.JakartaPlusSans
import com.example.lab2_g10_mad.ui.theme.Lab2_g10_madTheme
import com.example.lab2_g10_mad.ui.theme.PrimaryTextColor

private val ColorBrown = Color(0xFF3E211D)
private val ColorBackground = Color(0xFFFDF0ED)
private val ColorOrangeStart = Color(0xFFD94F2B)
private val ColorOrangeEnd = Color(0xFFB03A1A)
private val ColorDivider = Color(0xFFD94F2B)
private val ColorCardBg = Color(0xFFFEF7F5)
private val ColorFieldBg = Color(0xFFF9ECEA)
private val ColorHint = Color(0xFFBDA09A)

private val GradientOrange = Brush.horizontalGradient(
    colors = listOf(ColorOrangeStart, ColorOrangeEnd)
)

@Composable
fun ExploreUsersScreen(
    initialSelectedRoles: Set<String> = emptySet()
) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedRoles by remember { mutableStateOf(initialSelectedRoles) }
    var isUserTabSelected by remember { mutableStateOf(true) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ColorBackground)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 20.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        // Header
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_cutlery),
                contentDescription = null,
                tint = ColorOrangeEnd,
                modifier = Modifier.size(20.dp)
            )
            Text(
                text = "Love 4 cooking",
                color = ColorBrown,
                fontFamily = JakartaPlusSans,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp
            )
        }

        // Tab Selector
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            TabButton(
                text = "Recipes",
                isSelected = !isUserTabSelected,
                onClick = { isUserTabSelected = false }
            )
            TabButton(
                text = "Users",
                isSelected = isUserTabSelected,
                onClick = { isUserTabSelected = true }
            )
        }

        // Search Bar
        TextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            placeholder = {
                Text(
                    text = "Search for a @users",
                    color = ColorHint,
                    fontFamily = JakartaPlusSans,
                    fontSize = 15.sp
                )
            },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = null,
                    tint = ColorOrangeEnd,
                    modifier = Modifier.size(22.dp)
                )
            },
            colors = TextFieldDefaults.colors(
                unfocusedContainerColor = ColorFieldBg,
                focusedContainerColor = ColorFieldBg,
                unfocusedIndicatorColor = Color.Transparent,
                focusedIndicatorColor = Color.Transparent
            ),
            shape = RoundedCornerShape(50.dp),
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        // Section Title
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Box(
                modifier = Modifier
                    .width(28.dp)
                    .height(2.dp)
                    .background(ColorDivider)
            )
            Text(
                text = "COOKING ROLE",
                color = ColorOrangeEnd,
                fontFamily = JakartaPlusSans,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                letterSpacing = 1.sp
            )
        }

        // Role Cards
        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            val roles = listOf(
                Triple("Food Lover", "Here to explore and taste.", Icons.Default.Favorite),
                Triple("Pro Chef", "Precision and techniques.", Icons.Default.Star),
                Triple("Home Cook", "Daily meals for the family.", Icons.Default.Home),
                Triple("Content Creator", "Sharing my kitchen journey.", Icons.Default.PlayArrow)
            )

            roles.forEach { (title, desc, icon) ->
                RoleCard(
                    title = title,
                    description = desc,
                    icon = icon,
                    isSelected = selectedRoles.contains(title),
                    onClick = {
                        selectedRoles = if (selectedRoles.contains(title)) {
                            selectedRoles - title
                        } else {
                            selectedRoles + title
                        }
                    }
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Action Button
        Button(
            onClick = { /* TODO */ },
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp),
            shape = RoundedCornerShape(50.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
            contentPadding = PaddingValues()
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(GradientOrange),
                contentAlignment = Alignment.Center
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = "Show Users",
                        color = Color.White,
                        fontFamily = JakartaPlusSans,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 17.sp
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }

        // Reset Button
        TextButton(
            onClick = {
                selectedRoles = emptySet()
                searchQuery = ""
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "RESET FILTERS",
                color = ColorBrown.copy(alpha = 0.6f),
                fontFamily = JakartaPlusSans,
                fontWeight = FontWeight.Bold,
                fontSize = 13.sp,
                letterSpacing = 1.sp
            )
        }
    }
}

@Composable
private fun TabButton(
    text: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(20.dp))
            .background(if (isSelected) ColorOrangeEnd else ColorFieldBg)
            .clickable { onClick() }
            .padding(horizontal = 24.dp, vertical = 8.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = if (isSelected) Color.White else ColorBrown.copy(alpha = 0.5f),
            fontFamily = JakartaPlusSans,
            fontWeight = FontWeight.SemiBold,
            fontSize = 14.sp
        )
    }
}

@Composable
private fun RoleCard(
    title: String,
    description: String,
    icon: ImageVector,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) ColorOrangeEnd else ColorCardBg
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(
            modifier = Modifier
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = if (isSelected) Color.White else ColorOrangeEnd,
                modifier = Modifier.size(28.dp)
            )
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = title,
                    color = if (isSelected) Color.White else PrimaryTextColor,
                    fontFamily = JakartaPlusSans,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
                Text(
                    text = description,
                    color = if (isSelected) Color.White.copy(alpha = 0.8f) else PrimaryTextColor.copy(alpha = 0.6f),
                    fontFamily = JakartaPlusSans,
                    fontSize = 14.sp
                )
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun ExploreUsersScreenPreview() {
    Lab2_g10_madTheme {
        ExploreUsersScreen(initialSelectedRoles = setOf("Food Lover", "Pro Chef"))
    }
}

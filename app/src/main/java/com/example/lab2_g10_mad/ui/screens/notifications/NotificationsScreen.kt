package com.example.lab2_g10_mad.ui.screens.notifications

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.example.lab2_g10_mad.R
import com.example.lab2_g10_mad.domain.model.NotificationType
import com.example.lab2_g10_mad.ui.model.NotificationUI
import com.example.lab2_g10_mad.ui.theme.JakartaPlusSans
import com.example.lab2_g10_mad.ui.theme.Lab2_g10_madTheme
import com.example.lab2_g10_mad.ui.theme.PrimaryTextColor

private val ColorBrown       = Color(0xFF3E211D)
private val ColorOrangeStart = Color(0xFFD94F2B)
private val ColorBackground  = Color(0xFFFDF0ED)
private val ColorCardBg      = Color.White
private val ColorDetailBg    = Color(0xFFFEF7F5)
private val ColorOrangeEnd   = Color(0xFFB03A1A)
private val ColorMuted       = ColorBrown.copy(alpha = 0.6f)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotificationsPage(
    notifications: List<NotificationUI>,
    selectedFilter: String,
    onFilterSelected: (String) -> Unit,
    onBack: () -> Unit = {},
    onRecipeClick: (String) -> Unit = {}
) {
    Scaffold(
        containerColor = ColorBackground,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Notifications",
                        color = ColorBrown,
                        fontFamily = JakartaPlusSans,
                        fontWeight = FontWeight.Bold,
                        fontSize = 24.sp
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            painter = painterResource(id = R.drawable.arrow_icon),
                            contentDescription = "Back",
                            tint = ColorOrangeStart,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
            )
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding)) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
                    .padding(horizontal = 24.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                listOf("All Alerts", "Remixes", "Reviews", "Recommended").forEach { filter ->
                    val isSelected = selectedFilter == filter
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(20.dp))
                            .background(if (isSelected) ColorOrangeEnd else ColorCardBg)
                            .clickable { onFilterSelected(filter) }
                            .padding(horizontal = 16.dp, vertical = 8.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = filter,
                            color = if (isSelected) Color.White else ColorBrown.copy(alpha = 0.4f),
                            fontFamily = JakartaPlusSans,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 14.sp
                        )
                    }
                }
            }

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(24.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(notifications) { notification ->
                    NotificationItem(
                        notification = notification,
                        onRecipeClick = onRecipeClick
                    )
                }
            }
        }
    }
}

@Composable
fun NotificationItem(
    notification: NotificationUI,
    onRecipeClick: (String) -> Unit = {}
) {
    val messageText = when (notification.type) {
        NotificationType.REMIX -> "published a remix of your '${notification.recipe.recipeName}'!"
        NotificationType.REVIEW -> "gave your '${notification.recipe.recipeName}' ${notification.review.score} stars."
        NotificationType.RECOMMENDED -> "this recipe is recommended for you! '${notification.recipe.recipeName}'!"
        else -> notification.message
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = ColorCardBg),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.Top
            ) {
                AsyncImage(
                    model = notification.profile.userAvatarUrl,
                    contentDescription = null,
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape),
                    placeholder = painterResource(id = R.drawable.profile_image_placeholder),
                    error = painterResource(id = R.drawable.profile_image_placeholder),
                    contentScale = ContentScale.Crop
                )

                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    val annotatedString = buildAnnotatedString {
                        withStyle(style = SpanStyle(
                            color = ColorOrangeEnd,
                            fontWeight = FontWeight.Bold,
                            fontFamily = JakartaPlusSans
                        )) {
                            append(notification.profile.userName)
                        }
                        append(" ")
                        withStyle(style = SpanStyle(
                            color = ColorBrown,
                            fontFamily = JakartaPlusSans
                        )) {
                            append(messageText)
                        }
                    }
                    Text(text = annotatedString, fontSize = 15.sp, lineHeight = 20.sp)

                    when (notification.type) {
                        NotificationType.REMIX, NotificationType.RECOMMENDED -> {
                            RecipeSubCard(
                                name = notification.recipe.recipeName,
                                imageUrl = notification.recipe.recipeImageUrl,
                                onClick = { onRecipeClick(notification.recipe.recipeId) }
                            )
                        }
                        NotificationType.REVIEW -> {
                            if (notification.review.description.isNotBlank()) {
                                ReviewQuote(text = notification.review.description)
                            }
                        }
                        else -> {}
                    }

                    Text(
                        text = notification.timestamp,
                        color = ColorMuted,
                        fontFamily = JakartaPlusSans,
                        fontSize = 13.sp
                    )
                }
            }
        }
    }
}

@Composable
fun RecipeSubCard(
    name: String,
    imageUrl: String,
    onClick: () -> Unit = {}
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(ColorDetailBg)
            .clickable { onClick() }
            .padding(12.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            AsyncImage(
                model = imageUrl,
                contentDescription = null,
                modifier = Modifier
                    .size(50.dp)
                    .clip(RoundedCornerShape(8.dp)),
                placeholder = painterResource(id = R.drawable.recipie_card_placeholder),
                error = painterResource(id = R.drawable.recipie_card_placeholder),
                contentScale = ContentScale.Crop
            )
            Text(
                text = name,
                color = PrimaryTextColor,
                fontFamily = JakartaPlusSans,
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp,
                modifier = Modifier.weight(1f)
            )
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = null,
                tint = ColorBrown.copy(alpha = 0.3f),
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

@Composable
fun ReviewQuote(text: String) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(ColorDetailBg)
            .padding(16.dp)
    ) {
        Text(
            text = "\"$text\"",
            color = ColorBrown.copy(alpha = 0.7f),
            fontFamily = JakartaPlusSans,
            fontSize = 14.sp,
            lineHeight = 20.sp
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun NotificationsScreenPreview() {
    Lab2_g10_madTheme {
        NotificationsPage(
            notifications = emptyList(),
            selectedFilter = "All Alerts",
            onFilterSelected = {}
        )
    }
}
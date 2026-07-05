package com.example.lab2_g10_mad.ui.screens.profile

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.lab2_g10_mad.ui.components.authDialogs.LogoutConfirmationDialog
import com.example.lab2_g10_mad.domain.model.CookingRole
import com.example.lab2_g10_mad.ui.model.ProfileUI
import com.example.lab2_g10_mad.ui.components.Header
import com.example.lab2_g10_mad.ui.components.buttons.PrimaryButton
import com.example.lab2_g10_mad.ui.components.buttons.ShoppingListButton
import com.example.lab2_g10_mad.ui.components.editView.ProfileImage
import com.example.lab2_g10_mad.ui.components.profile.ProfileCreations
import com.example.lab2_g10_mad.ui.components.profile.ProfileDescription
import com.example.lab2_g10_mad.ui.components.profile.ProfileInfoChips
import com.example.lab2_g10_mad.ui.components.profile.ProfileMakeThemAgain
import com.example.lab2_g10_mad.ui.components.profile.ProfileSavedRecipes
import com.example.lab2_g10_mad.ui.theme.BackgroundPink
import com.example.lab2_g10_mad.ui.theme.FourthTextcolor

@Composable
fun ProfilePage(
    profile: ProfileUI?,
    isProfileFollowed: Boolean = false,
    followersCount: Int = 0,
    onEditClick: () -> Unit = {},
    onClickRecipe: (String) -> Unit = {},
    isMine: Boolean = false,
    onShoppingList: () -> Unit = {},
    onLogout: () -> Unit = {},
    onBack: () -> Unit = {},
    onFollowClick: () -> Unit = {},
    onClickViewAllCreations: () -> Unit = {},
    onClickViewAllDone: () -> Unit = {},
    onClickViewAllSaved: () -> Unit = {},
    showLogoutDialog: Boolean = false,
    onLogoutRequest: () -> Unit = {},
    onLogoutDismiss: () -> Unit = {}
) {
    ProfilePageContent(
        profileUI = profile ?: ProfileUI(),
        isProfileFollowed,
        followersCount,
        onEditClick,
        isOwner = isMine,
        onClickRecipe,
        onShoppingList,
        onLogout = onLogout,
        onBack = onBack,
        onFollowClick,
        onClickViewAllCreations,
        onClickViewAllDone,
        onClickViewAllSaved,
        showLogoutDialog = showLogoutDialog,
        onLogoutRequest = onLogoutRequest,
        onLogoutDismiss = onLogoutDismiss
    )
}
@Composable
fun ProfilePageContent(
    profileUI: ProfileUI,
    isProfileFollowed: Boolean,
    followersCount: Int,
    onEditClick: () -> Unit,
    isOwner: Boolean,
    onClickRecipe: (String) -> Unit = {},
    onShoppingList: () -> Unit = {},
    onLogout: () -> Unit = {},
    onBack: () -> Unit = {},
    onFollowClick: () -> Unit,
    onClickViewAllCreations: () -> Unit = {},
    onClickViewAllDone: () -> Unit = {},
    onClickViewAllSaved: () -> Unit = {},
    showLogoutDialog: Boolean = false,
    onLogoutRequest: () -> Unit = {},
    onLogoutDismiss: () -> Unit = {}
){
    val configuration = LocalConfiguration.current
    val isLandScape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE
    val paddingValue = if (isLandScape) 20.dp else 10.dp

    if (showLogoutDialog) {
        LogoutConfirmationDialog(
            onConfirm = onLogout,
            onDismiss = onLogoutDismiss
        )
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = BackgroundPink
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .verticalScroll(rememberScrollState())
                .padding(innerPadding)
                .padding(paddingValue)
        ) {
            Header(
                isOwner = isOwner,
                onEditClick = onEditClick,
                onLogout = onLogoutRequest,
                onBack = onBack
            )
            if (isLandScape) {
                ProfilePageContentLandscape(
                    profileUI,
                    isOwner,
                    onClickRecipe,
                    onShoppingList,
                    onClickViewAllCreations,
                    onClickViewAllDone,
                    onClickViewAllSaved
                )
            } else {
                ProfilePageContentPortrait(
                    profileUI,
                    isProfileFollowed,
                    followersCount,
                    isOwner,
                    onClickRecipe,
                    onShoppingList,
                    onFollowClick,
                    onClickViewAllCreations,
                    onClickViewAllDone,
                    onClickViewAllSaved
                )
                }
            }
        }
    }
@Composable
fun ProfilePageContentLandscape(
    profileUI: ProfileUI,
    isOwner: Boolean,
    onClickRecipe: (String) -> Unit = {},
    onShoppingList: () -> Unit = {},
    onClickViewAllCreations: () -> Unit = {},
    onClickViewAllDone: () -> Unit = {},
    onClickViewAllSaved: () -> Unit = {}
){
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(0.3f),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(15.dp)
        ) {
            ProfileImage(
                size = 150.dp,
                imageURL = profileUI.profileImageURL
            )
            ProfileDescription(
                fullName = profileUI.fullName,
                tag = profileUI.tag,
                description = profileUI.description
            )
            if (!isOwner) {
                PrimaryButton("Follow", modifier = Modifier.fillMaxWidth())
            } else {
                PrimaryButton(onClick = onShoppingList)
            }
            ProfileInfoChips(
                followerNumber = profileUI.followersNumber,
                recipeNumber = profileUI.recipesNumber
            )
        }
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(0.7f),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            ProfileCreations(profileUI.postedRecipes, isOwner, onClickRecipe, onClickViewAllCreations)
            if (isOwner) {
                ProfileMakeThemAgain(profileUI.doneRecipes, onClickRecipe, onClickViewAllDone)
                ProfileSavedRecipes(recipeCards = profileUI.savedRecipes, onClickRecipe, onClickViewAllSaved)
            }
        }
    }
}

@Composable
fun ProfilePageContentPortrait(
    profileUI: ProfileUI,
    isProfileFollowed: Boolean,
    followersCount: Int,
    isOwner: Boolean,
    onClickRecipe: (String) -> Unit = {},
    onShoppingList: () -> Unit = {},
    onFollowClick: () -> Unit = {},
    onClickViewAllCreations: () -> Unit = {},
    onClickViewAllDone: () -> Unit = {},
    onClickViewAllSaved: () -> Unit = {}
){
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(15.dp)
    ) {
        ProfileImage(
            size = 150.dp,
            imageURL = profileUI.profileImageURL
        )
        ProfileDescription(
            fullName = profileUI.fullName,
            tag = profileUI.tag,
            description = profileUI.description
        )
        if (!isOwner) {
            val buttonText = if (isProfileFollowed) "Unfollow" else "Follow"
            val buttonColor = if (isProfileFollowed) FourthTextcolor.copy(0.5f) else FourthTextcolor
            PrimaryButton(
                buttonText,
                onClick = onFollowClick,
                modifier = Modifier.fillMaxWidth(),
                containerColor = buttonColor)
        } else {
            ShoppingListButton(onShoppingList)
        }
        ProfileInfoChips(
            followerNumber = followersCount,
            recipeNumber = profileUI.recipesNumber
        )
        ProfileCreations(profileUI.postedRecipes, isOwner, onClickRecipe, onClickViewAllCreations)
        if (isOwner) {
            ProfileMakeThemAgain(profileUI.doneRecipes, onClickRecipe, onClickViewAllDone)
            ProfileSavedRecipes(recipeCards = profileUI.savedRecipes, onClickRecipe, onClickViewAllSaved)
        }
    }
}



@Preview(showBackground = true)
@Composable
fun ProfilePagePreview() {
    ProfilePage(
        profile = ProfileUI(
            id = "",
            profileImageURL = "",
            followersNumber = 0,
            recipesNumber = 0,
            description = "Passionate about traditional Italian\n" +
                    "flavors with a modern twist. Based in\n" +
                    "Rome. I believe every ingredient has a\n" +
                    "story that deserves to be told through\n" +
                    "texture and heat.",
            fullName = "Giovanni Giorgio",
            tag = "@giorgio",
            postedRecipes = emptyList(),
            doneRecipes = emptyList(),
            savedRecipes = emptyList(),
            preferredCuisines = emptyList(),
            favoriteIngredients = emptyList(),
            dietaryNeeds = emptyList(),
            cookingRole = CookingRole()
        ),
        isMine = true
    )

}
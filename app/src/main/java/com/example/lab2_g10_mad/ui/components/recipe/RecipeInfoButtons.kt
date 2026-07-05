package com.example.lab2_g10_mad.ui.components.recipe

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.lab2_g10_mad.ui.components.buttons.PersonalizeAndRemixButton
import com.example.lab2_g10_mad.ui.components.buttons.SaveRecipeButton
import com.example.lab2_g10_mad.ui.components.buttons.TryNowButton

@Composable
fun RecipeInfoButtons() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 12.dp),
    ) {
        Row(modifier = Modifier.padding(bottom = 12.dp)) {
            PersonalizeAndRemixButton()
        }
        Row(modifier = Modifier.padding(bottom = 12.dp)) {
            SaveRecipeButton()
        }
        Row {
            TryNowButton()
        }
    }
}


@Preview(showBackground = false)
@Composable
fun RecipeInfoButtonsPreview() {
    RecipeInfoButtons()
}
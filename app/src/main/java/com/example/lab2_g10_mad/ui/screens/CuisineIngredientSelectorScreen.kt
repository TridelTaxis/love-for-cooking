package com.example.lab2_g10_mad.ui.screens


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lab2_g10_mad.ui.components.buttons.PrimaryButton
import com.example.lab2_g10_mad.ui.components.editView.SearchBar
import com.example.lab2_g10_mad.ui.components.editView.SelectableItemRow
import com.example.lab2_g10_mad.ui.model.IngredientUI
import com.example.lab2_g10_mad.ui.theme.BackgroundPink
import com.example.lab2_g10_mad.ui.theme.FourthTextcolor
import com.example.lab2_g10_mad.ui.theme.PrimaryTextColor
import com.example.lab2_g10_mad.ui.theme.SecondaryTextColor

interface CuisineIngredient{
    val id: String
    val name: String
    val imageURL: String
    val description: String
    val isSelected: Boolean
}

@Composable
fun CuisineIngredientSelectorScreen(
    elementList: List<CuisineIngredient>,
    onToggle: (id: String) -> Unit,
    onSave: () -> Unit,
    onBack: () -> Unit,
    onQueryChange: (String) -> Unit,
    query: String = ""
) {

    Scaffold(
        containerColor = BackgroundPink,
        topBar = {
            Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 16.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = FourthTextcolor
                        )
                    }
                    Text(
                        text = "Love 4 cooking",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryTextColor
                    )
                }
            }
        },
        bottomBar = {
            PrimaryButton(
                text = "Apply Selection →",
                onClick = onSave,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 16.dp)
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(horizontal = 20.dp)
        ) {
            Text(
                text = "Select your favorite culinary styles to personalize your feed.",
                fontSize = 14.sp,
                color = SecondaryTextColor
            )

            Spacer(modifier = Modifier.height(16.dp))

            SearchBar(
                value = query,
                onValueChange = onQueryChange,
                placeholder = "Search national cuisines..."
            )

            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(bottom = 20.dp)
            ) {
                val sortedList = elementList.sortedByDescending { it.isSelected }

                items(
                    items = sortedList,
                    key = { it.id }
                ) { element ->
                    SelectableItemRow(
                        title = element.name,
                        subtitle = "Culinary style",
                        isSelected = element.isSelected,
                        onSelect = { onToggle(element.id) }
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun IngredientSelectorPreview() {
}
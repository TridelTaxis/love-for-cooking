package com.example.lab2_g10_mad.ui.components.explorePage

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.input.TextFieldValue

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExploreSearchBar(
    query: TextFieldValue,
    onQueryChange: (TextFieldValue) -> Unit,
    onActiveChange: (Boolean) -> Unit = {},
    modifier: Modifier = Modifier,
    itemToSearch: String
) {
    SearchBar(
        inputField = {
            SearchBarDefaults.InputField(
                query = query.text,
                onQueryChange = { newText ->
                    onQueryChange(TextFieldValue(newText, TextRange(newText.length)))
                },
                onSearch = {},
                expanded = false,
                onExpandedChange = onActiveChange,
                placeholder = { Text("Search for $itemToSearch", color = Color.Gray) },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                trailingIcon = {
                    if (query.text.isNotEmpty()) {
                        IconButton(onClick = { onQueryChange(TextFieldValue("")) }) {
                            Icon(Icons.Default.Clear, null)
                        }
                    }
                }
            )
        },
        expanded = false,
        onExpandedChange = { },
        modifier = modifier.fillMaxWidth(),
        colors = SearchBarDefaults.colors(
            containerColor = MaterialTheme.colorScheme.surface,
            dividerColor = Color.Transparent
        )
    ) {
    }
}
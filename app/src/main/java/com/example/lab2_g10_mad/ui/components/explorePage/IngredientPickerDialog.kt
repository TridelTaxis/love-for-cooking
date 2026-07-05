package com.example.lab2_g10_mad.ui.components.explorePage

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.lab2_g10_mad.domain.model.Ingredient

@Composable
fun IngredientPickerDialog(
    ingredients: List<Ingredient>,
    onDismiss: () -> Unit,
    onConfirm: (String) -> Unit
) {

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Select Ingredient") },
        text = {
            Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                if (ingredients.isEmpty()) {
                    Text("No ingredients available.")
                } else {
                    ingredients.forEach { ing ->
                        TextButton(
                            onClick = { onConfirm(ing.name) },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = ing.name,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) { Text("Close") }
        }
    )
}

package com.example.lab2_g10_mad.ui.components.editView

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lab2_g10_mad.ui.components.createRecipe.AddButton
import com.example.lab2_g10_mad.ui.`interface`.SelectableItem
import com.example.lab2_g10_mad.ui.theme.FourthTextcolor

@Composable
fun ChipGroup(
    chips: List<SelectableItem>,
    onRemoveChip: (SelectableItem) -> Unit,
    onMoreClick: () -> Unit,
    buttonLabel: String = "More",
    modifier: Modifier = Modifier
) {
    val totalItems = chips.size + 1

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        val rows = (0 until chips.size).chunked(2)

        rows.forEach { rowIndices ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                rowIndices.forEach { index ->
                    val item = chips[index]
                    SelectableChip(
                        label = item,
                        onRemove = { onRemoveChip(item) },
                        modifier = Modifier.weight(1f)
                    )
                }
                if (rowIndices.size == 1) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }


        AddButton(
            label = buttonLabel,
            onClick = onMoreClick,
            modifier = Modifier.fillMaxWidth()
        )
    }
}
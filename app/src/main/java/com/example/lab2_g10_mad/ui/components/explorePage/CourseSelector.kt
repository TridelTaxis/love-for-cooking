package com.example.lab2_g10_mad.ui.components.explorePage

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lab2_g10_mad.ui.theme.BrownTextColor
import com.example.lab2_g10_mad.ui.theme.SecondaryTextColor

//TODO per fare stare zitto il compilatore
data class RecipeType(val id: Int = -1)
data class CourseDisplayData(
    val type: RecipeType,
    val title: String,
    val description: String,
    val icon: ImageVector,
    val color: Color
)

@Composable
fun CourseSelector(
    selectedType: RecipeType?,
    onTypeSelected: (RecipeType?) -> Unit,
    courseOptions: List<CourseDisplayData>
) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        courseOptions.forEach { course ->
            val isSelected = selectedType == course.type

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        onTypeSelected(if (isSelected) null else course.type)
                    },
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (isSelected) course.color.copy(alpha = 0.2f) else Color.White
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = if (isSelected) 0.dp else 2.dp)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        modifier = Modifier.size(48.dp),
                        shape = CircleShape,
                        color = course.color
                    ) {
                        Icon(
                            imageVector = course.icon,
                            contentDescription = null,
                            modifier = Modifier.padding(12.dp),
                            tint = Color.White
                        )
                    }

                    Column(modifier = Modifier.padding(start = 16.dp)) {
                        Text(
                            text = course.title,
                            style = TextStyle(
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp,
                                color = BrownTextColor
                            )
                        )
                        Text(
                            text = course.description,
                            style = TextStyle(fontSize = 12.sp, color = SecondaryTextColor)
                        )
                    }
                }
            }
        }
    }
}
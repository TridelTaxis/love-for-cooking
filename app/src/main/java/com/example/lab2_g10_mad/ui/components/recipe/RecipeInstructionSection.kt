package com.example.lab2_g10_mad.ui.components.recipe

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lab2_g10_mad.R
import com.example.lab2_g10_mad.domain.model.CookingStep
import com.example.lab2_g10_mad.ui.model.InstructionStep
import com.example.lab2_g10_mad.ui.theme.PrimaryTextColor


@Composable
fun RecipeInstructionSection(instructionSteps: List<CookingStep>) {
    Card(
        modifier = Modifier
            .fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(modifier = Modifier.padding(horizontal = 24.dp, vertical = 16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "Cooking Instructions",
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 24.sp,
                    color = PrimaryTextColor,
                    textAlign = TextAlign.Start
                )
            }

            instructionSteps.forEachIndexed { index, instructionStep ->
                RecipeStepItem(
                    stepNumber = index.toString(),
                    description = instructionStep.description,
                    image = instructionStep.imageURL,
                )
            }
        }
    }
}

@Preview
@Composable
fun RecipeInstructionSectionPreview() {
    val instructionSteps = listOf(
        CookingStep(
            "Bring a large pot of salted water to boil. Add spaghetti and cook until al dente. Reserve about a cup of pasta water before draining.",
            "https://placeholdpicsum.dev/photo/id/978/600/400"
        ),
        CookingStep(
            "While the pasta cooks, sauté the cubed guanciale in a large pan over medium heat until the fat has rendered and the pork is golden and crispy.",
            "https://placeholdpicsum.dev/photo/id/964/600/400"
        ),
    )
    RecipeInstructionSection(instructionSteps)
}

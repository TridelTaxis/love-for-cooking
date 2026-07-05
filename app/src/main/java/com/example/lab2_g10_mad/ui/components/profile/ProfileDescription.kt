package com.example.lab2_g10_mad.ui.components.profile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.lab2_g10_mad.ui.components.titles.PrimaryText
import com.example.lab2_g10_mad.ui.components.titles.SubTitle
import com.example.lab2_g10_mad.ui.components.titles.Title

@Composable
fun ProfileDescription(
    fullName: String = "Elena Rossi",
    tag: String = "@elena_rossi",
    description: String = "I really like cousins from all over the world"
){
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Title(
            text = fullName
        )
        SubTitle(
            text = tag
        )
        PrimaryText(
            text = description
        )
    }
}

@Composable
@Preview(showBackground = true)
fun ProfileDescriptionPreview(){
    ProfileDescription()
}
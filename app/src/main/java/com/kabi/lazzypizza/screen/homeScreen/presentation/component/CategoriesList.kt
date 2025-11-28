package com.kabi.lazzypizza.screen.homeScreen.presentation.component

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import com.kabi.lazzypizza.util.instrumentSans

@Composable
fun CategoryHeader(
    text: String,
    modifier: Modifier = Modifier
) {
    Text(
        text = text,
        fontSize = 16.sp,
        fontFamily = instrumentSans,
        color = Color(0xFF627686),
        textAlign = TextAlign.Start,
        fontWeight = FontWeight.Medium,
        modifier = modifier
            .fillMaxWidth()
    )
}

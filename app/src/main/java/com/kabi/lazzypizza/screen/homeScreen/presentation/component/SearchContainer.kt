package com.kabi.lazzypizza.screen.homeScreen.presentation.component

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kabi.lazzypizza.util.instrumentSans
import com.kabi.lazzypizza.core.presentation.theme.Search

@Composable
fun SearchContainer(
    searchItem: String,
    onSearchItemChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = searchItem,
        onValueChange = onSearchItemChange,
        modifier = modifier,
        textStyle = TextStyle(
            color = Color(0xFF03131F),
            fontFamily = instrumentSans,
            fontWeight = FontWeight.Normal,
            fontSize = 20.sp
        ),
        placeholder = {
            Text(
                text = "Search for delicious food...",
                color = Color(0xFF627686),
                fontFamily = instrumentSans,
                fontWeight = FontWeight.Normal
            )
        },
        leadingIcon = {
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = "Search Icon",
                tint = Color(0xFFF36B50)
            )
        },
        singleLine = true,
        shape = RoundedCornerShape(100f),
        colors = OutlinedTextFieldDefaults.colors(
            unfocusedBorderColor = Color(0xFF627686),
            focusedBorderColor = Color(0xFF627686)
        )
    )
}

@Preview
@Composable
private fun SearchContainerPreview() {
    SearchContainer(
        searchItem = "",
        onSearchItemChange = {},
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
    )
}
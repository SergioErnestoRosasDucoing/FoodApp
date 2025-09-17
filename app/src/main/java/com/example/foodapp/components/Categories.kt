package com.example.foodapp.components

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.foodapp.mocks.MockCategories

@Composable
fun Categories(){
// Row para nuestras categorías
    Row (

    ) {
        Text(
            text = "Nuestras categorías",
            color = Color.DarkGray,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )
    }

    // LazyRow para las categorias
    LazyRow (
        contentPadding = PaddingValues(vertical = 12.dp),
    ) {
        items(MockCategories) { c ->
            CategoryIcon(category = c)
        }
    }
}
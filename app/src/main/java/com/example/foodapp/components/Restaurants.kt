package com.example.foodapp.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.foodapp.mocks.MockRestaurants

@Composable
fun Restaurants() {
    // Row para busca los mejores restaurantes
    Row (

    ){
        Text(
            text = "Busca los mejores\nrestaurantes",
            color = Color.DarkGray,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )
    }

    // LazyRow para los restaurantes
    LazyRow (

    ) {
        items(MockRestaurants) { res ->
            RestaurantIcon(restaurant = res)
        }
    }
}
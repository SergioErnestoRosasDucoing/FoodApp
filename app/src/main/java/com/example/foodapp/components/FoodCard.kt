package com.example.foodapp.components

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.example.foodapp.R
import com.example.foodapp.models.Food
import com.example.foodapp.ui.theme.BrandOrange
import com.example.foodapp.ui.theme.StarGreen

@Composable
fun FoodCard(food: Food) {
    Column (

    ){
        Box(
            modifier = Modifier
                .height(160.dp)
                .fillMaxWidth()
        ) {
            AsyncImage(
                model = food.image,
                contentDescription = food.image,
                modifier = Modifier
                    .fillMaxSize(),
                placeholder = painterResource(R.drawable.ic_launcher_background),
                contentScale = ContentScale.Fit,
                onError = { error ->
                    Log.e("CoilError", "Error al cargar la imagen: ${error.result.throwable}")
                }

            )
            Box(
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .clip(RoundedCornerShape(16.dp))
                    .background(BrandOrange)
                    .padding(12.dp)
            ) {
                Text(
                    text = "$${food.price}",
                    color = Color.White,
                )
            }
        }
        Row (
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp)
        ){
            Icon(
                imageVector = Icons.Default.Star,
                contentDescription = "Rating",
                tint = StarGreen,
                modifier = Modifier.size(20.dp)
            )
            Text(
                text = "${food.rating} ${food.name}",
                fontSize = 16.sp
            )
        }
    }
}
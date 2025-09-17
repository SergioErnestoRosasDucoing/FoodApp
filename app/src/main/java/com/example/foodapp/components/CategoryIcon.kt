package com.example.foodapp.components

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.foodapp.R
import com.example.foodapp.models.Category
import com.example.foodapp.ui.theme.BrandOrange

@Composable
fun CategoryIcon(category: Category) {

    Column (
        modifier = Modifier
            .width(115.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Box(
            modifier = Modifier
                .size(90.dp)
                .clip(CircleShape)
                .background(BrandOrange)

        ){
            AsyncImage(
                model = category.image,
                contentDescription = category.categoryName,
                modifier = Modifier
                    .size(75.dp)
                    .align(Alignment.Center),
                placeholder = painterResource(R.drawable.ic_launcher_background),
                contentScale = ContentScale.Crop,
                onError = { error ->
                    Log.e("CoilError", "Error al cargar la imagen: ${error.result.throwable}")
                }

            )
        }
        Text(category.categoryName)
    }


}
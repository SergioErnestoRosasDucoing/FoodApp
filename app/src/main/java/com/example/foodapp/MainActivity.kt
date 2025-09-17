package com.example.foodapp

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.example.foodapp.models.Category
import com.example.foodapp.models.MockCategories
import com.example.foodapp.ui.theme.BrandOrange
import com.example.foodapp.ui.theme.FoodAppTheme
import com.example.foodapp.components.CategoryIcon
import com.example.foodapp.components.FoodCard
import com.example.foodapp.components.RestaurantIcon
import com.example.foodapp.models.Food
import com.example.foodapp.models.MockFoods
import com.example.foodapp.models.MockRestaurants
import com.example.foodapp.models.Restaurant
import com.example.foodapp.ui.theme.StarGreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FoodAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    HomeScreen()
                }
            }
        }
    }
}

@Composable
fun HomeScreen(){
    Column (
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 20.dp)
            .padding(all = 20.dp)
    ) {
        // Row para barra superior
        Row (
            modifier = Modifier
                .padding(bottom = 20.dp)

        ){
            Icon(
                imageVector = Icons.Default.AccountCircle,
                contentDescription = "Cuenta",
                )
            Text(
                text = "Hola, Sergio",
                modifier = Modifier
                    .weight(1f)
                )
            Icon(
                imageVector =  Icons.AutoMirrored.Filled.ExitToApp,
                contentDescription =  "Logout",
                )
        }

        // Row para nuestras categorías
        Row (

        ) {
            Text(
                text = "Nuestras categorías"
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

        // Row para busca los mejores restaurantes
        Row (

        ){
            Text(
                text = "Busca los mejores restaurantes"
            )
        }

        // LazyRow para los restaurantes
        LazyRow (

        ) {
            items(MockRestaurants) { res ->
                RestaurantIcon(restaurant = res)
            }
        }

        // Row para nuestras mejores comidas
        Row (

        ){
            Text(
                text = "Nuestras mejores comidas"
            )
        }

        // LazyColumn para las comidas
        LazyVerticalGrid (
            columns = GridCells.Fixed(2),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 600.dp) // alto suficiente para ver ítems
        ) {
            items(MockFoods) { f ->
                FoodCard(food = f)
            }
        }
    }
}



@Preview(
    showBackground = true,
    showSystemUi = true,
    device = Devices.PIXEL_7
)
@Composable
fun HomeScreenPreview() {
    FoodAppTheme {
        HomeScreen()
    }
}
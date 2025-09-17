package com.example.foodapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.foodapp.ui.theme.FoodAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FoodAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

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
            .padding(15.dp)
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

        ) {
            Box(
                modifier = Modifier
                    .size(50.dp)
                    .clip(CircleShape)
                    .background(Color.Red),
                contentAlignment = Alignment.Center
            ) {
                Image(

                )
            }
        }

        // Row para busca los mejores restaurantes
        Row (

        ){

        }

        // LazyRow para los restaurantes
        LazyRow (

        ) {

        }

        // Row para nuestras mejores comidas
        Row (

        ){
            
        }

        // LazyColumn para las comidas
        LazyColumn (

        ) {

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
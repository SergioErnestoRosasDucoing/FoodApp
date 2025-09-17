package com.example.foodapp.models

data class Restaurant(
    val restaurantName : String,
    val image : String
)

val MockRestaurants = listOf(
    Restaurant("Burger King", "https://static.vecteezy.com/system/resources/previews/019/909/686/non_2x/burger-king-transparent-burger-king-free-free-png.png"),
    Restaurant("McDonald's", "https://1000marcas.net/wp-content/uploads/2019/11/McDonalds-logo.png"),
    Restaurant("KFC", "https://cdn.iconscout.com/icon/free/png-256/free-kfc-icon-svg-download-png-226243.png"),
    Restaurant("Subway", "https://logos-world.net/wp-content/uploads/2023/01/Subway-Logo.png"),
    Restaurant("Pizza Hut", "https://upload.wikimedia.org/wikipedia/commons/thumb/1/17/Pizza_Hut_international_logo_2014.svg/1200px-Pizza_Hut_international_logo_2014.svg.png"),
    Restaurant("Domino's", "https://upload.wikimedia.org/wikipedia/commons/thumb/7/74/Dominos_pizza_logo.svg/500px-Dominos_pizza_logo.svg.png")
)
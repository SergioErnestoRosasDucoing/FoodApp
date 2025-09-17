package com.example.foodapp.models

data class Category(
    val categoryName : String,
    val image : String
)

val MockCategories = listOf(
    Category("Fast Food", "https://cdn-icons-png.flaticon.com/512/7997/7997011.png"),
    Category("Chinese", "https://cdn-icons-png.flaticon.com/512/1046/1046791.png"),
    Category("Italian", "https://cdn-icons-png.flaticon.com/512/6045/6045709.png"),
    Category("Mexican", "https://cdn-icons-png.flaticon.com/512/6313/6313620.png"),
    Category("Desserts", "https://cdn-icons-png.flaticon.com/512/7182/7182828.png"),
    Category("Healthy", "https://cdn-icons-png.flaticon.com/512/5562/5562062.png")
)


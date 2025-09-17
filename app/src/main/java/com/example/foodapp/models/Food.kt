package com.example.foodapp.models

data class Food(
    val name : String,
    val image : String,
    val rating: Double,
    val price: Double
)

val MockFoods = listOf(
    Food("Whopper", "https://bk-latam-prod.s3.amazonaws.com/sites/burgerking.latam/files/BK_Web_WHOPPER_500X540px.png", 4.5, 99.8),
    Food("Chicken Fries", "https://burgerking.com.mt/wp-content/uploads/2020/03/Chicken-fries-500-x-500.png", 4.3, 59.8),
    Food("Big Mac", "https://wallpapers.com/images/hd/big-mac-close-up-5rkpe1pbc6gkrlh7-2.jpg", 4.6, 79.8),
    Food("McFlurry", "https://i.pinimg.com/originals/ed/3e/6a/ed3e6a13bb8894be9ebbfa703e339387.png", 4.7, 49.8),
    Food("Tacos al pastor", "https://static.vecteezy.com/system/resources/thumbnails/046/389/171/small/mexican-tacos-al-pastor-with-pineapple-on-the-transparent-background-format-png.png", 4.9, 87.6)

)

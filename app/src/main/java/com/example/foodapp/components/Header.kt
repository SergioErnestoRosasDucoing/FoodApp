package com.example.foodapp.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.foodapp.ui.theme.BrandOrange
import okhttp3.internal.http2.Header

@Composable
fun Header() {
    // Row para barra superior
    Row (
        modifier = Modifier
            .padding(bottom = 22.dp),
        verticalAlignment = Alignment.CenterVertically
    ){
        Icon(
            imageVector = Icons.Default.AccountCircle,
            contentDescription = "Cuenta",
            tint = BrandOrange,
            modifier = Modifier
                .size(32.dp)
        )

        Text(
            text = "Hola, Sergio",
            modifier = Modifier
                .padding(start = 7.dp)
                .weight(1f),
            color = Color.DarkGray,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )
        Button(
            onClick = {}
        ) {
            Icon(
                imageVector =  Icons.AutoMirrored.Filled.ExitToApp,
                contentDescription =  "Logout",
                tint = BrandOrange,
                modifier = Modifier.size(32.dp)
            )
        }

    }
}
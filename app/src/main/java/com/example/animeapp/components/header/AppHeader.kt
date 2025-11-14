package com.example.animeapp.components.header



import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun AppHeader(title: String){
    Column(
        modifier= Modifier
            .fillMaxWidth()
    ) {
        Text(title,
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(229, 154, 179, 255))
                .padding(vertical = 12.dp),
            color=Color.White,
            fontSize = 40.sp,
            textAlign = TextAlign.Center,
            fontFamily = FontFamily.Cursive
        )

    }
}

@Composable
fun AppMiniHeader(title: String){
    Column(
        modifier= Modifier
            .fillMaxWidth()
            .height(45.dp)
            .background(Color(190,140,150))
    ) {
        Text(title,
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(190,140,150))
                .padding(vertical = 4.dp),
            color=Color.White,
            fontSize = 35.sp,
            textAlign = TextAlign.Center,
            fontFamily = FontFamily.Cursive
        )

    }
}
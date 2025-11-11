package com.example.animeapp.screens.animes

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import com.example.animeapp.data.Anime


@Composable
fun AnimeItem(anime: Anime) {

    Column(
        modifier = Modifier
            .padding(8.dp))
    {
        Text(text = anime.title)
        Text(text = "ID: ${anime.id}")

        Image(
            painter = rememberAsyncImagePainter(anime.images.jpg.image),
            contentDescription = anime.title,
            modifier = Modifier.size(120.dp)
        )
    }
}

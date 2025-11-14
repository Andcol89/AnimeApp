package com.example.animeapp.screens.home

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.animeapp.components.animes.AnimeList
import com.example.animeapp.components.header.AppHeader

@Composable
fun HomeScreen(
    onAnimeClick: (Int) -> Unit,
    animeVm: HomeScreenViewModel = viewModel()
) {
    AppHeader("Anime serier")

    val animes = animeVm.animes
    val isLoading = animeVm.isLoadingAnime
    val error = animeVm.error

    Column(
        modifier = Modifier
            .padding(32.dp)
            .padding(top = 55.dp)
    ) {


        if (isLoading) {
            Text(text = "Loading ..")
        } else if (error != null) {
            Text(text = "feil: $error")

        } else {
            AnimeList(
                animes = animes,
                onAnimeClick = onAnimeClick
            )
        }

    }
}
package com.example.animeapp.screens.animeDetails

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun AnimeDetailsScreen(
    animeId: Int,
    onBack: () -> Unit,
    animeVm: AnimeDetailsViewModel = viewModel()
){
    val animeDetails by animeVm.anime.collectAsState()

    LaunchedEffect(animeId) {
        animeVm.load(animeId)
    }



    Column(modifier = Modifier
        .fillMaxSize()
        .padding(top = 45.dp)
        .padding(horizontal = 16.dp)

    ) {
        Button(onClick = onBack) { Text("Tilbake") }
        Spacer(Modifier
            .height(45.dp)
        )

        if (animeVm.isLoading){
            Text("Laster..")
        } else if (animeVm.error != null) {
            Text("Feil: ${animeVm.error}")
        } else if (animeDetails != null) {

            val details = animeDetails!! // "Jeg garanterer at denne verdien ikke er null"


            Text(text = details.title)

            Text("ID: ${details.id}")
        } else {

            Text("Ingen data.")


        }





    }

}
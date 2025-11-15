package com.example.animeapp.screens.animeDetails

import androidx.compose.foundation.Image
import androidx.compose.foundation.content.MediaType.Companion.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.rememberAsyncImagePainter
import com.example.animeapp.components.header.AppHeader

@Composable
fun AnimeDetailsScreen(
    animeId: Int,
    onBack: () -> Unit,
    animeVm: AnimeDetailsViewModel = viewModel()
){
    AppHeader("Anime info")

    val animeDetails by animeVm.anime.collectAsState()

    val scrollState = rememberScrollState() //scroll

    LaunchedEffect(animeId) {
        animeVm.load(animeId)
    }



    Column(modifier = Modifier
        .fillMaxSize()
        .padding(top = 45.dp)
        .padding(horizontal = 16.dp)
        .verticalScroll(scrollState) //scroll

    ) {
        Button(onClick = onBack,
            modifier = Modifier
                .padding(top = 35.dp)
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Tilbake"
            )


        }
        Spacer(Modifier
            .height(20.dp)

        )

                                //Viser tilbakemelding til bruker ut i fra hva som har skjedd
        if (animeVm.isLoading){
            Text("Laster..")
        } else if (animeVm.error != null) {
            Text("Feil: ${animeVm.error}")
        } else if (animeDetails != null) {

            val details = animeDetails!! //  Vi sørger for at verdien ikke er null.
                                         //  vi kan bruke denne her fordi vi har allerde i "else if" sjekket at det ikke er null.
                                         //  Kan kalle varaiblen for anime egentlig men bestemte oss for details.


            // - Design

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 5.dp),
                horizontalAlignment = Alignment.Start


            ) {

                Text(text = details.title + " (ID: ${details.id})")

                Spacer(Modifier.height(24.dp))


                //Her så vi at ofte ble informasjonen satt til "null".
                // Da kan du bruke ?: som gir oss muligheten til å vise noe annet en null.

                Text(text = "${details.year ?: "Unknown year"}  -  ${details.ageRating ?: "(No age rating)"}  -  ${details.duration ?: "lenght not specified"}",
                    fontSize = 14.sp)



                Row(

                        verticalAlignment = Alignment.Top

                ) {


                    Image(
                        painter = rememberAsyncImagePainter(details.images.jpg.image), // må bruke rememberAsyncImagePainter() og ikke painterResource
                        contentDescription = details.title,                                        // Her får vi hjelp av coil.
                        modifier = Modifier
                            .width(150.dp)
                            .height(300.dp)

                    )

                    Spacer(Modifier.height(12.dp))

                    Column (modifier = Modifier
                        .padding(top = 52.dp)
                        .padding(horizontal = 24.dp),
                        verticalArrangement = Arrangement.spacedBy(30.dp)
                    ){
                                        // Her må vi bruke ?: igjen.
                        Text(text = "Episodes: ${details.episodes ?: "Unknown"}")
                        Text(text = "Score: ${details.score ?: "0.0" }")
                        Text(text = "Ranking: ${details.rank ?: "0"}")
                        Text(text = "Status: ${details.status ?: "Unknown"}")

                    }

                }// End Row

                Text(text = "Synopsis: ${details.synopsis ?: "no synopsis"}",
                    fontSize = 9.sp)

            } // end main Column





        } else {

            Text("Fant dessverre ikke noe informasjon om denne serien")


        }





    }

}
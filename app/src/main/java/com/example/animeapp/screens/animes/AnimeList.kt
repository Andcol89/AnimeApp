package com.example.animeapp.screens.animes
import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.animeapp.data.api.Anime
import com.example.animeapp.R
import com.example.animeapp.data.api.SWCRepository


@Composable
fun AnimeList(){

    var ourAnimes by remember {
        mutableStateOf<List<Anime>>(emptyList())  //starter med tom liste
    }

    LaunchedEffect(Unit){                   //kjører 1 kall (med en gang!)
        ourAnimes = SWCRepository.getAllAnimes() //putter alle karakterene inne i den tomme listen
    }

        Column{

            Text(text = "Anime - karakterer")

            if (ourAnimes.isEmpty()) {

                //Ikke Succsess:
                Text(text = "Loading <3...")
                Log.i("AnimeScreen", "Klarer ikke hente ourAnimes liste")

            } else {
                // Succsess: //style
                Box(modifier = Modifier.fillMaxSize()) {
                    Image(
                        painter = painterResource(id = R.drawable.background3), //bakgrunnsbilde
                        contentDescription = "background",                     //beskrivelse
                        contentScale = ContentScale.Crop,                      //bilde form
                        modifier = Modifier.matchParentSize()                  //fyller skjerm
                    )//style slutt

                    LazyColumn (
                        modifier = Modifier
                            .padding(horizontal = 8.dp)
                            .fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(30.dp)
                    ){
                        items(ourAnimes) { anime ->
                            AnimeItem(anime = anime)
                        }
                    }
                }
            }
        }

    }

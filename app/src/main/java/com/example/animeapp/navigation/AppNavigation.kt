package com.example.animeapp.navigation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.Favorite
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.animeapp.screens.animeDetails.AnimeDetailsScreen
import com.example.animeapp.components.animes.AnimeList
import com.example.animeapp.screens.animesearch.SearchScreen
import com.example.animeapp.screens.createanime.CreateScreen
import com.example.animeapp.screens.home.HomeScreen

@Composable
fun AppNavigation() {
                                                    // AppNavigation blir hub'en i app'en
                                                    // NavController-objektet er det som utfører navigeringen og husker på hvilken screen brukeren er


    val navController = rememberNavController()
                                                    // rememberSaveable tallverdi for å holde styr på hvilken skjerm man er på
                                                    // og videre utføre riktig visning og design
    var selectedItemIndex by rememberSaveable {
        mutableIntStateOf(0)
    }

                                                                // Setter opp fargetemaet (hentet fra https://www.materialpalette.com/pink/purple)
    val navigationTheme = NavigationBarItemDefaults.colors(
        indicatorColor = Color(0xFF90019A),             //knapp bakgrunnsfarge (står i),
        selectedIconColor = Color(0xFFF36A42),          // icon farge (står i)
        selectedTextColor = Color(0xFFF87243),          // icon tekst (står i)
        unselectedIconColor = Color(0xFFE318F6),        // icon farge (står ikke i)
        unselectedTextColor = Color(0xFFFAD6E2)         //icon tekst (står ikke i)
    )

    // Setter opp Scaffold her istedenfor i MainActivity
    Scaffold (
        modifier = Modifier.fillMaxSize(),
        bottomBar = {

            // NavigationBar er containeren som inneholder alle knappene
            NavigationBar (
                containerColor = Color(0xFFEFA0B9)      // Boksen som knappene ligger inni
            ) {
                // Hver NavigationBarItem er en knapp
                NavigationBarItem(                              // Home-knappen
                    selected = selectedItemIndex == 1,
                    onClick = {
                        selectedItemIndex = 1
                        navController.navigate(NavRoutes.Home)
                    },
                    icon = {
                        if (selectedItemIndex == 1) {
                            Icon(
                                imageVector = Icons.Filled.Home,
                                contentDescription = null
                            )
                        } else {
                            Icon(
                                imageVector = Icons.Outlined.Home,
                                contentDescription = null
                            )
                        }
                    },
                    label = {
                        Text("Home")
                    },
                    colors = navigationTheme
                ) // End Home

                NavigationBarItem(                      // Search-knappen
                    selected = selectedItemIndex == 2,
                    onClick = {
                        selectedItemIndex = 2
                        navController.navigate(NavRoutes.Search)
                    },
                    icon = {
                        if( selectedItemIndex == 2 ){
                            Icon(
                                imageVector = Icons.Filled.Search,
                                contentDescription = null
                            )
                        }else{
                            Icon(
                                imageVector = Icons.Outlined.Search,
                                contentDescription = null
                            )
                        }
                    },
                    label = {
                        Text("Id Search")
                    },
                    colors = navigationTheme
                ) // End Search

                NavigationBarItem(                      // Create Anime -knappen
                    selected = selectedItemIndex == 3,
                    onClick = {
                        selectedItemIndex = 3
                        navController.navigate(NavRoutes.Create)
                    },
                    icon = {
                        if( selectedItemIndex == 3 ){
                            Icon(
                                imageVector = Icons.Filled.Favorite,
                                contentDescription = null
                            )
                        }else{
                            Icon(
                                imageVector = Icons.Outlined.Favorite,
                                contentDescription = null
                            )
                        }
                    },
                    label = {
                        Text("Create")
                    },
                    colors = navigationTheme
                ) // End Create Anime -knappen


            }
        }

    ) { innerPaddig ->

        Column(modifier = Modifier.padding(innerPaddig)
        ){
            NavHost(                            // I NavHost setter vi hvilken screen som skal aktiveres/vises når en Route er satt
                navController = navController,
                startDestination = NavRoutes.Home    // Startskjermen når brukeren kommer inn i app'en
            ){

                composable<NavRoutes.Home> {  // "Når Routes.Home er aktiv vises HomeScreen"
                    HomeScreen(
                        onAnimeClick = {id ->
                            navController.navigate(NavRoutes.AnimeDetails(id))
                        }
                    )
                }

                composable<NavRoutes.Search> {
                    SearchScreen()
                }

                composable<NavRoutes.Create> {
                    CreateScreen()
                }

                composable<NavRoutes.AnimeDetails> {navEntry ->
                    val args = navEntry.toRoute<NavRoutes.AnimeDetails>()
                    AnimeDetailsScreen(
                        animeId = args.id,
                        onBack = {navController.popBackStack()}
                    )

                }



            }

        }

    }


} // End AppNavigation







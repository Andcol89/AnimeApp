package com.example.animeapp.data;

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

interface SWCService {

    //hente alle animer fra respone

    @GET("v4/anime")
    suspend fun getAllAnimes(): Response<SWCAnimeList>

    // @GET("v4/anime/{id}")
    // suspend fun getAnimeById(@Path("id") id: Int): Response<Anime>


}
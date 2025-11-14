package com.example.animeapp.data.api

import com.example.animeapp.data.Info.APIAnimeById
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

interface APIService {

    //hente alle animer fra respone

    @GET("v4/anime")
    suspend fun getAllAnimes(): Response<APIAnimeList>

    // @GET("v4/anime/{id}")
    // suspend fun getAnimeById(@Path("id") id: Int): Response<Anime>

    @GET("v4/anime/{id}")
    suspend fun getAnimeById(@Path("id") id: Int): Response<APIAnimeById>

}
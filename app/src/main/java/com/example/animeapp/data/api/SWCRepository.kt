package com.example.animeapp.data.api

import android.util.Log
import com.example.animeapp.data.api.SWCService
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object SWCRepository {
    private val _httpClient = OkHttpClient.Builder()                // 1. Opprettelse av klient (privat)
        .addInterceptor(
            HttpLoggingInterceptor()
                .setLevel(
                    HttpLoggingInterceptor.Level.BODY
                )
        ).build()

    private val _retrofit = Retrofit.Builder()                      // 2. Opprettelse av Retrofit-objekt (privat)
        .client(_httpClient)
        .baseUrl("https://api.jikan.moe/")
        .addConverterFactory(GsonConverterFactory.create()) // konvertering fra JSON til Kotlin-objekt og vice versa
        .build()

    private val _swcService = _retrofit.create(SWCService::class.java)// 3. Initiering av SWService (privat)


    suspend fun getAllAnimes() : List<Anime> {                    // 4. Metodene for å gjøre HTTP-kall (åpent)
        // Man skal ha try catch rundt kode som gjør kall til Web API eller Database
        try {
            val response=_swcService.getAllAnimes()

            if(response.isSuccessful){
                // body()? sjekker om body() som forventes skal være JSON fra Web APIet er tomt (null)
                return response.body()?.data ?: emptyList()     // ?: heter "Elvis operator" og sjekker om "data" fra API-et = null
            }else{
                return emptyList()
            }
        }
        catch (e: Exception){

            Log.d("getAllAnimes()",e.toString() )
            return emptyList()
        }
    }

}
package com.example.animeapp.data;

import com.google.gson.annotations.SerializedName

data class Anime(
    @SerializedName("mal_id")
    val id: Int,
    val title: String,
    val images: AnimeImages //-> går til  (jpg:JpgImage) -> går til (image_url: String)
)


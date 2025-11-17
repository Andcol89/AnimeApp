package com.example.animeapp.data.local

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface AnimeIdeaDao {

    @Query("SELECT * FROM anime_ideas ORDER BY id DESC")
    fun getAllIdeas(): Flow<List<AnimeIdeaEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(idea: AnimeIdeaEntity)

    @Update
    suspend fun update(idea: AnimeIdeaEntity)

    @Delete
    suspend fun delete(idea: AnimeIdeaEntity)

    @Query("SELECT * FROM anime_ideas WHERE id = :id")
    suspend fun getById(id: Int): AnimeIdeaEntity?
}

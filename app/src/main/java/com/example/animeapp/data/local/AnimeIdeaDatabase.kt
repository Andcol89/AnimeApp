package com.example.animeapp.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [AnimeIdeaEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AnimeIdeaDatabase : RoomDatabase() {

    abstract fun ideaDao(): AnimeIdeaDao

    companion object {
        private var INSTANCE: AnimeIdeaDatabase? = null

        fun getDatabase(context: Context): AnimeIdeaDatabase {
            if (INSTANCE == null) {
                INSTANCE = Room.databaseBuilder(
                    context.applicationContext,
                    AnimeIdeaDatabase::class.java,
                    "anime_ideas_db"
                ).build()
            }
            return INSTANCE!!
        }
    }
}

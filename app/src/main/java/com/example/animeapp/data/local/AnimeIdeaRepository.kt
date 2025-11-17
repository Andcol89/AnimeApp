package com.example.animeapp.data.local

class AnimeIdeaRepository(private val dao: AnimeIdeaDao) {

    val ideas = dao.getAllIdeas()

    suspend fun addIdea(title: String, description: String) {
        dao.insert(AnimeIdeaEntity(title = title, description = description))
    }

    suspend fun updateIdea(id: Int, title: String, desc: String) {
        dao.update(
            AnimeIdeaEntity(
                id = id,
                title = title,
                description = desc
            )
        )
    }

    suspend fun deleteIdea(idea: AnimeIdeaEntity) {
        dao.delete(idea)
    }

    suspend fun getIdea(id: Int): AnimeIdeaEntity? = dao.getById(id)
}

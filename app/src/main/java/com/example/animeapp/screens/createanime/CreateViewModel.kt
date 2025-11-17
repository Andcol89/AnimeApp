package com.example.animeapp.screens.createanime

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.animeapp.data.local.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class CreateViewModel(application: Application) : AndroidViewModel(application) {

    private val repo: AnimeIdeaRepository

    private val _ideas = MutableStateFlow<List<AnimeIdeaEntity>>(emptyList())
    val ideas: StateFlow<List<AnimeIdeaEntity>> = _ideas

    init {
        val db = AnimeIdeaDatabase.getDatabase(application)
        repo = AnimeIdeaRepository(db.ideaDao())

        viewModelScope.launch {
            repo.ideas.collect { list ->
                _ideas.value = list
            }
        }
    }

    fun addIdea(title: String, description: String) = viewModelScope.launch {
        repo.addIdea(title, description)
    }

    fun updateIdea(id: Int, title: String, description: String) = viewModelScope.launch {
        repo.updateIdea(id, title, description)
    }

    fun deleteIdea(idea: AnimeIdeaEntity) = viewModelScope.launch {
        repo.deleteIdea(idea)
    }
}

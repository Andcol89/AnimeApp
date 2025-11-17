package com.example.animeapp.screens.createanime

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.animeapp.components.header.AppHeader
import com.example.animeapp.data.local.AnimeIdeaEntity

@Composable
fun CreateScreen(
    vm: CreateViewModel = viewModel()
) {
    AppHeader("Create Anime Idea")

    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var editingId by remember { mutableStateOf<Int?>(null) }

    val ideas by vm.ideas.collectAsState()

    Column(
        modifier = Modifier
            .padding(16.dp)
            .padding(top = 50.dp)
            .fillMaxSize()
    ) {

        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Anime Title") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(8.dp))

        OutlinedTextField(
            value = description,
            onValueChange = { description = it },
            label = { Text("Description") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(10.dp))

        Button(
            onClick = {
                if (editingId == null) {
                    vm.addIdea(title, description)
                } else {
                    vm.updateIdea(editingId!!, title, description)
                    editingId = null
                }

                title = ""
                description = ""
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (editingId == null) "Save Idea" else "Update Idea")
        }

        Spacer(Modifier.height(25.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(ideas) { idea ->
                IdeaItem(
                    idea = idea,
                    onDelete = { vm.deleteIdea(idea) },
                    onEdit = {
                        title = idea.title
                        description = idea.description
                        editingId = idea.id
                    }
                )
            }
        }
    }
}

@Composable
fun IdeaItem(
    idea: AnimeIdeaEntity,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(Modifier.padding(12.dp)) {
            Text(text = idea.title, style = MaterialTheme.typography.titleMedium)
            Text(text = idea.description)

            Row(
                modifier = Modifier.padding(top = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(onClick = onEdit) { Text("Edit") }
                Button(onClick = onDelete) { Text("Delete") }
            }
        }
    }
}

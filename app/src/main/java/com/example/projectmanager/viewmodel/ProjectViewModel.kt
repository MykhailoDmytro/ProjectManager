package com.example.projectmanager.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.projectmanager.model.Project

class ProjectViewModel : ViewModel() {

    private var nextId = 1

    val projects = mutableStateListOf(
        Project(
            id = nextId++,
            title = "Мобільний додаток",
            description = "iOS/Android розробка",
            progress = 75f
        ),
        Project(
            id = nextId++,
            title = "Веб-сайт",
            description = "Корпоративний",
            progress = 50f
        ),
        Project(
            id = nextId++,
            title = "База даних",
            description = "Дизайн та реалізація",
            progress = 30f
        )
    )

    fun addProject(
        title: String,
        description: String
    ) {
        projects.add(
            Project(
                id = nextId++,
                title = title,
                description = description,
                progress = 0f
            )
        )
    }

    fun deleteProject(id: Int) {
        projects.removeAll { it.id == id }
    }

    fun getProject(id: Int): Project? {
        return projects.find { it.id == id }
    }

    fun updateProgress(
        id: Int,
        progress: Float
    ) {
        val index = projects.indexOfFirst { it.id == id }

        if (index != -1) {
            projects[index] =
                projects[index].copy(progress = progress)
        }
    }
}
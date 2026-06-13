package com.example.projectmanager.navigation

object Routes {

    const val PROJECTS = "projects"
    const val ADD_PROJECT = "add_project"
    const val DETAILS = "details/{projectId}"

    fun details(projectId: Int): String {
        return "details/$projectId"
    }
}
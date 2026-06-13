package com.example.projectmanager.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.example.projectmanager.screens.AddProjectScreen
import com.example.projectmanager.screens.DetailsProjectScreen
import com.example.projectmanager.screens.ProjectsListScreen
import com.example.projectmanager.viewmodel.ProjectViewModel

@Composable
fun NavGraph() {
    val navController = rememberNavController()
    val projectViewModel: ProjectViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = Routes.PROJECTS
    ) {
        composable(Routes.PROJECTS) {
            ProjectsListScreen(
                projects = projectViewModel.projects,
                onAddClick = {
                    navController.navigate(Routes.ADD_PROJECT)
                },
                onProjectClick = { projectId ->
                    navController.navigate(Routes.details(projectId))
                }
            )
        }

        composable(Routes.ADD_PROJECT) {
            AddProjectScreen(
                onCreateClick = { title, description ->
                    projectViewModel.addProject(title, description)
                    navController.popBackStack()
                },
                onCancelClick = {
                    navController.popBackStack()
                }
            )
        }

        composable(
            route = Routes.DETAILS,
            arguments = listOf(
                navArgument("projectId") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->

            val projectId =
                backStackEntry.arguments?.getInt("projectId") ?: 0

            DetailsProjectScreen(
                project = projectViewModel.getProject(projectId),
                onProgressChange = { progress ->
                    projectViewModel.updateProgress(projectId, progress)
                },
                onDeleteClick = {
                    projectViewModel.deleteProject(projectId)
                    navController.popBackStack()
                },
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}
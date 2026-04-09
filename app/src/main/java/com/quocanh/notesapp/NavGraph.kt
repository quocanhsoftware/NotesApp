package com.quocanh.notesapp

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun AppNav() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {

        composable("login") {
            LoginScreen(navController)
        }

        composable("register") {
            RegisterScreen(navController)
        }

        composable("home/{userId}") { backStack ->
            val userId = backStack.arguments?.getString("userId")!!
            HomeScreen(navController, userId)
        }

        composable("add/{userId}") { backStack ->
            val userId = backStack.arguments?.getString("userId")!!
            AddScreen(navController, userId)
        }
        composable("usersCount") {
            UsersCountScreen(navController)
        }

        composable("edit/{noteId}") { backStack ->
            val noteId = backStack.arguments?.getString("noteId")!!
            DetailScreen(navController, noteId)
        }
    }
}
package com.quocanh.notesapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.quocanh.notesapp.ui.theme.NotesAppTheme

@Composable
fun AppNav(){
    val navController = rememberNavController()
    NavHost(navController, startDestination = "login"){

        composable("register"){
            registerScreen(navController)
        }

        composable("login"){
            loginScreen(navController)
        }

        composable("home/{userId}") { backStack->
            val userId = backStack.arguments?.getString("userId")!!
            homeScreen(navController, userId)
        }

        composable("add/{userId}") { backStack -> //đặt cái gì cũng đc nó tự hiểu NavBackStackEntry
            val userId = backStack.arguments?.getString("userId")!!
            addScreen(navController, userId)
        }
        composable("edit/{id}/{title}/{desc}") { backStack ->
            val id=  backStack.arguments?.getString("id")!!
            val title = backStack.arguments?.getString("title")!!
            val desc = backStack.arguments?.getString("desc")!!
            detailScreen(navController, id, title, desc)
        }


    }
}

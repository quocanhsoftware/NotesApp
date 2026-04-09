package com.quocanh.notesapp

import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import com.google.firebase.firestore.FirebaseFirestore
import com.quocanh.notesapp.ui.theme.NotesAppTheme
import androidx.compose.foundation.lazy.items
import androidx.compose.ui.unit.dp

import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add

import androidx.compose.material3.*
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.IconButton

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(nav: NavController, userId: String) {
    val db = FirebaseFirestore.getInstance()
    val list = remember { mutableStateListOf<Note>() }

    LaunchedEffect(true) {
        db.collection("Notes")
            .whereEqualTo("userId", userId)
            .get()
            .addOnSuccessListener {
                list.clear()
                for (doc in it) {
                    val note = doc.toObject(Note::class.java)
                    note.id = doc.id
                    list.add(note)
                }
            }
    }

    Scaffold(
        //Top bar
        topBar = {
            TopAppBar(
                title = { Text("Home") },
                actions = {
                    IconButton(onClick = {
                        nav.navigate("login") {
                            popUpTo("home/$userId") { inclusive = true }
                        }
                    }) {
                        Icon(Icons.Default.ExitToApp, contentDescription = "Logout")
                    }
                }
            )
        },

        // FAB
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    nav.navigate("add/$userId")
                }
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add")
            }
        }

    ) { paddingValues ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            items(list) { note ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                        .clickable {
                            nav.navigate("edit/${note.id}")
                        }
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(text = note.title)
                    }
                }
            }
        }
    }
}
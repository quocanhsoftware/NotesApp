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

@Composable
fun homeScreen(nav: NavController, userId: String) {
    val db = FirebaseFirestore.getInstance()
    val list = remember { mutableStateListOf<Note>() }

    LaunchedEffect(true) {
        db.collection("Notes")
            .whereEqualTo("userId", userId)
            .get()
            .addOnSuccessListener { it ->
                list.clear()
                for (doc in it) {
                    val note = doc.toObject(Note::class.java)
                    note.id = doc.id
                    list.add(note)
                }
            }
    }

    Scaffold(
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

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 30.dp)
                .padding(paddingValues)
        )
         {
            LazyColumn {
                items(list) { note ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(6.dp)
                            .clickable {
                                nav.navigate("edit/${note.id}/${Uri.encode(note.title)}/${Uri.encode(note.description)}")
                            }
                    ) {
                        Column(modifier = Modifier.padding(6.dp)) {
                            Text(note.title)
                        }
                    }
                }
            }

        }
    }
}
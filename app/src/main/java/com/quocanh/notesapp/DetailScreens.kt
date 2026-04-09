package com.quocanh.notesapp

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.google.firebase.firestore.FirebaseFirestore
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(
    nav: NavController,
    noteId: String
) {
    val db = FirebaseFirestore.getInstance()

    var titleState by remember { mutableStateOf("") }
    var descriptionState by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(true) }

    // Load data
    LaunchedEffect(noteId) {
        db.collection("Notes").document(noteId)
            .get()
            .addOnSuccessListener {
                titleState = it.getString("title") ?: ""
                descriptionState = it.getString("description") ?: ""
                isLoading = false
            }
            .addOnFailureListener {
                isLoading = false
            }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Note Detail") },
                navigationIcon = {
                    IconButton(onClick = {
                        nav.popBackStack() //quay về Home
                    }) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            if (isLoading) {
                Spacer(modifier = Modifier.height(50.dp))
                CircularProgressIndicator()
                Spacer(modifier = Modifier.height(12.dp))
                Text("Loading...")
            } else {

                // Title
                OutlinedTextField(
                    value = titleState,
                    onValueChange = { titleState = it },
                    label = { Text("Title") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Description
                OutlinedTextField(
                    value = descriptionState,
                    onValueChange = { descriptionState = it },
                    label = { Text("Description") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(150.dp)
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Update button
                Button(
                    onClick = {
                        val updateMap = mapOf(
                            "title" to titleState.trim(),
                            "description" to descriptionState.trim()
                        )

                        db.collection("Notes").document(noteId)
                            .update(updateMap)
                            .addOnSuccessListener {
                                nav.popBackStack()
                            }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Update")
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Delete button
                Button(
                    onClick = {
                        db.collection("Notes").document(noteId)
                            .delete()
                            .addOnSuccessListener {
                                nav.popBackStack()
                            }
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.error
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Delete")
                }
            }
        }
    }
}
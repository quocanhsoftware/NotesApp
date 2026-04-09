package com.quocanh.notesapp

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.google.firebase.firestore.FirebaseFirestore

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UsersCountScreen(nav: NavController) {

    val db = FirebaseFirestore.getInstance()

    var userList by remember { mutableStateOf(listOf<String>()) }
    var isLoading by remember { mutableStateOf(true) }
    var error by remember { mutableStateOf("") }

    // load data
    LaunchedEffect(true) {
        db.collection("Users")
            .get()
            .addOnSuccessListener { result ->
                userList = result.map { it.id } // lấy tên user (document id)
                isLoading = false
            }
            .addOnFailureListener {
                error = "Lỗi kết nối"
                isLoading = false
            }
    }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Admin Panel") })
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {

            Text(
                text = "Total Users: ${userList.size}",
                style = MaterialTheme.typography.headlineSmall
            )

            Spacer(modifier = Modifier.height(16.dp))

            if (isLoading) {
                CircularProgressIndicator()
            } else if (error.isNotEmpty()) {
                Text(error, color = MaterialTheme.colorScheme.error)
            } else {

                LazyColumn {

                    items(userList) { user ->

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 6.dp)
                        ) {

                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(12.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {

                                Text(text = user)

                                Button(
                                    onClick = {
                                        db.collection("Users")
                                            .document(user)
                                            .delete()
                                            .addOnSuccessListener {
                                                // cập nhật UI ngay
                                                userList = userList.filter { it != user }
                                            }
                                    }
                                ) {
                                    Text("Delete")
                                }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = {
                    nav.navigate("login") {
                        popUpTo("usersCount") { inclusive = true }
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Back to Login")
            }
        }
    }
}
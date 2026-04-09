package com.quocanh.notesapp

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.google.firebase.firestore.FirebaseFirestore

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen(nav: NavController) {

    val db = FirebaseFirestore.getInstance()

    var user by remember { mutableStateOf("") }
    var pass by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Login") }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Text(
                text = "Welcome Back",
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Username
            OutlinedTextField(
                value = user,
                onValueChange = { user = it },
                label = { Text("Username") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Password
            OutlinedTextField(
                value = pass,
                onValueChange = { pass = it },
                label = { Text("Password") },
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Error message
            if (errorMessage.isNotEmpty()) {
                Text(
                    errorMessage,
                    color = MaterialTheme.colorScheme.error
                )
                Spacer(modifier = Modifier.height(8.dp))
            }

            if (isLoading) {
                CircularProgressIndicator()
            } else {

                // Login button
                Button(
                    onClick = {
                        val cleanUser = user.trim().lowercase()
                        val cleanPass = pass.trim()

                        if (cleanUser.isEmpty() || cleanPass.isEmpty()) {
                            errorMessage = "Vui lòng nhập đầy đủ"
                            return@Button
                        }

                        isLoading = true
                        errorMessage = ""

                        db.collection("Users").document(cleanUser).get()
                            .addOnSuccessListener {
                                if (!it.exists()) {
                                    errorMessage = "User không tồn tại"
                                } else {
                                    val dbPass = it.getString("password") ?: ""

                                    if (dbPass == cleanPass) {
                                        // Nếu là admin quocanh trong DB thì vào UsersCount
                                        if (cleanUser == "quocanh") {
                                            nav.navigate("usersCount") {
                                                popUpTo("login") { inclusive = true }
                                            }
                                        } else {
                                            // User bình thường
                                            nav.navigate("home/$cleanUser") {
                                                popUpTo("login") { inclusive = true }
                                            }
                                        }
                                    } else {
                                        errorMessage = "Sai mật khẩu"
                                    }
                                }
                                isLoading = false
                            }
                            .addOnFailureListener {
                                errorMessage = "Lỗi kết nối"
                                isLoading = false
                            }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Login")
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Register button
                OutlinedButton(
                    onClick = { nav.navigate("register") },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Create Account")
                }
            }
        }
    }
}
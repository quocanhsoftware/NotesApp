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

@Composable
fun RegisterScreen(nav: NavController) {

    val db = FirebaseFirestore.getInstance()

    var user by remember { mutableStateOf("") }
    var pass by remember { mutableStateOf("") }
    var error by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text("Register", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(20.dp))

        TextField(
            value = user,
            onValueChange = { user = it },
            label = { Text("Username") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        TextField(
            value = pass,
            onValueChange = { pass = it },
            label = { Text("Password") },
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (error.isNotEmpty()) {
            Text(error, color = MaterialTheme.colorScheme.error)
            Spacer(modifier = Modifier.height(8.dp))
        }

        if (isLoading) {
            CircularProgressIndicator()
        } else {

            Button(
                onClick = {

                    val cleanUser = user.trim().lowercase()
                    val cleanPass = pass.trim()

                    if (cleanUser.isEmpty() || cleanPass.isEmpty()) {
                        error = "Không được để trống"
                        return@Button
                    }

                    if (cleanPass.length < 6) {
                        error = "Password >= 6 ký tự"
                        return@Button
                    }

                    isLoading = true
                    error = ""

                    db.collection("Users").document(cleanUser).get()
                        .addOnSuccessListener {

                            if (it.exists()) {
                                error = "User đã tồn tại"
                                isLoading = false
                            } else {

                                val map = mapOf(
                                    "password" to cleanPass
                                )

                                db.collection("Users").document(cleanUser)
                                    .set(map)
                                    .addOnSuccessListener {
                                        nav.popBackStack()
                                    }
                                    .addOnFailureListener {
                                        error = "Lỗi đăng ký"
                                        isLoading = false
                                    }
                            }
                        }
                        .addOnFailureListener {
                            error = "Lỗi kết nối"
                            isLoading = false
                        }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Register")
            }
        }
    }
}
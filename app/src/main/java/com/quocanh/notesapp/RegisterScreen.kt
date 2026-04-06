package com.quocanh.notesapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import com.google.firebase.firestore.FirebaseFirestore
import com.quocanh.notesapp.ui.theme.NotesAppTheme


@Composable
fun registerScreen(nav: NavController){
    val db = FirebaseFirestore.getInstance()
    var user by remember { mutableStateOf("") }
    var pass by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    )
    {
        TextField(
            value = user,
            onValueChange = {user=it},
            label = {Text("User: ")}
        )
        TextField(
            value = pass,
            onValueChange = {pass=it},
            label = {Text("Password: ")}
        )

        Button(
            onClick = {
                val map = hashMapOf(
                    "password" to pass

                )
                db.collection("Users").document(user).set(map)
                    .addOnSuccessListener {
                        nav.popBackStack()
                    }
            }
        )
        {Text("Register") }
    }

}

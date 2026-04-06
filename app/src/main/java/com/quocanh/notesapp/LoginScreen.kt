package com.quocanh.notesapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.ui.Alignment
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import com.google.firebase.Firebase
import com.google.firebase.firestore.FirebaseFirestore
import com.quocanh.notesapp.ui.theme.NotesAppTheme


@Composable
fun loginScreen(nav: NavController){
    val db = FirebaseFirestore.getInstance()
    var user by remember { mutableStateOf("") }
    var pass by remember { mutableStateOf("") }

    Column (
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center

    ){
        TextField(
            value = user,
            onValueChange = {user=it},
            label = {Text("Nhập user: ")}
        )
        TextField(
            value = pass,
            onValueChange = {pass = it},
            label = {Text("Nhập password:")}
        )
        Button(
            onClick = {
                db.collection("Users").document(user).get()
                    .addOnSuccessListener {
                        if(it.exists()&&it.getString("password")==pass){
                            nav.navigate("home/$user")
                        }
                    }
            }
        )
        {Text("Login")}

        Button(
            onClick = {nav.navigate("register")}
        )
        {Text("Register") }

    }
}
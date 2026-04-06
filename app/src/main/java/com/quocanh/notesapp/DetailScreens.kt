package com.quocanh.notesapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.google.firebase.firestore.FirebaseFirestore
import com.quocanh.notesapp.ui.theme.NotesAppTheme


@Composable
fun detailScreen(nav: NavController, noteId: String, title: String, description: String){
    val db = FirebaseFirestore.getInstance()
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    
    LaunchedEffect(noteId) {
        db.collection("Notes").document(noteId).get()
            .addOnSuccessListener {
                title= it.getString("title")?:""
                description = it.getString("description")?:""

            }
    }
    Column (
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center

    ){
        TextField(
            value = title,
            onValueChange = {title = it},
            label = {Text("Title:")}
        )
        Spacer(modifier = Modifier.height(12.dp))
        TextField(
            value =  description,
            onValueChange = {description = it},
            label = {Text("Description:")}
        )
        Button(
            onClick ={
                val updateMap = hashMapOf(
                    "title" to title,
                    "description" to description
                )
                db.collection("Notes").document(noteId)
                    .update(updateMap as Map<String, Any>)
                    .addOnSuccessListener {
                        nav.popBackStack()
                    }
            }
        )
        { Text("Update")}
        Button(
            onClick = {
                db.collection("Notes").document(noteId)
                    .delete()
                    .addOnSuccessListener {
                        nav.popBackStack()
                    }
            }
        )
        { Text("Delete") }
    }

}
package com.example.firestoreexample

import android.content.ContentValues.TAG
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.firestoreexample.ui.theme.FireStoreExampleTheme
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore

class MainActivity : ComponentActivity() {

     val db by lazy { Firebase.firestore }

    override fun onCreate(savedInstanceState: Bundle?) {
        var minStock = 10
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FireStoreExampleTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )

                    LaunchedEffect(Unit) {
                        db.collection("Stock")
                            .whereGreaterThan("NumberInStock", minStock)
                            .get()
                            .addOnSuccessListener { result ->
                                for (document in result) {
                                    Log.d(TAG, "${document.id} => ${document.data} => ${document.get("NumberInStock")}")
                                }
                            }
                            .addOnFailureListener { exception ->
                                Log.w(TAG, "Error getting documents.", exception)
                            }
                    }
                }
                
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    FireStoreExampleTheme {
        Greeting("Android")
    }
}
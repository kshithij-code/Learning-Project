package com.example.learningproject

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.learningproject.itemList.ItemListNavigationScreen
import com.example.learningproject.itemList.di.FirebaseModule
import com.example.learningproject.itemList.di.ItemModule
import com.example.learningproject.ui.theme.LearningProjectTheme
import com.google.firebase.FirebaseApp
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val playServices = com.google.android.gms.common.GoogleApiAvailability.getInstance()
        val status = playServices.isGooglePlayServicesAvailable(this)
        Log.d("GMS", "Play Services status: $status")

        setContent {
            LearningProjectTheme {
                ItemListNavigationScreen()
            }
        }
    }
}

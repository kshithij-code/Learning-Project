package com.example.learningproject.core

import android.app.Application
import android.util.Log
import com.example.learningproject.itemList.di.FirebaseModule
import com.example.learningproject.itemList.di.ItemModule
import com.google.firebase.FirebaseApp
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class MyApp: Application() {
    override fun onCreate() {
        super.onCreate()
        Log.d("InitCheck", "Firebase initializing…")
        FirebaseApp.initializeApp(this)?.let {
            Log.d("InitCheck", "Firebase initialized: ${it.name}")
        } ?: Log.e("InitCheck", "FirebaseApp is null!")

        startKoin {
            androidContext(this@MyApp)
            modules(FirebaseModule, ItemModule)
        }
    }
}
package com.example.learningproject.itemList.di

import com.google.firebase.firestore.FirebaseFirestore
import org.koin.dsl.module

val FirebaseModule= module {
    single<FirebaseFirestore> {
        FirebaseFirestore.getInstance()
    }
}
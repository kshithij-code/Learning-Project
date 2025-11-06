package com.example.learningproject.itemList.data

import android.util.Log
import com.example.learningproject.itemList.domain.model.Item
import com.example.learningproject.itemList.domain.repository.ItemRepository
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class ItemRepositoryImpl(private val firestore: FirebaseFirestore) : ItemRepository {
    override suspend fun getItems(): List<Item> {
        return try {
            val snapshot = firestore.collection("Items").get().await()
            snapshot.documents.mapNotNull {
                it.toObject(Item::class.java)
            }
        } catch (e: Exception) {
            Log.d("temp1", e.message.toString())
            emptyList()
        }
    }

}
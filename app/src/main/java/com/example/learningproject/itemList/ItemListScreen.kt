package com.example.learningproject.itemList

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable


sealed class ItemListScreen : NavKey {
    @Serializable
    data object Loading : ItemListScreen()

    @Serializable
    data object ItemDetailScreen: ItemListScreen()

    @Serializable
    data object ItemListsScreen: ItemListScreen()
}
package com.example.learningproject.itemList

import android.util.Log
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.learningproject.itemList.presentation.itemDetailScreen.ItemDetailScreen
import com.example.learningproject.itemList.presentation.itemListsScreen.ItemListsScreen

@Composable
fun ItemListNavigationScreen(modifier: Modifier = Modifier) {
    val itemListNavigationBackStack= rememberNavBackStack(ItemListScreen.ItemListsScreen)
    Log.d("before","yes")
    Scaffold {
        NavDisplay(
            backStack = itemListNavigationBackStack,
            entryProvider = entryProvider {
                entry<ItemListScreen.Loading>{
                    Text("Loading..")
                }
                entry<ItemListScreen.ItemListsScreen>{
                    ItemListsScreen()
                }
                entry<ItemListScreen.ItemDetailScreen>{
                    ItemDetailScreen()
                }
            }
        )
    }
}
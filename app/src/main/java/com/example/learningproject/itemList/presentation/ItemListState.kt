package com.example.learningproject.itemList.presentation

import com.example.learningproject.itemList.domain.model.Item

data class ItemListState(
    val items: List<Item> = emptyList(),
    val isLoading: Boolean=false,
    val error: String=""
)

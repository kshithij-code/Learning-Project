package com.example.learningproject.itemList.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.learningproject.itemList.domain.usecase.GetItemsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ItemListViewModel(
    private val getItemsUseCase: GetItemsUseCase
): ViewModel() {
    private val _uiState = MutableStateFlow(ItemListState())
    val uiState: StateFlow<ItemListState> = _uiState

    init {
        loadItems()
    }
    private fun loadItems() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            try {
                val items = getItemsUseCase()
                _uiState.value = ItemListState(items = items, isLoading = false)
            } catch (e: Exception) {
                _uiState.value = ItemListState(error = e.message ?: "Error loading items")
            }
        }
    }

}
package com.example.learningproject.itemList.domain.usecase

import com.example.learningproject.itemList.domain.model.Item
import com.example.learningproject.itemList.domain.repository.ItemRepository

class GetItemsUseCase(private val repository: ItemRepository) {
    suspend operator fun invoke(): List<Item> {
        return repository.getItems()
    }
}
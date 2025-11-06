package com.example.learningproject.itemList.domain.repository

import com.example.learningproject.itemList.domain.model.Item

interface ItemRepository{
    suspend fun getItems(): List<Item>

}
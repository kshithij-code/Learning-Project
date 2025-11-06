package com.example.learningproject.itemList.di

import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.learningproject.itemList.data.ItemRepositoryImpl
import com.example.learningproject.itemList.domain.repository.ItemRepository
import com.example.learningproject.itemList.domain.usecase.GetItemsUseCase
import com.example.learningproject.itemList.presentation.ItemListViewModel
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

val ItemModule= module {

    singleOf(::ItemRepositoryImpl).bind<ItemRepository>()

    singleOf(::GetItemsUseCase)

    viewModelOf(::ItemListViewModel)
}
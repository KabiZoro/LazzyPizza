package com.kabi.lazypizza.screen.homeScreen.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kabi.lazzypizza.screen.homeScreen.presentation.HomeAction
import com.kabi.lazzypizza.screen.homeScreen.presentation.HomeEvent
import com.kabi.lazzypizza.screen.homeScreen.presentation.HomeState
import com.kabi.lazzypizza.screen.homeScreen.presentation.component.allCategories
import com.kabi.lazzypizza.screen.homeScreen.presentation.component.drinkCards
import com.kabi.lazzypizza.screen.homeScreen.presentation.component.iceCreamCards
import com.kabi.lazzypizza.screen.homeScreen.presentation.component.pizzaCards
import com.kabi.lazzypizza.screen.homeScreen.presentation.component.sauceCards
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class HomeViewModel : ViewModel() {

    private val _state = MutableStateFlow(
        HomeState(
            allCategories = allCategories,
            filteredCategories = allCategories,
            quantities = mapOf()
        )
    )
    val state = _state.asStateFlow()

    private val _event = MutableSharedFlow<HomeEvent>()
    val event = _event.asSharedFlow()

    fun onAction(action: HomeAction) {
        when (action) {
            is HomeAction.OnSearchQueryChange -> {
                onSearch(action.query)
            }

            is HomeAction.OnCategoryClick -> {
                onCategorySelected(action.categoryId)
            }

            is HomeAction.OnQuantityChange -> {
                _state.update {
                    it.copy(
                        quantities = it.quantities.toMutableMap().apply {
                            put(action.itemId, action.quantity)
                        }
                    )
                }
            }
        }
    }

    private fun onSearch(query: String) {
        val filtered = if (query.isBlank()) {
            _state.value.allCategories
        } else {
            val q = query.lowercase()
            _state.value.allCategories.map { category ->
                category.filter {
                    it.name.lowercase().contains(q)
                }
            }
        }
        _state.update {
            it.copy(
                searchQuery = query,
                filteredCategories = filtered
            )
        }
    }

    private fun onCategorySelected(categoryId: Int) {
        val currentCategory = _state.value.selectedCategory
        val newCategory =
            if (currentCategory == 0 || currentCategory != categoryId) categoryId
            else 0
        _state.update {
            it.copy(selectedCategory = newCategory)
        }
        viewModelScope.launch {
            val totalItems = _state.value.allCategories.flatten().size
            val scrollIndex = when (newCategory) {
                1 -> totalItems - (pizzaCards.size + drinkCards.size + sauceCards.size + iceCreamCards.size)
                2 -> totalItems - (drinkCards.size + sauceCards.size + iceCreamCards.size - 1)
                3 -> totalItems - (sauceCards.size + iceCreamCards.size - 2)
                4 -> totalItems - (iceCreamCards.size - 3)
                else -> 0
            }
            _event.emit(HomeEvent.ScrollTo(scrollIndex))
        }
    }

}
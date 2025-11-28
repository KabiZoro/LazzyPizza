package com.kabi.lazzypizza.screen.homeScreen.presentation

sealed interface HomeEvent {
    data class ScrollTo(val index: Int) : HomeEvent
}
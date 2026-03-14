package com.pecruz.fouropen.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class MainViewModel : ViewModel() {

    private val _greetingText = MutableStateFlow("Welcome to 4Open!")
    val greetingText: StateFlow<String> = _greetingText.asStateFlow()

    fun updateGreeting(newName: String) {
        if (newName.isNotBlank()) {
            _greetingText.value = "Hello, \$newName!"
        } else {
            _greetingText.value = "Welcome to 4Open!"
        }
    }
}

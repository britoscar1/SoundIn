package com.example.soundin.viewModel

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.State
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class LoginViewModel: ViewModel() {
    // Private state -- only this class can modify
    private val _email = MutableStateFlow("")
    private val _password = MutableStateFlow("")
    private val _rememberSession = MutableStateFlow(false)
    private val _emailError = MutableStateFlow(false)
    private val _passwordError = MutableStateFlow(false)

    // Public state -- anyone can read, UI observes these, read-only
    val email: StateFlow<String> = _email.asStateFlow()
    val password: StateFlow<String> = _password.asStateFlow()
    val rememberSession: StateFlow<Boolean> = _rememberSession.asStateFlow()
    val emailError: StateFlow<Boolean> = _emailError.asStateFlow()
    val passwordError: StateFlow<Boolean> = _passwordError.asStateFlow()

    // Update functions -  the only way to change the state
    fun onEmailChanged(newValue: String) {
        _email.value = newValue
        _emailError.value = false
    }

    fun onPasswordChanged(newValue: String) {
        _password.value = newValue
        _passwordError.value = false
    }

    fun onRememberSessionChanged(newValue: Boolean) {
        _rememberSession.value = newValue
    }

    fun validateLogin(): Boolean {
        val emailError = !_email.value.contains("@") || !_email.value.contains(".")
        val passwordError = _password.value.length < 6

        _emailError.value = emailError
        _passwordError.value = passwordError

        return !emailError && !passwordError
    }
}
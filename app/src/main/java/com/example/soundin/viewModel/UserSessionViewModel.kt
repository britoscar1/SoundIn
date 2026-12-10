package com.example.soundin.viewModel

import android.R.attr.name
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class UserSessionViewModel: ViewModel() {
    private val _userName = MutableStateFlow("")
    private val _userEmail = MutableStateFlow("")
    private val _isLoggedIn = MutableStateFlow(false)

    val isLoggedIn: StateFlow<Boolean> = _isLoggedIn.asStateFlow()
    val username: StateFlow<String> = _userName.asStateFlow()
    val email: StateFlow<String> = _userEmail.asStateFlow()

    // Called when the user logs in
    fun login(name: String, email: String){
        _userName.value = name
        _userEmail.value = email
        _isLoggedIn.value = true
    }

    // Called when the user logs out
    fun logout(){
        _userName.value = ""
        _userEmail.value = ""
        _isLoggedIn.value = false
    }
}
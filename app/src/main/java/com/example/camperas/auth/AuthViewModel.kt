package com.example.camperas.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.camperas.data.User
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.UUID

class AuthViewModel : ViewModel() {
    
    private val _authState = MutableStateFlow<AuthState>(AuthState.Initial)
    val authState: StateFlow<AuthState> = _authState.asStateFlow()
    
    private val _currentUser = MutableStateFlow<User?>(null)
    val currentUser: StateFlow<User?> = _currentUser.asStateFlow()
    
    init {
        // Simulasi cek status login (dalam implementasi nyata, ini akan cek SharedPreferences atau token)
        checkAuthStatus()
    }
    
    private fun checkAuthStatus() {
        // Untuk demo, kita anggap user belum login
        _authState.value = AuthState.NotAuthenticated
    }
    
    fun login(email: String, password: String) {
        if (email.isBlank() || password.isBlank()) {
            _authState.value = AuthState.Error("Email dan password tidak boleh kosong")
            return
        }
        
        if (!email.contains("@")) {
            _authState.value = AuthState.Error("Format email tidak valid")
            return
        }
        
        if (password.length < 6) {
            _authState.value = AuthState.Error("Password minimal 6 karakter")
            return
        }
        
        _authState.value = AuthState.Loading
        
        viewModelScope.launch {
            // Simulasi delay network call
            kotlinx.coroutines.delay(1500)
            
            // Simulasi login berhasil
            val user = User(
                id = UUID.randomUUID().toString(),
                name = email.substringBefore("@").capitalize(),
                email = email,
                isLoggedIn = true
            )
            
            _currentUser.value = user
            _authState.value = AuthState.Authenticated
        }
    }
    
    fun register(name: String, email: String, password: String, confirmPassword: String) {
        if (name.isBlank() || email.isBlank() || password.isBlank() || confirmPassword.isBlank()) {
            _authState.value = AuthState.Error("Semua field harus diisi")
            return
        }
        
        if (!email.contains("@")) {
            _authState.value = AuthState.Error("Format email tidak valid")
            return
        }
        
        if (password.length < 6) {
            _authState.value = AuthState.Error("Password minimal 6 karakter")
            return
        }
        
        if (password != confirmPassword) {
            _authState.value = AuthState.Error("Password tidak cocok")
            return
        }
        
        _authState.value = AuthState.Loading
        
        viewModelScope.launch {
            // Simulasi delay network call
            kotlinx.coroutines.delay(1500)
            
            // Simulasi register berhasil
            val user = User(
                id = UUID.randomUUID().toString(),
                name = name,
                email = email,
                isLoggedIn = true
            )
            
            _currentUser.value = user
            _authState.value = AuthState.Authenticated
        }
    }
    
    fun logout() {
        _currentUser.value = null
        _authState.value = AuthState.NotAuthenticated
    }
    
    fun clearError() {
        if (_authState.value is AuthState.Error) {
            _authState.value = AuthState.NotAuthenticated
        }
    }
}

sealed class AuthState {
    object Initial : AuthState()
    object Loading : AuthState()
    object Authenticated : AuthState()
    object NotAuthenticated : AuthState()
    data class Error(val message: String) : AuthState()
}

private fun String.capitalize(): String {
    return this.replaceFirstChar { if (it.isLowerCase()) it.titlecase() else it.toString() }
}


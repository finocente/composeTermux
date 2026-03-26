package com.app.test.ui.page

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

data class User(
    val username: String,
    val password: String
)

// Lista de usuarios de prueba
val testUsers = listOf(
    User("admin", "1234"),
    User("juan", "abcd"),
    User("maria", "pass123")
)

class LoginViewModel : ViewModel() {

    val username = mutableStateOf("")
    val password = mutableStateOf("")
    val isLoading = mutableStateOf(false)
    val loginMessage = mutableStateOf("")

    // Verifica si el usuario y contraseña coinciden con la lista
    private fun isLoginValid(user: String, pass: String): Boolean {
        return testUsers.any { it.username == user && it.password == pass }
    }

    fun onLoginClick(onLoginSuccess: () -> Unit) {
        if (username.value.isBlank() || password.value.isBlank()) {
            loginMessage.value = "Por favor, completa todos los campos"
            return
        }

        isLoading.value = true
        loginMessage.value = ""

        viewModelScope.launch {
            delay(1500) // Simula tiempo de login
            isLoading.value = false

            if (isLoginValid(username.value, password.value)) {
                loginMessage.value = "Login exitoso"
                onLoginSuccess() // Navega a HomeScreen
            } else {
                loginMessage.value = "Usuario o contraseña incorrectos"
            }
        }
    }
}
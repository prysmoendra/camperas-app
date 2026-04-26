package com.example.camperas.data

data class User(
    val id: String,
    val name: String,
    val email: String,
    val photoUrl: String? = null,
    val isLoggedIn: Boolean = false
)


package com.example.camperas.data

data class Tenant(
    val id: String,
    val name: String,
    val description: String,
    val imageUrl: String,
    val rating: Float,
    val category: String,
    val location: String,
    val isOpen: Boolean = true
)

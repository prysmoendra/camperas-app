package com.example.camperas.data

data class Survey(
    val id: String = "",
    val userId: String = "",
    val rating: Int = 0,
    val comment: String = "",
    val location: String = "",
    val timestamp: Long = System.currentTimeMillis()
)


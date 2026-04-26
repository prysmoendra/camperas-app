package com.example.camperas

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Person
import androidx.compose.ui.graphics.vector.ImageVector

sealed class BottomNavItem(
    val route: String,
    val title: String,
    val icon: ImageVector
) {
    object Home : BottomNavItem(
        route = "home",
        title = "Beranda",
        icon = Icons.Filled.Home
    )
    
    object Map : BottomNavItem(
        route = "map",
        title = "Peta",
        icon = Icons.Filled.LocationOn
    )
    
    object Survey : BottomNavItem(
        route = "survey",
        title = "Survei",
        icon = Icons.Filled.Star
    )
    
    object Profile : BottomNavItem(
        route = "profile",
        title = "Profil",
        icon = Icons.Filled.Person
    )
    
    companion object {
        val items = listOf(Home, Map, Survey, Profile)
    }
}

package com.example.camperas.home

import androidx.lifecycle.ViewModel
import com.example.camperas.data.Tenant
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class HomeViewModel : ViewModel() {
    
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()
    
    private val _filteredTenants = MutableStateFlow<List<Tenant>>(emptyList())
    val filteredTenants: StateFlow<List<Tenant>> = _filteredTenants.asStateFlow()
    
    private val _featuredTenants = MutableStateFlow<List<Tenant>>(emptyList())
    val featuredTenants: StateFlow<List<Tenant>> = _featuredTenants.asStateFlow()
    
    init {
        loadSampleData()
    }
    
    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
        filterTenants()
    }
    
    private fun filterTenants() {
        val query = _searchQuery.value.lowercase()
        if (query.isEmpty()) {
            _filteredTenants.value = emptyList()
        } else {
            _filteredTenants.value = sampleTenants.filter { tenant ->
                tenant.name.lowercase().contains(query) ||
                tenant.category.lowercase().contains(query) ||
                tenant.description.lowercase().contains(query)
            }
        }
    }
    
    private fun loadSampleData() {
        _featuredTenants.value = sampleTenants
    }
    
    companion object {
        private val sampleTenants = listOf(
            Tenant(
                id = "1",
                name = "Warung Makan Sederhana",
                description = "Masakan rumahan dengan cita rasa autentik",
                imageUrl = "https://images.unsplash.com/photo-1517248135467-4c7edcad34c4?w=400&h=300&fit=crop",
                rating = 4.5f,
                category = "Warung Makan",
                location = "Jl. Sudirman No. 123"
            ),
            Tenant(
                id = "2",
                name = "Kedai Kopi Nusantara",
                description = "Kopi premium dengan biji pilihan dari berbagai daerah",
                imageUrl = "https://images.unsplash.com/photo-1501339847302-ac426a4a7cbb?w=400&h=300&fit=crop",
                rating = 4.8f,
                category = "Kedai Kopi",
                location = "Jl. Thamrin No. 45"
            ),
            Tenant(
                id = "3",
                name = "Rumah Makan Padang",
                description = "Masakan Padang asli dengan bumbu rahasia",
                imageUrl = "https://images.unsplash.com/photo-1565299624946-b28f40a0ca4b?w=400&h=300&fit=crop",
                rating = 4.6f,
                category = "Rumah Makan",
                location = "Jl. Gatot Subroto No. 67"
            ),
            Tenant(
                id = "4",
                name = "Warung Bakso Pak Haji",
                description = "Bakso daging sapi segar dengan kuah kaldu yang gurih",
                imageUrl = "https://images.unsplash.com/photo-1551504734-5ee1c4a1479b?w=400&h=300&fit=crop",
                rating = 4.4f,
                category = "Warung Bakso",
                location = "Jl. Sudirman No. 89"
            ),
            Tenant(
                id = "5",
                name = "Kantin Sekolah",
                description = "Makanan ringan dan minuman untuk siswa",
                imageUrl = "https://images.unsplash.com/photo-1565299624946-b28f40a0ca4b?w=400&h=300&fit=crop",
                rating = 4.2f,
                category = "Kantin",
                location = "Jl. Pendidikan No. 12"
            )
        )
    }
}

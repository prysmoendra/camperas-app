package com.example.camperas.survey

import androidx.lifecycle.ViewModel
import com.example.camperas.data.Survey
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class SurveyViewModel : ViewModel() {
    private val auth = FirebaseAuth.getInstance()
    private val firestore = FirebaseFirestore.getInstance()
    
    private val _isSubmitting = MutableStateFlow(false)
    val isSubmitting: StateFlow<Boolean> = _isSubmitting.asStateFlow()
    
    private val _submitSuccess = MutableStateFlow(false)
    val submitSuccess: StateFlow<Boolean> = _submitSuccess.asStateFlow()
    
    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()
    
    fun submitSurvey(rating: Int, comment: String, location: String) {
        val currentUser = auth.currentUser
        if (currentUser == null) {
            _errorMessage.value = "User tidak login"
            return
        }
        
        _isSubmitting.value = true
        _errorMessage.value = null
        
        val survey = Survey(
            userId = currentUser.uid,
            rating = rating,
            comment = comment,
            location = location
        )
        
        firestore.collection("surveys")
            .add(survey)
            .addOnSuccessListener { _ ->
                _isSubmitting.value = false
                _submitSuccess.value = true
            }
            .addOnFailureListener { e ->
                _isSubmitting.value = false
                _errorMessage.value = "Gagal mengirim survei: ${e.message}"
            }
    }
    
    fun resetSubmitStatus() {
        _submitSuccess.value = false
        _errorMessage.value = null
    }
}

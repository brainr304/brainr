package com.example.studrutskiy.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.studrutskiy.util.LoginRequest
import com.example.studrutskiy.util.NetworkModule
import com.example.studrutskiy.util.UserPreferences
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class LoginUiState(
    val collegeId: String = "",
    val studentId: String = "",
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val isSuccess: Boolean = false
)

class LoginViewModel(application: Application) : AndroidViewModel(application) {
    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    fun updateCollegeId(id: String) {
        _uiState.value = _uiState.value.copy(collegeId = id, errorMessage = null)
    }

    fun updateStudentId(id: String) {
        _uiState.value = _uiState.value.copy(studentId = id, errorMessage = null)
    }

    fun login() {
        val currentState = _uiState.value
        if (currentState.collegeId.isEmpty() || currentState.studentId.isEmpty()) return

        _uiState.value = currentState.copy(isLoading = true, errorMessage = null)

        viewModelScope.launch {
            try {
                val response = NetworkModule.apiService.login(
                    LoginRequest(collegeId = currentState.collegeId, studentId = currentState.studentId)
                )
                
                UserPreferences.saveUser(
                    context = getApplication(),
                    firstname = response.firstname,
                    lastname = response.lastname,
                    avatarUrl = response.avatar,
                    studentId = response.studentId,
                    collegeId = response.collegeId ?: currentState.collegeId
                )
                
                _uiState.value = _uiState.value.copy(isLoading = false, isSuccess = true)
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = "Ошибка авторизации: \n${e.localizedMessage}"
                )
            }
        }
    }
    
    fun resetSuccess() {
        _uiState.value = _uiState.value.copy(isSuccess = false)
    }
}

package com.example.studrutskiy.ui.viewmodel

import android.app.Application
import android.net.Uri
import androidx.lifecycle.AndroidViewModel
import com.example.studrutskiy.util.AvatarStorage
import com.example.studrutskiy.util.UserPreferences
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class MainUiState(
    val firstname: String = "Имя",
    val lastname: String = "Фамилия",
    val collegeId: String = "pec",
    val studentId: String = "Нет ID",
    val apiAvatarUrl: String? = null,
    val localAvatarUri: Uri? = null
)

class MainViewModel(application: Application) : AndroidViewModel(application) {
    private val _uiState = MutableStateFlow(MainUiState())
    val uiState: StateFlow<MainUiState> = _uiState.asStateFlow()

    init {
        loadUserData()
    }

    fun loadUserData() {
        val app = getApplication<Application>()
        _uiState.value = MainUiState(
            firstname = UserPreferences.getFirstname(app) ?: "Имя",
            lastname = UserPreferences.getLastname(app) ?: "Фамилия",
            collegeId = UserPreferences.getCollegeId(app) ?: "pec",
            studentId = UserPreferences.getStudentId(app) ?: "Нет ID",
            apiAvatarUrl = UserPreferences.getAvatarUrl(app),
            localAvatarUri = AvatarStorage.getAvatarUri(app)
        )
    }

    fun logout() {
        UserPreferences.clearUser(getApplication())
    }
}

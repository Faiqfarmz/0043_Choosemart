
package com.example.projectakhir.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projectakhir.data.model.AdminLoginData
import com.example.projectakhir.data.remote.ApiConfig
import com.example.projectakhir.data.repository.AdminRepository
import com.example.projectakhir.data.session.AdminSession
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AdminViewModel : ViewModel() {

    private val repository = AdminRepository(
        ApiConfig.getApiService()
    )

    private val _admin = MutableStateFlow<AdminLoginData?>(null)
    val admin: StateFlow<AdminLoginData?> = _admin

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    private val _isLoginSuccess = MutableStateFlow(false)
    val isLoginSuccess: StateFlow<Boolean> = _isLoginSuccess

    fun loginAdmin(email: String, password: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            _isLoginSuccess.value = false

            try {
                val result = repository.loginAdmin(
                    email,
                    password
                )

                _admin.value = result

                // Simpan token Admin setelah login berhasil
                AdminSession.token = result.token

                _isLoginSuccess.value = true

            } catch (e: Exception) {
                _error.value = e.message ?: "Login Admin gagal"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun resetLogin() {
        _isLoginSuccess.value = false
        _error.value = null
    }
}

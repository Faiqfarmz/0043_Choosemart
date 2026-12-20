
package com.example.projectakhir.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projectakhir.data.model.PesananRequest
import com.example.projectakhir.data.model.PesananResponse
import com.example.projectakhir.data.remote.RetrofitClient
import com.example.projectakhir.data.repository.PesananRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PesananViewModel : ViewModel() {

    private val repository =
        PesananRepository(RetrofitClient.apiService)

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _pesananBerhasil =
        MutableStateFlow<PesananResponse?>(null)
    val pesananBerhasil: StateFlow<PesananResponse?> =
        _pesananBerhasil

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    fun buatPesanan(request: PesananRequest) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            _pesananBerhasil.value = null

            try {
                _pesananBerhasil.value =
                    repository.buatPesanan(request)
            } catch (e: Exception) {
                _error.value =
                    e.message ?: "Gagal membuat pesanan."
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun resetStatus() {
        _pesananBerhasil.value = null
        _error.value = null
        _isLoading.value = false
    }
}


package com.example.projectakhir.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projectakhir.data.model.PesananPelanggan
import com.example.projectakhir.data.repository.LacakPesananRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class LacakPesananViewModel : ViewModel() {

    private val repository = LacakPesananRepository()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _pesanan = MutableStateFlow<PesananPelanggan?>(null)
    val pesanan: StateFlow<PesananPelanggan?> = _pesanan

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    fun lacakPesanan(kodePesanan: String, noHp: String) {
        if (kodePesanan.isBlank() || noHp.isBlank()) {
            _error.value = "Kode pesanan dan nomor HP wajib diisi."
            _pesanan.value = null
            return
        }

        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            _pesanan.value = null

            try {
                _pesanan.value = repository.lacakPesanan(
                    kodePesanan.trim(),
                    noHp.trim()
                )
            } catch (e: Exception) {
                _error.value = e.message ?: "Gagal melacak pesanan."
            } finally {
                _isLoading.value = false
            }
        }
    }
}


package com.example.projectakhir.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projectakhir.data.model.PesananAdmin
import com.example.projectakhir.data.repository.PesananRiwayatRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PesananRiwayatViewModel : ViewModel() {

    private val repository = PesananRiwayatRepository()

    private val _daftarPesanan =
        MutableStateFlow<List<PesananAdmin>>(emptyList())
    val daftarPesanan: StateFlow<List<PesananAdmin>> = _daftarPesanan

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    fun ambilRiwayatPesanan(noHp: String) {
        if (noHp.isBlank()) {
            _error.value = "Nomor HP wajib diisi."
            return
        }

        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            try {
                _daftarPesanan.value =
                    repository.getRiwayatPesanan(noHp.trim())
            } catch (e: Exception) {
                _error.value =
                    e.message ?: "Gagal mengambil riwayat pesanan."
            } finally {
                _isLoading.value = false
            }
        }
    }
}

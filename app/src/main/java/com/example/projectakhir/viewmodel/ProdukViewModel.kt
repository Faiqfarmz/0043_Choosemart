package com.example.projectakhir.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projectakhir.data.model.Produk
import com.example.projectakhir.data.remote.ApiConfig
import com.example.projectakhir.data.repository.ProdukRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ProdukViewModel : ViewModel() {

    private val repository = ProdukRepository(
        ApiConfig.getApiService()
    )

    private val _daftarProduk =
        MutableStateFlow<List<Produk>>(emptyList())
    val daftarProduk: StateFlow<List<Produk>> = _daftarProduk

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    fun getProduk() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            try {
                _daftarProduk.value = repository.getProduk()
            } catch (e: Exception) {
                _error.value = e.message ?: "Terjadi kesalahan"
            } finally {
                _isLoading.value = false
            }
        }
    }
}

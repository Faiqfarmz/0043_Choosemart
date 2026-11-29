
package com.example.projectakhir.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projectakhir.data.model.Produk
import com.example.projectakhir.data.remote.ApiConfig
import com.example.projectakhir.data.repository.ProdukRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import android.util.Log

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

            Log.d("CHOOSEMART_API", "Mulai mengambil data produk")

            try {
                val hasil = repository.getProduk()

                _daftarProduk.value = hasil

                Log.d("CHOOSEMART_API", "Berhasil mengambil ${hasil.size} produk")
            } catch (e: Exception) {
                _error.value = e.message ?: "Terjadi kesalahan"

                Log.e("CHOOSEMART_API", "Gagal mengambil data produk", e)
            } finally {
                _isLoading.value = false
            }
        }
    }
}

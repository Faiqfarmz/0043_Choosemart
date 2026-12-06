
package com.example.projectakhir.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projectakhir.data.model.Produk
import com.example.projectakhir.data.model.ProdukRequest
import com.example.projectakhir.data.remote.ApiConfig
import com.example.projectakhir.data.repository.ProdukRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ProdukViewModel : ViewModel() {

    private val repository = ProdukRepository(
        ApiConfig.getApiService()
    )

    // Daftar produk
    private val _daftarProduk = MutableStateFlow<List<Produk>>(emptyList())
    val daftarProduk: StateFlow<List<Produk>> = _daftarProduk

    // Loading daftar produk
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    // Loading operasi CRUD
    private val _isOperationLoading = MutableStateFlow(false)
    val isOperationLoading: StateFlow<Boolean> = _isOperationLoading

    // Pesan error
    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    // Pesan berhasil
    private val _successMessage = MutableStateFlow<String?>(null)
    val successMessage: StateFlow<String?> = _successMessage

    // Mengambil daftar produk
    fun getProduk() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            try {
                val hasil = repository.getProduk()
                _daftarProduk.value = hasil

                Log.d(
                    "CHOOSEMART_API",
                    "Berhasil mengambil ${hasil.size} produk"
                )

            } catch (e: Exception) {
                _error.value = e.message ?: "Gagal mengambil data produk"

                Log.e(
                    "CHOOSEMART_API",
                    "Gagal mengambil data produk",
                    e
                )

            } finally {
                _isLoading.value = false
            }
        }
    }

    // Menambahkan produk
    fun tambahProduk(request: ProdukRequest) {
        viewModelScope.launch {
            _isOperationLoading.value = true
            _error.value = null
            _successMessage.value = null

            try {
                repository.tambahProduk(request)

                _daftarProduk.value = repository.getProduk()
                _successMessage.value = "Produk berhasil ditambahkan"

            } catch (e: Exception) {
                _error.value = e.message ?: "Gagal menambahkan produk"

            } finally {
                _isOperationLoading.value = false
            }
        }
    }

    // Mengedit produk
    fun updateProduk(
        id: Int,
        request: ProdukRequest
    ) {
        viewModelScope.launch {
            _isOperationLoading.value = true
            _error.value = null
            _successMessage.value = null

            try {
                repository.updateProduk(id, request)

                _daftarProduk.value = repository.getProduk()
                _successMessage.value = "Produk berhasil diperbarui"

            } catch (e: Exception) {
                _error.value = e.message ?: "Gagal mengedit produk"

            } finally {
                _isOperationLoading.value = false
            }
        }
    }

    // Menghapus produk
    fun hapusProduk(id: Int) {
        viewModelScope.launch {
            _isOperationLoading.value = true
            _error.value = null
            _successMessage.value = null

            try {
                repository.hapusProduk(id)

                _daftarProduk.value = repository.getProduk()
                _successMessage.value = "Produk berhasil dihapus"

            } catch (e: Exception) {
                _error.value = e.message ?: "Gagal menghapus produk"

            } finally {
                _isOperationLoading.value = false
            }
        }
    }

    // Membersihkan pesan
    fun clearMessage() {
        _error.value = null
        _successMessage.value = null
    }
}

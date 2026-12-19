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

    private val _daftarProduk =
        MutableStateFlow<List<Produk>>(emptyList())
    val daftarProduk: StateFlow<List<Produk>> = _daftarProduk

    private val _detailProduk =
        MutableStateFlow<Produk?>(null)
    val detailProduk: StateFlow<Produk?> = _detailProduk

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _isOperationLoading = MutableStateFlow(false)
    val isOperationLoading: StateFlow<Boolean> = _isOperationLoading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    private val _successMessage = MutableStateFlow<String?>(null)
    val successMessage: StateFlow<String?> = _successMessage

    fun getProduk() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            try {
                _daftarProduk.value = repository.getProduk()
            } catch (e: Exception) {
                _error.value = e.message ?: "Gagal mengambil data produk"
                Log.e("CHOOSEMART_API", "GET produk gagal", e)
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun getProdukById(id: Int) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            _detailProduk.value = null

            try {
                _detailProduk.value = repository.getProdukById(id)
            } catch (e: Exception) {
                _error.value = e.message ?: "Gagal mengambil detail produk"
                Log.e("CHOOSEMART_API", "GET detail produk gagal", e)
            } finally {
                _isLoading.value = false
            }
        }
    }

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
                Log.e("CHOOSEMART_API", "POST produk gagal", e)
            } finally {
                _isOperationLoading.value = false
            }
        }
    }

    fun updateProduk(id: Int, request: ProdukRequest) {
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
                Log.e("CHOOSEMART_API", "PUT produk gagal", e)
            } finally {
                _isOperationLoading.value = false
            }
        }
    }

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
                Log.e("CHOOSEMART_API", "DELETE produk gagal", e)
            } finally {
                _isOperationLoading.value = false
            }
        }
    }

    fun clearMessage() {
        _error.value = null
        _successMessage.value = null
    }

    fun clearDetailProduk() {
        _detailProduk.value = null
        _error.value = null
    }
}
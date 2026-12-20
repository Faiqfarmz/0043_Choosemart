package com.example.projectakhir.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projectakhir.data.model.Kategori
import com.example.projectakhir.data.remote.RetrofitClient
import com.example.projectakhir.data.repository.KategoriRepository
import com.example.projectakhir.data.session.AdminSession
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class KategoriViewModel : ViewModel() {

    private val repository =
        KategoriRepository(RetrofitClient.apiService)

    private val _daftarKategori =
        MutableStateFlow<List<Kategori>>(emptyList())
    val daftarKategori: StateFlow<List<Kategori>> = _daftarKategori

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _pesan = MutableStateFlow<String?>(null)
    val pesan: StateFlow<String?> = _pesan

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    fun ambilKategori() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            try {
                _daftarKategori.value = repository.getKategori()
            } catch (e: Exception) {
                _error.value = e.message
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun tambahKategori(nama: String) {
        jalankanAksi("Kategori berhasil ditambahkan") {
            repository.tambahKategori(
                AdminSession.token ?: throw Exception("Silakan login sebagai admin"),
                nama
            )
        }
    }

    fun updateKategori(id: Int, nama: String) {
        jalankanAksi("Kategori berhasil diperbarui") {
            repository.updateKategori(
                AdminSession.token ?: throw Exception("Silakan login sebagai admin"),
                id,
                nama
            )
        }
    }

    fun hapusKategori(id: Int) {
        jalankanAksi("Kategori berhasil dihapus") {
            repository.hapusKategori(
                AdminSession.token ?: throw Exception("Silakan login sebagai admin"),
                id
            )
        }
    }

    private fun jalankanAksi(
        pesanSukses: String,
        aksi: suspend () -> Unit
    ) {
        viewModelScope.launch {
            _isLoading.value = true
            _pesan.value = null
            _error.value = null

            try {
                aksi()
                _pesan.value = pesanSukses
                _daftarKategori.value = repository.getKategori()
            } catch (e: Exception) {
                _error.value = e.message
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun resetPesan() {
        _pesan.value = null
        _error.value = null
    }
}
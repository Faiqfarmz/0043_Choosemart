
package com.example.projectakhir.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projectakhir.data.repository.AdminPesananRepository
import com.example.projectakhir.ui.state.PesananUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class AdminPesananViewModel : ViewModel() {

    private val repository = AdminPesananRepository()

    private val _uiState = MutableStateFlow(PesananUiState())
    val uiState: StateFlow<PesananUiState> = _uiState.asStateFlow()

    fun getAllPesanan() {
        viewModelScope.launch {
            _uiState.update {
                it.copy(isLoading = true, error = null, message = null)
            }

            try {
                val data = repository.getAllPesanan()

                _uiState.update {
                    it.copy(
                        isLoading = false,
                        daftarPesanan = data,
                        error = null
                    )
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        error = e.message ?: "Gagal mengambil pesanan."
                    )
                }
            }
        }
    }

    fun getPesananById(id: Int) {
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    isLoading = true,
                    error = null,
                    detailPesanan = null
                )
            }

            try {
                val data = repository.getPesananById(id)

                _uiState.update {
                    it.copy(
                        isLoading = false,
                        detailPesanan = data,
                        error = null
                    )
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        error = e.message ?: "Gagal mengambil detail pesanan."
                    )
                }
            }
        }
    }

    fun updateStatusPesanan(id: Int, status: String) {
        viewModelScope.launch {
            _uiState.update {
                it.copy(isLoading = true, error = null, message = null)
            }

            try {
                val hasil = repository.updateStatusPesanan(id, status)

                _uiState.update {
                    it.copy(
                        isLoading = false,
                        message = hasil
                    )
                }

                getPesananById(id)
                getAllPesanan()

            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        error = e.message ?: "Gagal mengubah status."
                    )
                }
            }
        }
    }

    fun clearDetail() {
        _uiState.update {
            it.copy(detailPesanan = null, error = null, message = null)
        }
    }
}

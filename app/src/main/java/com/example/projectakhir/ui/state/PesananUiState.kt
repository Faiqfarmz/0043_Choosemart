
package com.example.projectakhir.ui.state

import com.example.projectakhir.data.model.PesananAdmin
import com.example.projectakhir.data.model.PesananDetailAdmin

data class PesananUiState(
    val isLoading: Boolean = false,
    val daftarPesanan: List<PesananAdmin> = emptyList(),
    val detailPesanan: PesananDetailAdmin? = null,
    val error: String? = null,
    val message: String? = null
)

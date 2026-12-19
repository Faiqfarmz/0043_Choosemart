
package com.example.projectakhir.viewmodel

import androidx.lifecycle.ViewModel
import com.example.projectakhir.data.model.KeranjangItem
import com.example.projectakhir.data.model.Produk
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class KeranjangViewModel : ViewModel() {

    private val _daftarKeranjang =
        MutableStateFlow<List<KeranjangItem>>(emptyList())

    val daftarKeranjang: StateFlow<List<KeranjangItem>> =
        _daftarKeranjang

    fun tambahProduk(produk: Produk): Boolean {
        if (produk.stok <= 0) return false

        val daftarLama = _daftarKeranjang.value.toMutableList()
        val index = daftarLama.indexOfFirst {
            it.produk.id == produk.id
        }

        if (index >= 0) {
            val itemLama = daftarLama[index]

            if (itemLama.jumlah >= produk.stok) {
                return false
            }

            daftarLama[index] = itemLama.copy(
                jumlah = itemLama.jumlah + 1
            )
        } else {
            daftarLama.add(
                KeranjangItem(
                    produk = produk,
                    jumlah = 1
                )
            )
        }

        _daftarKeranjang.value = daftarLama
        return true
    }

    fun tambahJumlah(produkId: Int) {
        ubahJumlah(produkId, 1)
    }

    fun kurangiJumlah(produkId: Int) {
        ubahJumlah(produkId, -1)
    }

    private fun ubahJumlah(produkId: Int, perubahan: Int) {
        _daftarKeranjang.value =
            _daftarKeranjang.value.mapNotNull { item ->

                if (item.produk.id != produkId) {
                    item
                } else {
                    val jumlahBaru = item.jumlah + perubahan

                    when {
                        jumlahBaru <= 0 -> null

                        jumlahBaru > item.produk.stok -> item

                        else -> item.copy(jumlah = jumlahBaru)
                    }
                }
            }
    }

    fun hapusProduk(produkId: Int) {
        _daftarKeranjang.value =
            _daftarKeranjang.value.filter {
                it.produk.id != produkId
            }
    }

    fun kosongkanKeranjang() {
        _daftarKeranjang.value = emptyList()
    }

    fun hitungTotal(): Double {
        return _daftarKeranjang.value.sumOf {
            it.subtotal
        }
    }

    fun hitungJumlahItem(): Int {
        return _daftarKeranjang.value.sumOf {
            it.jumlah
        }
    }
}

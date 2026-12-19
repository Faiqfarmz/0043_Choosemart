
package com.example.projectakhir.data.model

data class KeranjangItem(
    val produk: Produk,
    val jumlah: Int
) {
    val subtotal: Double
        get() = produk.harga * jumlah
}

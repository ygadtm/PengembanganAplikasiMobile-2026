package id.ac.itera.laporkampus.ui

import id.ac.itera.laporkampus.data.Sumber
import id.ac.itera.laporkampus.model.Laporan
import kotlinx.coroutines.flow.flow

class SumberUji : Sumber<Laporan> {
    val terkirim = mutableListOf<Laporan>()
    var gagal = false

    override suspend fun semua() = terkirim
    override suspend fun ambil(id: Int) = terkirim.first { it.id == id }
    override fun pantau(id: Int) = flow { emit(ambil(id)) }
    override suspend fun kirim(baru: Laporan): Laporan {
        if (gagal) error("jaringan mati")
        val tersimpan = baru.copy(id = terkirim.size + 1)
        terkirim += tersimpan
        return tersimpan
    }
}

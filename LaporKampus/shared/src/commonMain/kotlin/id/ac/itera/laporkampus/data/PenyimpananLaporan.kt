package id.ac.itera.laporkampus.data

import id.ac.itera.laporkampus.model.Laporan
import id.ac.itera.laporkampus.model.StatusLaporan
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update

object PenyimpananLaporan {
    private val _daftar = MutableStateFlow<List<Laporan>>(buatContohLaporan(10))
    val daftar: StateFlow<List<Laporan>> = _daftar.asStateFlow()

    fun pantau(id: Int): Flow<Laporan?> =
        daftar.map { list -> list.find { it.id == id } }

    fun tambah(judul: String, lokasi: String) {
        _daftar.update { lama ->
            val idBaru = (lama.maxOfOrNull { it.id } ?: 0) + 1
            val laporanBaru = Laporan(
                id = idBaru,
                judul = judul.trim(),
                lokasi = lokasi.trim(),
                fotoUrl = null,
                status = StatusLaporan.Baru
            )
            listOf(laporanBaru) + lama
        }
    }

    fun ubahStatus(id: Int, statusBaru: StatusLaporan) {
        _daftar.update { lama ->
            lama.map { item ->
                if (item.id == id) item.copy(status = statusBaru) else item
            }
        }
    }

    private fun buatContohLaporan(jumlah: Int = 10): List<Laporan> {
        val daftarMasalah = listOf(
            "Proyektor mati",
            "AC tidak dingin",
            "Keran bocor",
            "Lampu kelas mati",
            "Kursi rusak"
        )
        val daftarLokasi = listOf(
            "GKU 1",
            "GKU 2",
            "Labtek 1",
            "Labtek 2",
            "Gedung E",
            "Perpustakaan"
        )

        return List(jumlah) { indeks ->
            val id = indeks + 1
            val status = when (indeks % 4) {
                0 -> StatusLaporan.Baru
                1 -> StatusLaporan.Diproses("Pak Joko")
                2 -> StatusLaporan.Selesai("Sudah diperbaiki")
                else -> StatusLaporan.Ditolak("Laporan duplikat")
            }
            Laporan(
                id = id,
                judul = "${daftarMasalah[indeks % daftarMasalah.size]} #$id",
                lokasi = "${daftarLokasi[indeks % daftarLokasi.size]} R${101 + (indeks % 20)}",
                fotoUrl = if (indeks % 2 == 0) "https://itera.ac.id/foto/$id.jpg" else null,
                status = status
            )
        }
    }
}
package id.ac.itera.laporkampus

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import id.ac.itera.laporkampus.model.Laporan
import id.ac.itera.laporkampus.model.StatusLaporan
import id.ac.itera.laporkampus.ui.LayarDaftar

fun buatContohLaporan(jumlah: Int = 200): List<Laporan> {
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

@Composable
@Preview
fun App() {
    val contohLaporan = buatContohLaporan(200)
    MaterialTheme {
        LayarDaftar(semua = contohLaporan)
    }
}
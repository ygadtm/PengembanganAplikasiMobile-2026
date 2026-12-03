package id.ac.itera.laporkampus.data

import id.ac.itera.laporkampus.model.Laporan
import id.ac.itera.laporkampus.model.StatusLaporan
import kotlinx.coroutines.delay

class SumberLaporanPalsu(
    private val simulasiGagal: Boolean = false
) : SumberLaporan {

    private val daftarLaporan = listOf(
        Laporan(
            id = 1,
            judul = "Proyektor mati",
            lokasi = "GKU 1 R201",
            fotoUrl = "https://itera.ac.id/foto/proyektor.jpg",
            status = StatusLaporan.Diproses("Pak Joko")
        ),
        Laporan(
            id = 2,
            judul = "AC tidak dingin",
            lokasi = "Labtek 2 R104",
            fotoUrl = null,
            status = StatusLaporan.Baru
        ),
        Laporan(
            id = 3,
            judul = "Kran air bocor",
            lokasi = "Gedung E Lt. 1",
            fotoUrl = "https://itera.ac.id/foto/kran.jpg",
            status = StatusLaporan.Selesai("Sudah diganti klep baru")
        )
    )

    override suspend fun ambilSemua(): List<Laporan> {
        delay(800) // Simulasi jeda jaringan 800 ms
        if (simulasiGagal) {
            throw RuntimeException("Gagal terhubung ke server LaporKampus")
        }
        return daftarLaporan
    }

    override suspend fun cariById(id: Int): Laporan? {
        delay(500) // Simulasi jeda pencarian detail 500 ms
        return daftarLaporan.find { it.id == id }
    }
}
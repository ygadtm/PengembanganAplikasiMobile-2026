package id.ac.itera.laporkampus.data

import id.ac.itera.laporkampus.model.Laporan
import id.ac.itera.laporkampus.model.StatusLaporan
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.withContext

class SumberLaporanPalsu : SumberLaporan {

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
        delay(800)
        return daftarLaporan
    }

    override suspend fun muatDetail(id: Int): Laporan? = withContext(Dispatchers.IO) {
        delay(500)
        daftarLaporan.find { it.id == id }
    }

    override fun pantau(id: Int): Flow<Laporan> = flow {
        val dasar = daftarLaporan.find { it.id == id } ?: return@flow

        emit(dasar.copy(status = StatusLaporan.Baru))
        delay(1000)

        emit(dasar.copy(status = StatusLaporan.Diproses("Pak Joko")))
        delay(1000)

        emit(dasar.copy(status = StatusLaporan.Selesai("Sudah diperbaiki")))
    }
}
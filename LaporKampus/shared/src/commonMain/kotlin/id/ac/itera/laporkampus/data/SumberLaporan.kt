package id.ac.itera.laporkampus.data

import id.ac.itera.laporkampus.model.Laporan

interface SumberLaporan {
    suspend fun ambilSemua(): List<Laporan>
    suspend fun muatDetail(id: Int): Laporan?
}
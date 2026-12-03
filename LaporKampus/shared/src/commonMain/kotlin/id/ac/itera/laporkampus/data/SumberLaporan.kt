package id.ac.itera.laporkampus.data

import id.ac.itera.laporkampus.model.Laporan
import kotlinx.coroutines.flow.Flow
interface SumberLaporan {
    suspend fun ambilSemua(): List<Laporan>
    suspend fun muatDetail(id: Int): Laporan?
    fun pantau(id: Int): Flow<Laporan>
}
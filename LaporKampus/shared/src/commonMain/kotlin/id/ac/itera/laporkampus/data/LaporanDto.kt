package id.ac.itera.laporkampus.data // <-- pastikan sama persis dengan LaporanApi.kt

import kotlinx.serialization.Serializable

@Serializable
data class LaporanDto(
    val id: Int,
    val judul: String,
    val lokasi: String,
    val status: String,
    val petugas: String? = null,
    val catatan: String? = null
)

@Serializable
data class LaporanBaruDto(
    val judul: String,
    val lokasi: String
)
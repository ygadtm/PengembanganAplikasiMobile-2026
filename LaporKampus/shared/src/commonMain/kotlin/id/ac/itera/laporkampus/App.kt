package id.ac.itera.laporkampus

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import id.ac.itera.laporkampus.model.Laporan
import id.ac.itera.laporkampus.model.StatusLaporan
import id.ac.itera.laporkampus.ui.LayarDaftar

@Composable
@Preview
fun App() {
    val contohLaporan = listOf(
        Laporan(1, "Proyektor mati", "GKU 1 R201", null, StatusLaporan.Baru),
        Laporan(2, "AC mati", "GKU 2 R305", null, StatusLaporan.Diproses("Pak Joko")),
        Laporan(3, "Keran bocor", "Perpustakaan", null, StatusLaporan.Selesai("Sudah diperbaiki"))
    )
    MaterialTheme {
        LayarDaftar(semua = contohLaporan)
    }
}
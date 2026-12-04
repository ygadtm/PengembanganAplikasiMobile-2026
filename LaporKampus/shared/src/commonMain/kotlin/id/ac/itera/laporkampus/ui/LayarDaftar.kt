package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import id.ac.itera.laporkampus.model.Laporan
import id.ac.itera.laporkampus.model.ringkas
@Composable
fun LayarDaftar(semua: List<Laporan>) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("LaporKampus", fontSize = 28.sp)
        Text("${semua.size} laporan aktif", color = Color.Gray)

        semua.getOrNull(0)?.let { laporan ->
            KartuLaporan(laporan)
        }

        semua.getOrNull(1)?.let { laporan ->
            KartuLaporan(laporan, ringkas = true)
        }

        semua.getOrNull(2)?.let { laporan ->
            KartuLaporan(laporan, ringkas = false) { terpilih ->
                println("Kartu diklik: ${terpilih.ringkas()}")
            }
        }
    }
}
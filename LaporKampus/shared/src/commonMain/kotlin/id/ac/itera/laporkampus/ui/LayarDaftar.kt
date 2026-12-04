package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import id.ac.itera.laporkampus.model.Laporan
import id.ac.itera.laporkampus.model.StatusLaporan
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun DaftarScreen(
    vm: DaftarViewModel = koinViewModel(),
    bukaDetail: (Int) -> Unit
) {
    val state by vm.uiState.collectAsState()

    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        when (val s = state) {
            DaftarUiState.Memuat -> CircularProgressIndicator()
            is DaftarUiState.Berhasil -> LayarDaftar(s.laporan, bukaDetail)
            is DaftarUiState.Gagal -> PesanGagal(s.pesan, vm::muat)
            DaftarUiState.Kosong -> Text("Belum ada laporan")
        }
    }
}

@Composable
fun PesanGagal(pesan: String, onCobaLagi: () -> Unit) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(pesan)
        Button(onClick = onCobaLagi) {
            Text("Coba lagi")
        }
    }
}

@Composable
fun LayarDaftar(
    semua: List<Laporan>,
    bukaDetail: (Int) -> Unit = {}
) {
    val laporanAktif = semua
        .filter { it.status !is StatusLaporan.Selesai }
        .sortedByDescending { it.id }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text("LaporKampus", fontSize = 28.sp)
        }
        item {
            Text("${laporanAktif.size} laporan aktif", color = Color.Gray)
        }
        item {
            OutlinedButton(
                onClick = { bukaDetail(999) }
            ) {
                Text("Uji ID Tidak Ada (#999)")
            }
        }
        items(laporanAktif, key = { it.id }) { laporan ->
            KartuLaporan(laporan) { terpilih ->
                bukaDetail(terpilih.id)
            }
        }
    }
}

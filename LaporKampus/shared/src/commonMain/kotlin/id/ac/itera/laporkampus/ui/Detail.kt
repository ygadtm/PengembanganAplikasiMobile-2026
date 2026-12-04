package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import id.ac.itera.laporkampus.data.PenyimpananLaporan
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.parameter.parametersOf
import id.ac.itera.laporkampus.model.Laporan
import id.ac.itera.laporkampus.model.StatusLaporan
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

sealed interface DetailUiState {
    data object Memuat : DetailUiState
    data object TidakDitemukan : DetailUiState
    data class Ada(val laporan: Laporan) : DetailUiState
}

class DetailViewModel(private val id: Int) : ViewModel() {
    val uiState: StateFlow<DetailUiState> = PenyimpananLaporan.pantau(id)
        .map { laporan ->
            if (laporan != null) {
                DetailUiState.Ada(laporan)
            } else {
                DetailUiState.TidakDitemukan
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = DetailUiState.Memuat
        )

    fun tandaiDiproses() {
        PenyimpananLaporan.ubahStatus(id, StatusLaporan.Diproses("Pak Joko"))
    }

    fun tandaiSelesai() {
        PenyimpananLaporan.ubahStatus(id, StatusLaporan.Selesai("Sudah diperbaiki"))
    }
}

@Composable
fun LayarDetail(
    id: Int,
    kembali: () -> Unit,
    vm: DetailViewModel = koinViewModel(key = "detail-$id") { parametersOf(id) }
) {
    val state by vm.uiState.collectAsState()

    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        OutlinedButton(onClick = kembali) {
            Text("← Kembali")
        }

        when (val s = state) {
            is DetailUiState.Memuat -> {
                CircularProgressIndicator()
                Text("Memuat detail laporan #$id...")
            }

            is DetailUiState.TidakDitemukan -> {
                Text(
                    text = "Laporan tidak ditemukan",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.error
                )
                Text("Data laporan dengan ID #$id tidak tersedia di penyimpanan.")
            }

            is DetailUiState.Ada -> {
                val laporan = s.laporan
                val teksStatus = when (laporan.status) {
                    is StatusLaporan.Baru -> "Baru"
                    is StatusLaporan.Diproses -> "Diproses"
                    is StatusLaporan.Selesai -> "Selesai"
                    is StatusLaporan.Ditolak -> "Ditolak"
                }

                Text(
                    text = "Detail Laporan #${laporan.id}",
                    style = MaterialTheme.typography.headlineSmall
                )

                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(laporan.judul, style = MaterialTheme.typography.titleMedium)
                        Text("Lokasi: ${laporan.lokasi}")
                        Text("Status: $teksStatus")
                        Text("Lampiran foto: ${laporan.fotoUrl ?: "Tidak ada"}")
                    }
                }

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(onClick = vm::tandaiDiproses) {
                        Text("Set Diproses")
                    }
                    OutlinedButton(onClick = vm::tandaiSelesai) {
                        Text("Set Selesai")
                    }
                }
            }
        }
    }
}
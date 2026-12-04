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
import androidx.lifecycle.viewmodel.compose.viewModel
import id.ac.itera.laporkampus.data.PenyimpananLaporan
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
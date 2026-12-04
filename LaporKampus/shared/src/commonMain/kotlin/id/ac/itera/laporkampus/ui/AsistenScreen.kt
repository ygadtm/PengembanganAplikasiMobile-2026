package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import id.ac.itera.laporkampus.ai.AsistenLaporan
import id.ac.itera.laporkampus.ai.AsistenPalsu

@Composable
fun AsistenScreen(
    asisten: AsistenLaporan = AsistenPalsu(),
    vm: AsistenViewModel = viewModel { AsistenViewModel(asisten) }
) {
    val state by vm.ui.collectAsState()
    var deskripsi by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Asisten AI Kampus", style = MaterialTheme.typography.headlineSmall)

        OutlinedTextField(
            value = deskripsi,
            onValueChange = { deskripsi = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Deskripsi laporan") }
        )

        Button(
            onClick = { vm.minta(deskripsi) },
            enabled = deskripsi.isNotBlank() && state !is AsistenUiState.Memuat
        ) {
            Text("Minta saran AI")
        }

        when (val s = state) {
            AsistenUiState.Kosong -> {}
            AsistenUiState.Memuat -> CircularProgressIndicator()
            is AsistenUiState.Saran -> KartuSaran(
                saran = s.isi,
                onPakai = { vm.abaikan() },
                onAbaikan = { vm.abaikan() }
            )
            is AsistenUiState.Gagal -> Text(
                text = s.pesan,
                color = MaterialTheme.colorScheme.error
            )
        }
    }
}

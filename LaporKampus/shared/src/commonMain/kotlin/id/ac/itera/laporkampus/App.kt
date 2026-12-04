package id.ac.itera.laporkampus

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.ac.itera.laporkampus.data.PenyimpananLaporan
import id.ac.itera.laporkampus.ui.FormLaporanScreen
import id.ac.itera.laporkampus.ui.LayarDaftar

@Composable
@Preview
fun App() {
    val daftarLaporan by PenyimpananLaporan.daftar.collectAsState()
    var bukaForm by rememberSaveable { mutableStateOf(false) }

    MaterialTheme {
        Scaffold(
            floatingActionButton = {
                if (!bukaForm) {
                    Button(onClick = { bukaForm = true }) {
                        Text("+ Buat Laporan")
                    }
                }
            }
        ) { innerPadding ->
            if (bukaForm) {
                Column(modifier = Modifier.padding(innerPadding)) {
                    OutlinedButton(
                        onClick = { bukaForm = false },
                        modifier = Modifier.padding(start = 16.dp, top = 8.dp)
                    ) {
                        Text("← Kembali ke Daftar")
                    }
                    FormLaporanScreen()
                }
            } else {
                Column(modifier = Modifier.padding(innerPadding)) {
                    LayarDaftar(semua = daftarLaporan)
                }
            }
        }
    }
}
package id.ac.itera.laporkampus.ui

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
actual fun TombolFotoBukti(onAdaFoto: (Boolean) -> Unit) {
    Button(onClick = { onAdaFoto(false) }) {
        Text("Pilih foto (desktop)")
    }
}

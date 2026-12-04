package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun AsistenScreen() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Asisten AI Kampus", style = MaterialTheme.typography.headlineSmall)
        Text("Fitur asisten AI akan ditambahkan pada Pertemuan 9.")
    }
}
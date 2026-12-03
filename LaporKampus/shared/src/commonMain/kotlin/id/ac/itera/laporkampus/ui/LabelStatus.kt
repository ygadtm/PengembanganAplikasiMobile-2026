package id.ac.itera.laporkampus.ui
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import id.ac.itera.laporkampus.model.StatusLaporan
import id.ac.itera.laporkampus.model.label

@Composable
fun LabelStatus(status: StatusLaporan) {
    val warna = when (status) {
        is StatusLaporan.Baru -> Color(0xFFE3F2FD)
        is StatusLaporan.Diproses -> Color(0xFFF6EDCF)
        is StatusLaporan.Selesai -> Color(0xFFE8F5E9)
        is StatusLaporan.Ditolak -> Color(0xFFFFEBEE)
    }
    Text(
        text = status.label(),
        fontSize = 12.sp,
        modifier = Modifier
            .background(warna, RoundedCornerShape(50))
            .padding(horizontal = 10.dp, vertical = 4.dp)
    )
}
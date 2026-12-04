package id.ac.itera.laporkampus

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import id.ac.itera.laporkampus.data.DriverFactory
import id.ac.itera.laporkampus.di.initKoin

fun main() {
    initKoin(DriverFactory(), System.getenv("GEMINI_API_KEY") ?: "")
    application {
        Window(
            onCloseRequest = ::exitApplication,
            title = "LaporKampus",
        ) {
            App()
        }
    }
}

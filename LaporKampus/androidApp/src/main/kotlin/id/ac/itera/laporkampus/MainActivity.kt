package id.ac.itera.laporkampus

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import id.ac.itera.laporkampus.data.DriverFactory
import id.ac.itera.laporkampus.di.initKoin

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        initKoin(DriverFactory(applicationContext), BuildConfig.GEMINI_API_KEY)

        setContent {
            App()
        }
    }
}

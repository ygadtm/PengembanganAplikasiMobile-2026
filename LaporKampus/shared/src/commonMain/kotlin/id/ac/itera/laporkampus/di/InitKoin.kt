package id.ac.itera.laporkampus.di

import id.ac.itera.laporkampus.data.DriverFactory
import org.koin.core.context.GlobalContext
import org.koin.core.context.startKoin

fun initKoin(driverFactory: DriverFactory, geminiApiKey: String) {
    if (GlobalContext.getOrNull() == null) {
        startKoin {
            modules(modulPlatform(driverFactory, geminiApiKey), modulData, modulUi)
        }
    }
}

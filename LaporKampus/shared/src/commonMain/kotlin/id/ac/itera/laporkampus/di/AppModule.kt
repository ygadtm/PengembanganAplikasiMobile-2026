package id.ac.itera.laporkampus.di

import id.ac.itera.laporkampus.ai.AsistenGemini
import id.ac.itera.laporkampus.ai.AsistenLaporan
import id.ac.itera.laporkampus.data.DriverFactory
import id.ac.itera.laporkampus.data.LaporanApi
import id.ac.itera.laporkampus.data.Sumber
import id.ac.itera.laporkampus.data.SumberLaporanJaringan
import id.ac.itera.laporkampus.data.buatClient
import id.ac.itera.laporkampus.db.LaporKampusDb
import id.ac.itera.laporkampus.model.Laporan
import id.ac.itera.laporkampus.ui.AsistenViewModel
import id.ac.itera.laporkampus.ui.DaftarViewModel
import id.ac.itera.laporkampus.ui.DetailViewModel
import id.ac.itera.laporkampus.ui.FormLaporanViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

fun modulPlatform(driverFactory: DriverFactory, geminiApiKey: String) = module {
    single { LaporKampusDb(driverFactory.createDriver()) }
    single<AsistenLaporan> { AsistenGemini(get(), geminiApiKey) }
}

val modulData = module {
    single { buatClient() }
    single { LaporanApi(get()) }
    single<Sumber<Laporan>> { SumberLaporanJaringan(get()) }
    single { get<LaporKampusDb>().drafQueries }
}

val modulUi = module {
    viewModel { DaftarViewModel(get()) }
    viewModel { FormLaporanViewModel(get(), get()) }
    viewModel { AsistenViewModel(get()) }
    viewModel { (id: Int) -> DetailViewModel(id) }
}

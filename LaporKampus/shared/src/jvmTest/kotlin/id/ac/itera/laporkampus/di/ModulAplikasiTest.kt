package id.ac.itera.laporkampus.di

import app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver
import id.ac.itera.laporkampus.ai.AsistenGagal
import id.ac.itera.laporkampus.ai.AsistenLaporan
import id.ac.itera.laporkampus.data.Sumber
import id.ac.itera.laporkampus.db.LaporKampusDb
import id.ac.itera.laporkampus.model.Laporan
import id.ac.itera.laporkampus.ui.FormLaporanViewModel
import id.ac.itera.laporkampus.ui.SumberUji
import org.koin.core.context.startKoin
import org.koin.core.context.stopKoin
import org.koin.dsl.module
import org.koin.test.KoinTest
import org.koin.test.get
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertFalse

class ModulAplikasiTest : KoinTest {
    @BeforeTest
    fun mulai() {
        val driver = JdbcSqliteDriver(JdbcSqliteDriver.IN_MEMORY)
        LaporKampusDb.Schema.create(driver)
        val db = LaporKampusDb(driver)

        val modulUji = module {
            single<Sumber<Laporan>> { SumberUji() }
            single<AsistenLaporan> { AsistenGagal() }
            single { db.drafQueries }
        }

        startKoin { modules(modulUi, modulUji) }
    }

    @AfterTest
    fun selesai() = stopKoin()

    @Test
    fun formViewModelDirakitKoin() {
        val vm = get<FormLaporanViewModel>()
        assertFalse(vm.uiState.value.bisaKirim)
    }
}

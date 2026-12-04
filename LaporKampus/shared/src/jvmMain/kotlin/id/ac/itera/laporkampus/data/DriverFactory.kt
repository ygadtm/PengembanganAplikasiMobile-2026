package id.ac.itera.laporkampus.data

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver
import id.ac.itera.laporkampus.db.LaporKampusDb
import java.io.File

actual class DriverFactory {
    actual fun createDriver(): SqlDriver {
        val sudahAda = File("lapor.db").exists()
        val driver = JdbcSqliteDriver("jdbc:sqlite:lapor.db")
        if (!sudahAda) {
            LaporKampusDb.Schema.create(driver)
        }
        return driver
    }
}

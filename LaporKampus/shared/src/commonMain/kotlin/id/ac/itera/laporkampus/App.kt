package id.ac.itera.laporkampus

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import id.ac.itera.laporkampus.ai.AsistenGemini
import id.ac.itera.laporkampus.data.DriverFactory
import id.ac.itera.laporkampus.data.LaporanApi
import id.ac.itera.laporkampus.data.SumberLaporanJaringan
import id.ac.itera.laporkampus.data.buatClient
import id.ac.itera.laporkampus.db.LaporKampusDb
import id.ac.itera.laporkampus.nav.RuteAsisten
import id.ac.itera.laporkampus.nav.RuteBeranda
import id.ac.itera.laporkampus.nav.RuteDetail
import id.ac.itera.laporkampus.nav.RuteForm
import id.ac.itera.laporkampus.nav.RuteProfil
import id.ac.itera.laporkampus.nav.pindahTab
import id.ac.itera.laporkampus.ui.AsistenScreen
import id.ac.itera.laporkampus.ui.DaftarScreen
import id.ac.itera.laporkampus.ui.DaftarViewModel
import id.ac.itera.laporkampus.ui.FormLaporanScreen
import id.ac.itera.laporkampus.ui.FormLaporanViewModel
import id.ac.itera.laporkampus.ui.LayarDetail
import id.ac.itera.laporkampus.ui.ProfileScreen

private data class ItemTab(
    val label: String,
    val ikon: ImageVector,
    val rute: Any
)

private val DAFTAR_TAB = listOf(
    ItemTab("Beranda", Icons.Default.Home, RuteBeranda),
    ItemTab("Asisten", Icons.Default.Star, RuteAsisten),
    ItemTab("Profil", Icons.Default.Person, RuteProfil)
)

@Composable
@Preview
fun App(driverFactory: DriverFactory, geminiApiKey: String = "") {
    val nav = rememberNavController()
    val db = remember { LaporKampusDb(driverFactory.createDriver()) }
    val sumber = remember { SumberLaporanJaringan(LaporanApi(buatClient())) }
    val entry by nav.currentBackStackEntryAsState()

    MaterialTheme {
        Scaffold(
            bottomBar = {
                NavigationBar {
                    DAFTAR_TAB.forEach { tab ->
                        NavigationBarItem(
                            selected = entry?.destination?.hasRoute(tab.rute::class) == true,
                            onClick = { pindahTab(nav, tab.rute) },
                            icon = { Icon(tab.ikon, contentDescription = tab.label) },
                            label = { Text(tab.label) }
                        )
                    }
                }
            }
        ) { innerPadding ->
            NavHost(
                navController = nav,
                startDestination = RuteBeranda,
                modifier = Modifier.padding(innerPadding)
            ) {
                composable<RuteBeranda> {
                    Scaffold(
                        floatingActionButton = {
                            Button(onClick = { nav.navigate(RuteForm) }) {
                                Text("+ Buat Laporan")
                            }
                        }
                    ) { paddingBeranda ->
                        Column(modifier = Modifier.padding(paddingBeranda)) {
                            val vm = viewModel { DaftarViewModel(sumber) }
                            DaftarScreen(
                                vm = vm,
                                bukaDetail = { id -> nav.navigate(RuteDetail(id)) }
                            )
                        }
                    }
                }

                composable<RuteDetail> { entryDetail ->
                    val rute: RuteDetail = entryDetail.toRoute()
                    LayarDetail(
                        id = rute.id,
                        kembali = { nav.popBackStack() }
                    )
                }

                composable<RuteForm> {
                    Column {
                        OutlinedButton(
                            onClick = { nav.popBackStack() },
                            modifier = Modifier.padding(start = 16.dp, top = 8.dp)
                        ) {
                            Text("← Kembali ke Daftar")
                        }
                        val vm = viewModel { FormLaporanViewModel(sumber, db.drafQueries) }
                        FormLaporanScreen(
                            selesai = { nav.popBackStack() },
                            vm = vm
                        )
                    }
                }
                composable<RuteAsisten> {
                    AsistenScreen(asisten = AsistenGemini(buatClient(), geminiApiKey))
                }
                composable<RuteProfil> {
                    ProfileScreen()
                }
            }
        }
    }
}

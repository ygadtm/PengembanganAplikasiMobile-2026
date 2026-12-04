package id.ac.itera.laporkampus

fun ulangi(kali: Int, aksi: (Int) -> Unit) {
    for (indeks in 0 until kali) {
        aksi(indeks)
    }
}
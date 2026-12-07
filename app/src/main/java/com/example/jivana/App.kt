package com.example.jivana

import androidx.activity.compose.BackHandler
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue

enum class Layar { Beranda, Materi, Buat, Contoh, Kuis }

@Composable
fun JivanaApp() {
    var layar by rememberSaveable { mutableStateOf(Layar.Beranda) }
    BackHandler(enabled = layar != Layar.Beranda) { layar = Layar.Beranda }
    val kembali = { layar = Layar.Beranda }

    when (layar) {
        Layar.Beranda -> BerandaScreen(onBuka = { layar = it })
        Layar.Materi -> MateriScreen(onKembali = kembali)
        Layar.Buat -> BuatSuratScreen(onKembali = kembali)
        Layar.Contoh -> ContohScreen(onKembali = kembali)
        Layar.Kuis -> KuisScreen(onKembali = kembali)
    }
}

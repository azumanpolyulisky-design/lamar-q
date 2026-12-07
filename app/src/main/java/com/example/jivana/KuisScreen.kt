package com.example.jivana

import android.content.Context
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.roundToInt

@Composable
fun KuisScreen(onKembali: () -> Unit) {
    val konteks = LocalContext.current
    val prefs = remember { konteks.getSharedPreferences("jivana", Context.MODE_PRIVATE) }

    var no by rememberSaveable { mutableStateOf(0) }
    var skor by rememberSaveable { mutableStateOf(0) }
    var pilih by rememberSaveable { mutableStateOf(-1) }
    var selesai by rememberSaveable { mutableStateOf(false) }
    var terbaik by remember { mutableStateOf(prefs.getInt("skor_terbaik", 0)) }

    Scaffold(topBar = { BilahAtas("Kuis", onKembali) }) { padding ->
        Box(Modifier.padding(padding).fillMaxSize()) {
            if (selesai) {
                HasilKuis(
                    skor = skor,
                    terbaik = terbaik,
                    onUlangi = {
                        no = 0
                        skor = 0
                        pilih = -1
                        selesai = false
                    },
                    onKembali = onKembali
                )
            } else {
                SoalKuis(
                    soal = bankSoal[no],
                    no = no,
                    pilih = pilih,
                    onJawab = { i ->
                        pilih = i
                        if (i == bankSoal[no].benar) skor++
                    },
                    onLanjut = {
                        if (no + 1 >= bankSoal.size) {
                            if (skor > terbaik) {
                                prefs.edit().putInt("skor_terbaik", skor).apply()
                                terbaik = skor
                            }
                            selesai = true
                        } else {
                            no++
                            pilih = -1
                        }
                    }
                )
            }
        }
    }
}

@Composable
private fun SoalKuis(
    soal: Soal,
    no: Int,
    pilih: Int,
    onJawab: (Int) -> Unit,
    onLanjut: () -> Unit
) {
    val cs = MaterialTheme.colorScheme
    Column(
        Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        LinearProgressIndicator(
            progress = { (no + 1f) / bankSoal.size },
            modifier = Modifier.fillMaxWidth()
        )
        Text("Soal ${no + 1} dari ${bankSoal.size}", color = cs.outline, fontSize = 13.sp)
        Text(soal.tanya, fontSize = 18.sp, fontWeight = FontWeight.Bold, lineHeight = 25.sp)

        soal.pilihan.forEachIndexed { i, teks ->
            val warna: Color? = when {
                pilih == -1 -> null
                i == soal.benar -> Color(0xFFD7F0DC)
                i == pilih -> Color(0xFFF8D7D7)
                else -> null
            }
            val tanda = when {
                pilih == -1 -> ""
                i == soal.benar -> "  ✓"
                i == pilih -> "  ✗"
                else -> ""
            }
            val teksWarna = if (warna != null) Color(0xFF212121) else cs.onSurfaceVariant
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(enabled = pilih == -1) { onJawab(i) },
                colors = CardDefaults.cardColors(containerColor = warna ?: cs.surfaceVariant)
            ) {
                Text(
                    "${'A' + i}.  $teks$tanda",
                    modifier = Modifier.padding(14.dp),
                    color = teksWarna,
                    lineHeight = 20.sp
                )
            }
        }

        if (pilih != -1) {
            Card(colors = CardDefaults.cardColors(containerColor = cs.secondaryContainer)) {
                Column(Modifier.padding(14.dp)) {
                    Text(
                        if (pilih == soal.benar) "Jawaban benar" else "Jawaban belum tepat",
                        fontWeight = FontWeight.Bold,
                        color = cs.onSecondaryContainer
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(soal.bahas, color = cs.onSecondaryContainer, lineHeight = 20.sp)
                }
            }
            Button(onClick = onLanjut, modifier = Modifier.fillMaxWidth()) {
                Text(if (no + 1 >= bankSoal.size) "Lihat hasil" else "Soal berikutnya")
            }
        }
    }
}

@Composable
private fun HasilKuis(skor: Int, terbaik: Int, onUlangi: () -> Unit, onKembali: () -> Unit) {
    val cs = MaterialTheme.colorScheme
    val nilai = (skor * 100f / bankSoal.size).roundToInt()
    val pesan = when {
        nilai >= 80 -> "Sangat baik! Kamu sudah menguasai kaidah surat lamaran."
        nilai >= 60 -> "Cukup baik. Pelajari lagi bagian yang masih keliru."
        else -> "Ayo pelajari materinya sekali lagi, lalu coba lagi."
    }
    Column(
        Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("🏆", fontSize = 64.sp)
        Spacer(Modifier.height(12.dp))
        Text("Skor: $skor dari ${bankSoal.size}", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Text("Nilai $nilai", fontSize = 18.sp)
        Spacer(Modifier.height(8.dp))
        Text("Skor terbaik: $terbaik", color = cs.outline)
        Spacer(Modifier.height(12.dp))
        Text(pesan, textAlign = TextAlign.Center)
        Spacer(Modifier.height(24.dp))
        Button(onClick = onUlangi, modifier = Modifier.fillMaxWidth()) { Text("Ulangi kuis") }
        Spacer(Modifier.height(8.dp))
        OutlinedButton(onClick = onKembali, modifier = Modifier.fillMaxWidth()) {
            Text("Kembali ke beranda")
        }
    }
}

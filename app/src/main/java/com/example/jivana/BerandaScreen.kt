package com.example.jivana

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.util.Calendar

private data class Menu(
    val judul: String,
    val keterangan: String,
    val ikon: String,
    val tujuan: Layar,
    val warnaBg: Color,
    val warnaTeks: Color
)

private fun sapaan(): String {
    val jam = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
    return when {
        jam < 11 -> "Selamat pagi"
        jam < 15 -> "Selamat siang"
        jam < 18 -> "Selamat sore"
        else -> "Selamat malam"
    }
}

@Composable
fun BerandaScreen(onBuka: (Layar) -> Unit) {
    val cs = MaterialTheme.colorScheme
    val menu = listOf(
        Menu("Materi", "Bagian & kaidah surat", "📖", Layar.Materi, Color(0xFFE3F2FD), Color(0xFF0D47A1)),
        Menu("Buat Surat", "Susun & simpan PDF", "✍️", Layar.Buat, Color(0xFFFFF3E0), Color(0xFFE65100)),
        Menu("Contoh", "Bagian warna-warni", "📄", Layar.Contoh, Color(0xFFF3E5F5), Color(0xFF6A1B9A)),
        Menu("Kuis", "Uji pemahamanmu", "📝", Layar.Kuis, Color(0xFFE8F5E9), Color(0xFF2E7D32))
    )

    Column(Modifier.fillMaxSize()) {
        // Layout Bagian Atas: Header Banner Berwarna
        Column(
            Modifier
                .fillMaxWidth()
                .background(cs.primary, RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp))
                .statusBarsPadding()
                .padding(horizontal = 24.dp, vertical = 28.dp)
        ) {
            Text(sapaan(), color = cs.onPrimary, fontSize = 16.sp)
            Text("Lamar-Q", color = cs.onPrimary, fontSize = 36.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(8.dp))
            Text(
                "Belajar dan membuat surat lamaran kerja dengan bahasa yang baku.",
                color = cs.onPrimary,
                fontSize = 14.sp
            )
        }

        // Layout Bagian Tengah & Bawah: Menu Grid Berwarna-warni & Kartu Tips
        Column(
            Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .navigationBarsPadding()
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                "Pilih Menu Layanan",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = cs.onBackground
            )

            menu.chunked(2).forEach { baris ->
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    baris.forEach { m ->
                        KartuMenu(m, Modifier.weight(1f)) { onBuka(m.tujuan) }
                    }
                }
            }

            Spacer(Modifier.height(8.dp))

            // Layout Kartu Tips Cepat Berwarna
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFFDE7))
            ) {
                Column(Modifier.padding(16.dp)) {
                    Text(
                        "💡 Tips Cepat Hari Ini",
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFF57F17),
                        fontSize = 15.sp
                    )
                    Spacer(Modifier.height(6.dp))
                    Text(
                        "Gunakan fitur Materi dan Contoh terlebih dahulu untuk memahami struktur surat lamaran yang baik dan benar sebelum menyusunnya di menu Buat Surat.",
                        color = Color(0xFF5D4037),
                        fontSize = 13.sp,
                        lineHeight = 19.sp
                    )
                }
            }
        }
    }
}

@Composable
private fun KartuMenu(m: Menu, modifier: Modifier, onKlik: () -> Unit) {
    Card(
        modifier = modifier.height(150.dp).clickable(onClick = onKlik),
        colors = CardDefaults.cardColors(containerColor = m.warnaBg)
    ) {
        Column(
            Modifier.fillMaxSize().padding(12.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(m.ikon, fontSize = 36.sp)
            Spacer(Modifier.height(8.dp))
            Text(
                m.judul,
                color = m.warnaTeks,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(2.dp))
            Text(
                m.keterangan,
                color = m.warnaTeks.copy(alpha = 0.8f),
                fontSize = 11.sp,
                textAlign = TextAlign.Center
            )
        }
    }
}

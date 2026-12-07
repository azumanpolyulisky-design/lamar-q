package com.example.jivana

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Pemetaan warna aksen untuk setiap label bagian surat [SuratBuilder].
 */
val warnaBagian: Map<String, Color> = mapOf(
    SuratBuilder.L_TANGGAL to Color(0xFFE53935),
    SuratBuilder.L_LAMPIRAN to Color(0xFFFB8C00),
    SuratBuilder.L_PERIHAL to Color(0xFFC49000),
    SuratBuilder.L_ALAMAT to Color(0xFF43A047),
    SuratBuilder.L_SALAM_PEMBUKA to Color(0xFF00897B),
    SuratBuilder.L_ISI to Color(0xFF1E88E5),
    SuratBuilder.L_PENUTUP to Color(0xFF8E24AA),
    SuratBuilder.L_TANDA_TANGAN to Color(0xFFD81B60)
)

/**
 * Bilah navigasi atas (Top App Bar) standar aplikasi.
 *
 * @param judul Teks judul yang ditampilkan pada bilah atas.
 * @param onKembali Aksi callback saat tombol navigasi kembali ditekan.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BilahAtas(judul: String, onKembali: () -> Unit) {
    TopAppBar(
        title = { Text(judul) },
        navigationIcon = {
            IconButton(onClick = onKembali) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Kembali")
            }
        }
    )
}

/**
 * Komponen pratinjau surat berbentuk kertas putih.
 *
 * @param bagian Daftar bagian surat ([SuratBagian]) yang akan ditampilkan.
 * @param berwarna Jika `true`, setiap bagian surat diberi garis aksen warna dan labelnya.
 */
@Composable
fun SuratPreview(bagian: List<SuratBagian>, berwarna: Boolean = false) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = Color.White,
        shape = RoundedCornerShape(8.dp),
        shadowElevation = 4.dp
    ) {
        Column(Modifier.padding(16.dp)) {
            bagian.forEach { BagianSurat(it, berwarna) }
        }
    }
}

/** Gaya teks standar untuk isi konten surat (menggunakan font Serif). */
private val gayaSurat = TextStyle(
    fontFamily = FontFamily.Serif,
    fontSize = 13.5.sp,
    lineHeight = 20.sp,
    color = Color(0xFF212121)
)

/**
 * Menampilkan satu bagian surat.
 *
 * @param b Data bagian surat ([SuratBagian]).
 * @param berwarna Menentukan apakah bagian surat ditampilkan dengan balok warna dan label.
 */
@Composable
private fun BagianSurat(b: SuratBagian, berwarna: Boolean) {
    val bawah = if (b.rapat) 2.dp else 12.dp
    Box(Modifier.fillMaxWidth().padding(bottom = bawah)) {
        if (!berwarna) {
            IsiBagian(b)
        } else {
            val c = warnaBagian[b.label] ?: Color.Gray
            Row(
                Modifier
                    .fillMaxWidth()
                    .height(IntrinsicSize.Min)
                    .background(c.copy(alpha = 0.12f))
            ) {
                Box(Modifier.width(4.dp).fillMaxHeight().background(c))
                Column(
                    Modifier
                        .weight(1f)
                        .padding(start = 10.dp, top = 6.dp, end = 8.dp, bottom = 8.dp)
                ) {
                    Text(b.label, color = c, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(2.dp))
                    IsiBagian(b)
                }
            }
        }
    }
}

/**
 * Menampilkan isi teks dari bagian surat dengan perataan tertentu (kiri atau kanan).
 *
 * @param b Data bagian surat ([SuratBagian]).
 */
@Composable
private fun IsiBagian(b: SuratBagian) {
    Box(
        Modifier.fillMaxWidth(),
        contentAlignment = if (b.rata == Rata.Kanan) Alignment.CenterEnd else Alignment.CenterStart
    ) {
        Text(b.teks, style = gayaSurat)
    }
}

/**
 * Legenda penjelas warna aksen untuk setiap struktur bagian surat.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun LegendaBagian() {
    FlowRow(
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        warnaBagian.forEach { (nama, c) ->
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.size(10.dp).background(c, CircleShape))
                Spacer(Modifier.width(6.dp))
                Text(nama, fontSize = 12.sp)
            }
        }
    }
}

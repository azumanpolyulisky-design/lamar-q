package com.example.jivana

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContohScreen(onKembali: () -> Unit) {
    var terpilih by rememberSaveable { mutableStateOf(0) }
    val contoh = daftarContoh[terpilih]

    Scaffold(topBar = { BilahAtas("Contoh Surat", onKembali) }) { padding ->
        Column(
            Modifier
                .padding(padding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            Row(
                Modifier.horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                daftarContoh.forEachIndexed { i, c ->
                    FilterChip(
                        selected = terpilih == i,
                        onClick = { terpilih = i },
                        label = { Text(c.judul) }
                    )
                }
            }
            Spacer(Modifier.height(12.dp))
            Text(
                "Setiap bagian surat ditandai dengan warna dan nama bagiannya.",
                fontSize = 14.sp,
                lineHeight = 20.sp
            )
            Spacer(Modifier.height(8.dp))
            LegendaBagian()
            Spacer(Modifier.height(16.dp))
            SuratPreview(SuratBuilder.susun(contoh.data), berwarna = true)
        }
    }
}

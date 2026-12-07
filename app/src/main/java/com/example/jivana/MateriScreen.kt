package com.example.jivana

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun MateriScreen(onKembali: () -> Unit) {
    val cs = MaterialTheme.colorScheme
    Scaffold(topBar = { BilahAtas("Materi", onKembali) }) { padding ->
        LazyColumn(
            modifier = Modifier.padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            item {
                Card(colors = CardDefaults.cardColors(containerColor = cs.secondaryContainer)) {
                    Text(
                        PENGANTAR_MATERI,
                        modifier = Modifier.padding(16.dp),
                        color = cs.onSecondaryContainer,
                        lineHeight = 21.sp
                    )
                }
            }
            itemsIndexed(daftarMateri, key = { _, m -> m.judul }) { i, m ->
                ItemMateri(i + 1, m)
            }
        }
    }
}

@Composable
private fun ItemMateri(nomor: Int, m: Materi) {
    val cs = MaterialTheme.colorScheme
    var terbuka by rememberSaveable { mutableStateOf(false) }

    Card(Modifier.fillMaxWidth()) {
        Column {
            Row(
                Modifier
                    .fillMaxWidth()
                    .clickable { terbuka = !terbuka }
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    Modifier.size(36.dp).background(cs.primary, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text("$nomor", color = cs.onPrimary, fontWeight = FontWeight.Bold)
                }
                Spacer(Modifier.width(12.dp))
                Text(
                    m.judul,
                    modifier = Modifier.weight(1f),
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
                Text(if (terbuka) "▲" else "▼", fontSize = 12.sp)
            }
            if (terbuka) {
                Column(Modifier.padding(start = 16.dp, end = 16.dp, bottom = 16.dp)) {
                    Text(m.fungsi, lineHeight = 21.sp)
                    Spacer(Modifier.height(12.dp))
                    Text("Kaidah penulisan", fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(4.dp))
                    m.kaidah.forEach { k ->
                        Row(Modifier.padding(vertical = 3.dp)) {
                            Text("•  ")
                            Text(k, modifier = Modifier.weight(1f), lineHeight = 20.sp)
                        }
                    }
                    Spacer(Modifier.height(12.dp))
                    Text("Contoh", fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(6.dp))
                    Box(
                        Modifier
                            .fillMaxWidth()
                            .background(Color.White, RoundedCornerShape(8.dp))
                            .border(1.dp, cs.outlineVariant, RoundedCornerShape(8.dp))
                            .padding(12.dp)
                    ) {
                        Text(
                            m.contoh,
                            fontFamily = FontFamily.Serif,
                            color = Color(0xFF212121),
                            lineHeight = 20.sp
                        )
                    }
                }
            }
        }
    }
}

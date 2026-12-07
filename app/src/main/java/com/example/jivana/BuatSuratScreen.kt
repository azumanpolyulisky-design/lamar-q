package com.example.jivana

import android.content.Context
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch

private const val PREFS = "jivana"

private data class Isian(
    val kunci: String,
    val label: String,
    val hint: String = "",
    val baris: Int = 1,
    val wajib: Boolean = true,
    val tipe: KeyboardType = KeyboardType.Text
)

private val judulLangkah = listOf(
    "Data diri",
    "Posisi dan perusahaan",
    "Pendidikan dan keahlian",
    "Pengalaman",
    "Lampiran",
    "Pratinjau"
)

private val isianLangkah: List<List<Isian>> = listOf(
    listOf(
        Isian("nama", "Nama lengkap"),
        Isian("tempatLahir", "Tempat lahir"),
        Isian("tanggalLahir", "Tanggal lahir", "14 Maret 2003"),
        Isian("alamat", "Alamat", baris = 2),
        Isian("telepon", "Nomor telepon", tipe = KeyboardType.Phone),
        Isian("email", "Email", tipe = KeyboardType.Email)
    ),
    listOf(
        Isian("kotaSurat", "Kota tempat surat dibuat", "Pekanbaru"),
        Isian("tanggalSurat", "Tanggal surat"),
        Isian("jabatanTujuan", "Jabatan yang dituju", "Pimpinan / Manajer HRD / Kepala Sekolah"),
        Isian("perusahaan", "Nama perusahaan atau instansi", "PT Riau Maju Sejahtera"),
        Isian("kotaPerusahaan", "Kota perusahaan", "Pekanbaru"),
        Isian("posisi", "Posisi yang dilamar", "Staf Administrasi"),
        Isian("sumber", "Sumber informasi lowongan", "situs lowongan kerja")
    ),
    listOf(
        Isian("pendidikan", "Pendidikan terakhir", "S1 Pendidikan Bahasa dan Sastra Indonesia"),
        Isian(
            "keahlian", "Keahlian (boleh dikosongkan)",
            "mengoperasikan Microsoft Office dan berkomunikasi dengan baik",
            baris = 3, wajib = false
        )
    ),
    listOf(
        Isian(
            "pengalaman", "Pengalaman (boleh dikosongkan)",
            "Praktik mengajar selama tiga bulan\nGuru les privat selama dua tahun",
            baris = 6, wajib = false
        )
    ),
    emptyList(),
    emptyList()
)

// Kunci yang disimpan sebagai draf (tanggal surat selalu diisi tanggal hari ini).
private val kunciDraf = isianLangkah.flatten().map { it.kunci }.filter { it != "tanggalSurat" }

private val opsiLampiran = listOf(
    "Daftar riwayat hidup",
    "Fotokopi ijazah dan transkrip nilai",
    "Fotokopi KTP",
    "Pas foto berwarna ukuran 3 x 4",
    "Fotokopi sertifikat pendukung",
    "Surat keterangan catatan kepolisian (SKCK)"
)

private val lampiranAwal = opsiLampiran.take(4)

@Composable
fun BuatSuratScreen(onKembali: () -> Unit) {
    val konteks = LocalContext.current
    val prefs = remember { konteks.getSharedPreferences(PREFS, Context.MODE_PRIVATE) }

    val f = remember {
        mutableStateMapOf<String, String>().apply {
            put("jabatanTujuan", "Pimpinan")
            put("sumber", "situs lowongan kerja")
            put("tanggalSurat", SuratBuilder.tanggalHariIni())
            kunciDraf.forEach { k ->
                prefs.getString("draf_$k", null)?.let { put(k, it) }
            }
        }
    }
    val lampiran = remember {
        mutableStateListOf<String>().apply {
            val tersimpan = prefs.getStringSet("draf_lampiran", null)
            addAll(
                if (tersimpan != null) opsiLampiran.filter { it in tersimpan } else lampiranAwal
            )
        }
    }

    var langkah by rememberSaveable { mutableStateOf(0) }
    var coba by remember { mutableStateOf(false) }
    var mengekspor by remember { mutableStateOf(false) }
    val gulir = rememberScrollState()
    val snackbar = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    fun simpanDraf() {
        val e = prefs.edit()
        kunciDraf.forEach { k -> e.putString("draf_$k", f[k].orEmpty()) }
        e.putStringSet("draf_lampiran", lampiran.toSet())
        e.apply()
    }

    fun bangunData() = SuratData(
        nama = f["nama"].orEmpty(),
        tempatLahir = f["tempatLahir"].orEmpty(),
        tanggalLahir = f["tanggalLahir"].orEmpty(),
        alamat = f["alamat"].orEmpty(),
        telepon = f["telepon"].orEmpty(),
        email = f["email"].orEmpty(),
        jabatanTujuan = f["jabatanTujuan"].orEmpty(),
        perusahaan = f["perusahaan"].orEmpty(),
        kotaPerusahaan = f["kotaPerusahaan"].orEmpty(),
        posisi = f["posisi"].orEmpty(),
        sumber = f["sumber"].orEmpty(),
        kotaSurat = f["kotaSurat"].orEmpty(),
        tanggalSurat = f["tanggalSurat"].orEmpty(),
        pendidikan = f["pendidikan"].orEmpty(),
        keahlian = f["keahlian"].orEmpty(),
        pengalaman = f["pengalaman"].orEmpty(),
        lampiran = opsiLampiran.filter { it in lampiran }
    )

    DisposableEffect(Unit) {
        onDispose { simpanDraf() }
    }
    LaunchedEffect(langkah) { gulir.scrollTo(0) }
    BackHandler(enabled = langkah > 0) { langkah-- }

    val peluncur = rememberLauncherForActivityResult(
        ActivityResultContracts.CreateDocument("application/pdf")
    ) { uri ->
        if (uri != null) {
            mengekspor = true
            val hasil = runCatching {
                PdfService.tulis(konteks, uri, SuratBuilder.susun(bangunData()))
            }
            mengekspor = false
            scope.launch {
                snackbar.showSnackbar(
                    if (hasil.isSuccess) "PDF berhasil disimpan"
                    else "Gagal menyimpan PDF: ${hasil.exceptionOrNull()?.message}"
                )
            }
        }
    }

    fun lanjut() {
        val kosong = isianLangkah[langkah].any { it.wajib && f[it.kunci].isNullOrBlank() }
        if (kosong) {
            coba = true
        } else {
            simpanDraf()
            coba = false
            langkah++
        }
    }

    val terakhir = langkah == judulLangkah.size - 1

    Scaffold(
        modifier = Modifier.imePadding(),
        topBar = { BilahAtas("Buat Surat", onKembali) },
        snackbarHost = { SnackbarHost(snackbar) },
        bottomBar = {
            Surface(tonalElevation = 3.dp) {
                Row(
                    Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding()
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    if (langkah > 0) {
                        OutlinedButton(
                            onClick = { langkah-- },
                            modifier = Modifier.weight(1f)
                        ) { Text(if (terakhir) "Ubah" else "Kembali") }
                    }
                    if (terakhir) {
                        Button(
                            onClick = {
                                val nama = f["nama"].orEmpty().trim()
                                    .replace(Regex("[^A-Za-z0-9]+"), "_")
                                    .ifEmpty { "Pelamar" }
                                peluncur.launch("Surat_Lamaran_$nama.pdf")
                            },
                            enabled = !mengekspor,
                            modifier = Modifier.weight(1f)
                        ) { Text(if (mengekspor) "Memproses..." else "Simpan PDF") }
                    } else {
                        Button(
                            onClick = { lanjut() },
                            modifier = Modifier.weight(1f)
                        ) { Text("Lanjut") }
                    }
                }
            }
        }
    ) { padding ->
        Column(Modifier.padding(padding).fillMaxSize()) {
            LinearProgressIndicator(
                progress = { (langkah + 1f) / judulLangkah.size },
                modifier = Modifier.fillMaxWidth()
            )
            Text(
                "Langkah ${langkah + 1} dari ${judulLangkah.size}: ${judulLangkah[langkah]}",
                modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 14.dp),
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
            Column(
                Modifier
                    .weight(1f)
                    .verticalScroll(gulir)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                when (langkah) {
                    3 -> Text("Tulis satu pengalaman per baris. Kosongkan jika belum punya pengalaman kerja.")
                    4 -> Text("Pilih berkas yang akan dilampirkan.")
                    else -> Unit
                }

                isianLangkah[langkah].forEach { isian ->
                    val nilai = f[isian.kunci].orEmpty()
                    KolomIsian(
                        isian = isian,
                        nilai = nilai,
                        salah = coba && isian.wajib && nilai.isBlank(),
                        onUbah = { f[isian.kunci] = it }
                    )
                }

                if (langkah == 4) {
                    opsiLampiran.forEach { o ->
                        Row(
                            Modifier
                                .fillMaxWidth()
                                .clickable {
                                    if (o in lampiran) lampiran.remove(o) else lampiran.add(o)
                                },
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Checkbox(
                                checked = o in lampiran,
                                onCheckedChange = {
                                    if (it) lampiran.add(o) else lampiran.remove(o)
                                }
                            )
                            Text(o)
                        }
                    }
                }

                if (terakhir) {
                    SuratPreview(SuratBuilder.susun(bangunData()))
                    Spacer(Modifier.height(4.dp))
                }
            }
        }
    }
}

@Composable
private fun KolomIsian(
    isian: Isian,
    nilai: String,
    salah: Boolean,
    onUbah: (String) -> Unit
) {
    OutlinedTextField(
        value = nilai,
        onValueChange = onUbah,
        modifier = Modifier.fillMaxWidth(),
        label = { Text(isian.label) },
        placeholder = if (isian.hint.isNotEmpty()) ({ Text(isian.hint) }) else null,
        singleLine = isian.baris == 1,
        minLines = isian.baris,
        maxLines = if (isian.baris == 1) 1 else isian.baris + 3,
        isError = salah,
        supportingText = if (salah) ({ Text("Wajib diisi") }) else null,
        keyboardOptions = KeyboardOptions(
            keyboardType = isian.tipe,
            capitalization = if (isian.tipe == KeyboardType.Email) KeyboardCapitalization.None
            else KeyboardCapitalization.Sentences
        )
    )
}

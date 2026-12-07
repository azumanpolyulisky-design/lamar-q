package com.example.jivana

import java.util.Calendar

enum class Rata { Kiri, Kanan }

data class SuratBagian(
    val label: String,
    val teks: String,
    val rata: Rata = Rata.Kiri,
    val rapat: Boolean = false // jarak kecil dengan bagian sesudahnya
)

data class SuratData(
    val nama: String = "",
    val tempatLahir: String = "",
    val tanggalLahir: String = "",
    val alamat: String = "",
    val telepon: String = "",
    val email: String = "",
    val jabatanTujuan: String = "Pimpinan",
    val perusahaan: String = "",
    val kotaPerusahaan: String = "",
    val posisi: String = "",
    val sumber: String = "situs lowongan kerja",
    val kotaSurat: String = "",
    val tanggalSurat: String = "",
    val pendidikan: String = "",
    val keahlian: String = "",
    val pengalaman: String = "", // satu pengalaman per baris
    val lampiran: List<String> = emptyList()
)

object SuratBuilder {
    const val L_TANGGAL = "Tempat dan tanggal"
    const val L_LAMPIRAN = "Lampiran"
    const val L_PERIHAL = "Perihal"
    const val L_ALAMAT = "Alamat tujuan"
    const val L_SALAM_PEMBUKA = "Salam pembuka"
    const val L_ISI = "Isi surat"
    const val L_PENUTUP = "Penutup"
    const val L_TANDA_TANGAN = "Salam penutup dan tanda tangan"

    private val bulan = listOf(
        "Januari", "Februari", "Maret", "April", "Mei", "Juni", "Juli",
        "Agustus", "September", "Oktober", "November", "Desember"
    )

    fun tanggalHariIni(): String {
        val c = Calendar.getInstance()
        return "${c.get(Calendar.DAY_OF_MONTH)} ${bulan[c.get(Calendar.MONTH)]} ${c.get(Calendar.YEAR)}"
    }

    private fun ada(s: String, cadangan: String): String = s.trim().ifEmpty { cadangan }

    private fun nomori(baris: List<String>): String =
        baris.mapIndexed { i, s -> "${i + 1}. $s" }.joinToString("\n")

    fun susun(d: SuratData): List<SuratBagian> {
        val nama = ada(d.nama, "[Nama lengkap]")
        val perusahaan = ada(d.perusahaan, "[Nama perusahaan]")
        val posisi = ada(d.posisi, "[Posisi]")
        val kotaTujuan = ada(d.kotaPerusahaan, "[Kota]")

        val tempatTanggal = "${ada(d.kotaSurat, "[Kota]")}, ${ada(d.tanggalSurat, "[Tanggal]")}"
        val lampiranBaris =
            if (d.lampiran.isEmpty()) "Lampiran : -" else "Lampiran : ${d.lampiran.size} berkas"
        val alamat = "Yth. ${ada(d.jabatanTujuan, "Pimpinan")} $perusahaan\ndi $kotaTujuan"

        val dataDiri = listOf(
            "Nama: $nama",
            "Tempat, tanggal lahir: ${ada(d.tempatLahir, "[Tempat]")}, ${ada(d.tanggalLahir, "[Tanggal lahir]")}",
            "Pendidikan terakhir: ${ada(d.pendidikan, "[Pendidikan]")}",
            "Alamat: ${ada(d.alamat, "[Alamat]")}",
            "Nomor telepon: ${ada(d.telepon, "[Nomor telepon]")}",
            "Email: ${ada(d.email, "[Email]")}"
        ).joinToString("\n")

        val p1 = "Berdasarkan informasi yang saya peroleh dari ${ada(d.sumber, "situs lowongan kerja")}, " +
            "$perusahaan membuka lowongan pekerjaan untuk posisi $posisi. " +
            "Sehubungan dengan hal tersebut, saya bermaksud mengajukan lamaran. " +
            "Adapun data diri saya sebagai berikut:\n$dataDiri"

        val pengalaman = d.pengalaman.split("\n").map { it.trim() }.filter { it.isNotEmpty() }
        var p2 = if (pengalaman.isEmpty()) {
            "Saya baru menyelesaikan pendidikan dan belum memiliki pengalaman kerja formal. " +
                "Namun, saya siap belajar dan bekerja dengan penuh tanggung jawab."
        } else {
            "Adapun pengalaman yang saya miliki adalah sebagai berikut:\n${nomori(pengalaman)}"
        }
        if (d.keahlian.trim().isNotEmpty()) {
            p2 += "\n\nSaya juga memiliki keahlian dalam ${d.keahlian.trim()}."
        }

        val paragraf = mutableListOf(p1, p2)
        if (d.lampiran.isNotEmpty()) {
            paragraf.add("Sebagai bahan pertimbangan, bersama surat ini saya lampirkan:\n${nomori(d.lampiran)}")
        }

        val penutup = "Demikian surat lamaran ini saya buat dengan sebenar-benarnya. " +
            "Besar harapan saya untuk dapat mengikuti seleksi selanjutnya. " +
            "Atas perhatian dan kesempatan yang Bapak/Ibu berikan, saya ucapkan terima kasih."

        return listOf(
            SuratBagian(L_TANGGAL, tempatTanggal, Rata.Kanan),
            SuratBagian(L_LAMPIRAN, lampiranBaris, rapat = true),
            SuratBagian(L_PERIHAL, "Perihal : Lamaran Pekerjaan"),
            SuratBagian(L_ALAMAT, alamat),
            SuratBagian(L_SALAM_PEMBUKA, "Dengan hormat,"),
            SuratBagian(L_ISI, paragraf.joinToString("\n\n")),
            SuratBagian(L_PENUTUP, penutup),
            SuratBagian(L_TANDA_TANGAN, "Hormat saya,\n\n\n\n$nama", Rata.Kanan)
        )
    }
}

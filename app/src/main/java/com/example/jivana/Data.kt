package com.example.jivana

data class Materi(
    val judul: String,
    val fungsi: String,
    val kaidah: List<String>,
    val contoh: String
)

data class Soal(
    val tanya: String,
    val pilihan: List<String>,
    val benar: Int,
    val bahas: String
)

data class ContohSurat(val judul: String, val data: SuratData)

const val PENGANTAR_MATERI =
    "Surat lamaran kerja adalah surat resmi yang ditulis untuk melamar pekerjaan. " +
        "Urutan bagiannya tetap, dan penulisannya mengikuti Ejaan yang Disempurnakan (EYD) " +
        "serta bahasa baku. Ketuk setiap bagian di bawah ini untuk melihat fungsi, kaidah, dan contohnya."

val daftarMateri = listOf(
    Materi(
        "Tempat dan Tanggal",
        "Menunjukkan tempat dan waktu surat dibuat. Letaknya di kanan atas surat.",
        listOf(
            "Nama kota diikuti tanda koma, lalu tanggal.",
            "Nama kota dan nama bulan diawali huruf kapital. Bulan ditulis lengkap, tidak disingkat.",
            "Tidak diakhiri tanda titik."
        ),
        "Pekanbaru, 12 Desember 2026"
    ),
    Materi(
        "Lampiran",
        "Menyatakan jumlah berkas yang disertakan bersama surat lamaran.",
        listOf(
            "Kata Lampiran diawali huruf kapital dan diikuti tanda titik dua.",
            "Jumlah ditulis dengan angka, diikuti kata satuan seperti berkas atau lembar.",
            "Tidak diakhiri tanda titik."
        ),
        "Lampiran : 5 berkas"
    ),
    Materi(
        "Perihal",
        "Menyatakan inti surat dalam satu frasa yang singkat.",
        listOf(
            "Huruf awal setiap kata penting ditulis kapital.",
            "Tidak digarisbawahi dan tidak diakhiri tanda titik.",
            "Singkat, jelas, dan sesuai dengan isi surat."
        ),
        "Perihal : Lamaran Pekerjaan"
    ),
    Materi(
        "Alamat Tujuan",
        "Menyebutkan pihak yang dituju oleh surat.",
        listOf(
            "Diawali singkatan Yth. (Yang terhormat), tanpa kata Kepada di depannya.",
            "Singkatan Yth. diakhiri titik. Nama jabatan dan nama perusahaan diawali huruf kapital.",
            "Kata depan di ditulis terpisah dari nama kota (di Pekanbaru).",
            "Baris alamat tidak diakhiri tanda titik atau koma."
        ),
        "Yth. Pimpinan PT Riau Maju Sejahtera\ndi Pekanbaru"
    ),
    Materi(
        "Salam Pembuka",
        "Sapaan awal kepada pembaca surat.",
        listOf(
            "Hanya huruf pertama yang kapital: Dengan hormat.",
            "Diakhiri tanda koma, bukan titik.",
            "Ditulis rata kiri dan tidak digarisbawahi."
        ),
        "Dengan hormat,"
    ),
    Materi(
        "Isi Surat",
        "Memuat sumber informasi lowongan dan maksud melamar, data diri, pendidikan, pengalaman, keahlian, serta daftar lampiran.",
        listOf(
            "Gunakan bahasa baku: saya (bukan gue/aku), tidak (bukan nggak), yang (bukan yg), dengan (bukan dgn), sebagai (bukan sbg).",
            "Awalan di- ditulis serangkai dengan kata kerja (dibuat, diterima). Kata depan di ditulis terpisah dari kata tempat (di Pekanbaru).",
            "Kata ganti Bapak/Ibu diawali huruf kapital karena menyapa pembaca.",
            "Setiap kalimat diawali huruf kapital dan diakhiri titik. Rincian diawali tanda titik dua.",
            "Gunakan kalimat singkat dan sopan. Satu paragraf memuat satu gagasan."
        ),
        "Berdasarkan informasi yang saya peroleh dari situs lowongan kerja, PT Riau Maju Sejahtera membuka lowongan pekerjaan untuk posisi Staf Administrasi. Sehubungan dengan hal tersebut, saya bermaksud mengajukan lamaran."
    ),
    Materi(
        "Penutup",
        "Menegaskan harapan dan menyampaikan ucapan terima kasih.",
        listOf(
            "Diawali kata Demikian.",
            "Terima kasih ditulis terpisah, bukan terimakasih.",
            "Pernyataan harapan ditulis dengan sopan dan tidak memaksa."
        ),
        "Demikian surat lamaran ini saya buat dengan sebenar-benarnya. Atas perhatian dan kesempatan yang Bapak/Ibu berikan, saya ucapkan terima kasih."
    ),
    Materi(
        "Salam Penutup dan Tanda Tangan",
        "Mengakhiri surat dan mengesahkannya dengan tanda tangan serta nama pelamar.",
        listOf(
            "Hormat saya diakhiri tanda koma.",
            "Sisakan ruang kosong untuk tanda tangan.",
            "Nama ditulis lengkap di bawah tanda tangan dan tidak diakhiri titik."
        ),
        "Hormat saya,\n\n\n\nNama Lengkap"
    )
)

val bankSoal = listOf(
    Soal(
        "Urutan bagian surat lamaran yang benar adalah ...",
        listOf(
            "Tempat dan tanggal, lampiran, perihal, alamat tujuan, salam pembuka, isi, penutup, tanda tangan",
            "Alamat tujuan, tempat dan tanggal, perihal, lampiran, salam pembuka, isi, penutup, tanda tangan",
            "Salam pembuka, perihal, lampiran, tempat dan tanggal, alamat tujuan, isi, penutup, tanda tangan",
            "Tempat dan tanggal, perihal, alamat tujuan, isi, salam pembuka, lampiran, penutup, tanda tangan"
        ),
        0,
        "Surat lamaran dibuka dengan tempat dan tanggal, lalu lampiran, perihal, dan alamat tujuan. Setelah itu salam pembuka, isi, penutup, dan tanda tangan."
    ),
    Soal(
        "Penulisan tempat dan tanggal yang benar adalah ...",
        listOf("Pekanbaru 5 Mei 2026", "Pekanbaru, 5 Mei 2026", "Pekanbaru, 5 mei 2026", "Pekanbaru, 5 Mei 2026."),
        1,
        "Nama kota diikuti koma, nama bulan diawali huruf kapital, dan tidak diakhiri titik."
    ),
    Soal(
        "Penulisan perihal yang benar adalah ...",
        listOf(
            "Perihal : Lamaran Pekerjaan",
            "perihal : Lamaran Pekerjaan.",
            "Perihal : LAMARAN PEKERJAAN.",
            "Perihal : lamaran pekerjaan,"
        ),
        0,
        "Perihal diawali huruf kapital, setiap kata penting berhuruf awal kapital, dan tidak diakhiri tanda baca."
    ),
    Soal(
        "Singkatan Yth. pada alamat tujuan surat berarti ...",
        listOf("Yang terhormat", "Yang tertulis", "Yth. hormat", "Yang terhitung"),
        0,
        "Yth. adalah singkatan dari Yang terhormat dan ditulis dengan titik di akhir singkatan."
    ),
    Soal(
        "Penulisan alamat tujuan yang benar adalah ...",
        listOf(
            "Kepada Yth. Pimpinan PT Maju Jaya di Pekanbaru",
            "Yth. Pimpinan PT Maju Jaya di Pekanbaru",
            "Yth Pimpinan PT Maju Jaya diPekanbaru",
            "yth. pimpinan PT Maju Jaya di Pekanbaru."
        ),
        1,
        "Yth. tidak didahului kata Kepada, jabatan diawali huruf kapital, kata depan di ditulis terpisah, dan alamat tidak diakhiri titik."
    ),
    Soal(
        "Salam pembuka yang tepat untuk surat lamaran adalah ...",
        listOf("Dengan hormat,", "Dengan Hormat.", "dengan hormat", "Halo, Pak!"),
        0,
        "Salam pembuka resmi hanya mengkapitalkan huruf pertama dan diakhiri tanda koma."
    ),
    Soal(
        "Kalimat yang menggunakan bahasa baku adalah ...",
        listOf(
            "Saya mengajukan lamaran sebagai staf administrasi di perusahaan Bapak/Ibu.",
            "Saya ngajuin lamaran sbg staf administrasi di perusahaan Bapak/Ibu.",
            "Gue mau ngelamar jadi staf administrasi di perusahaan Bapak/Ibu.",
            "Aku mengajukan lamaran sbg staf administrasi yg ada di perusahaan Bapak/Ibu."
        ),
        0,
        "Surat resmi memakai kata ganti saya, kata baku mengajukan, dan tidak memakai singkatan tidak baku seperti sbg dan yg."
    ),
    Soal(
        "Penulisan di yang benar terdapat pada kalimat ...",
        listOf(
            "Surat ini dibuat di Pekanbaru.",
            "Surat ini di buat di Pekanbaru.",
            "Surat ini dibuat diPekanbaru.",
            "Surat ini di buat diPekanbaru."
        ),
        0,
        "Di- sebagai awalan ditulis serangkai (dibuat), sedangkan di sebagai kata depan ditulis terpisah (di Pekanbaru)."
    ),
    Soal(
        "Kalimat penutup yang penulisannya benar adalah ...",
        listOf(
            "Atas perhatian Bapak/Ibu, saya ucapkan terimakasih.",
            "Atas perhatian Bapak/Ibu, saya ucapkan terima kasih.",
            "Atas perhatian Bapak/Ibu, saya ucapkan Terima Kasih.",
            "Atas perhatian Bapak/Ibu, saya ucapkan terima-kasih."
        ),
        1,
        "Terima kasih terdiri atas dua kata yang ditulis terpisah, dan tidak dikapitalkan di tengah kalimat."
    ),
    Soal(
        "Salam penutup yang tepat sebelum tanda tangan adalah ...",
        listOf("Hormat saya,", "Hormat Saya.", "hormat saya", "Salam hormat saya;"),
        0,
        "Hormat saya diawali huruf kapital hanya pada kata pertama dan diakhiri tanda koma."
    )
)

val daftarContoh = listOf(
    ContohSurat(
        "Staf Administrasi",
        SuratData(
            nama = "Siti Rahma Aulia",
            tempatLahir = "Pekanbaru",
            tanggalLahir = "14 Maret 2003",
            alamat = "Jalan Kuantan Raya Nomor 25, Pekanbaru",
            telepon = "0812-3456-7890",
            email = "siti.rahma@example.com",
            jabatanTujuan = "Manajer HRD",
            perusahaan = "PT Riau Maju Sejahtera",
            kotaPerusahaan = "Pekanbaru",
            posisi = "Staf Administrasi",
            sumber = "situs lowongan kerja",
            kotaSurat = "Pekanbaru",
            tanggalSurat = "12 Desember 2026",
            pendidikan = "S1 Manajemen",
            keahlian = "mengoperasikan Microsoft Office, mengarsipkan dokumen, dan berkomunikasi dengan baik",
            lampiran = listOf(
                "Daftar riwayat hidup",
                "Fotokopi ijazah dan transkrip nilai",
                "Fotokopi KTP",
                "Pas foto berwarna ukuran 3 x 4"
            )
        )
    ),
    ContohSurat(
        "Guru Bahasa Indonesia",
        SuratData(
            nama = "Ahmad Fauzan",
            tempatLahir = "Bangkinang",
            tanggalLahir = "2 Agustus 2002",
            alamat = "Jalan Merdeka Nomor 8, Bangkinang",
            telepon = "0813-1111-2222",
            email = "ahmad.fauzan@example.com",
            jabatanTujuan = "Kepala Sekolah",
            perusahaan = "SMA Cendekia Mandiri",
            kotaPerusahaan = "Pekanbaru",
            posisi = "Guru Bahasa Indonesia",
            sumber = "media sosial sekolah",
            kotaSurat = "Bangkinang",
            tanggalSurat = "12 Desember 2026",
            pendidikan = "S1 Pendidikan Bahasa dan Sastra Indonesia",
            pengalaman = "Praktik mengajar selama tiga bulan di sekolah menengah atas\nGuru les privat Bahasa Indonesia selama dua tahun",
            keahlian = "menyusun media pembelajaran dan mengelola kelas",
            lampiran = listOf(
                "Daftar riwayat hidup",
                "Fotokopi ijazah dan transkrip nilai",
                "Fotokopi sertifikat pendukung",
                "Pas foto berwarna ukuran 3 x 4"
            )
        )
    ),
    ContohSurat(
        "Kasir",
        SuratData(
            nama = "Dewi Lestari",
            tempatLahir = "Siak",
            tanggalLahir = "21 Januari 2005",
            alamat = "Jalan Melati Nomor 3, Pekanbaru",
            telepon = "0821-9999-8888",
            email = "dewi.lestari@example.com",
            jabatanTujuan = "Pimpinan",
            perusahaan = "Toko Sumber Rezeki",
            kotaPerusahaan = "Pekanbaru",
            posisi = "Kasir",
            sumber = "iklan di depan toko",
            kotaSurat = "Pekanbaru",
            tanggalSurat = "12 Desember 2026",
            pendidikan = "SMK Jurusan Akuntansi dan Keuangan Lembaga",
            pengalaman = "Kasir paruh waktu di toko kelontong keluarga selama satu tahun",
            keahlian = "menghitung dengan teliti dan melayani pelanggan dengan ramah",
            lampiran = listOf(
                "Daftar riwayat hidup",
                "Fotokopi ijazah",
                "Fotokopi KTP",
                "Surat keterangan catatan kepolisian (SKCK)"
            )
        )
    )
)

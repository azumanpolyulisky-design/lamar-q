package com.example.jivana

import android.content.Context
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Typeface
import android.graphics.pdf.PdfDocument
import android.net.Uri
import android.text.Layout
import android.text.StaticLayout
import android.text.TextPaint

/** Membuat PDF A4 dari bagian-bagian surat memakai PdfDocument bawaan Android. */
object PdfService {
    private const val LEBAR = 595
    private const val TINGGI = 842
    private const val MARGIN_KIRI = 70f
    private const val MARGIN_KANAN = 70f
    private const val MARGIN_ATAS = 60f
    private const val MARGIN_BAWAH = 60f

    fun tulis(context: Context, uri: Uri, bagian: List<SuratBagian>) {
        val doc = PdfDocument()
        try {
            susunHalaman(doc, bagian)
            val out = context.contentResolver.openOutputStream(uri)
                ?: throw IllegalStateException("Tidak bisa membuka berkas tujuan")
            out.use { doc.writeTo(it) }
        } finally {
            doc.close()
        }
    }

    private fun susunHalaman(doc: PdfDocument, bagian: List<SuratBagian>) {
        val cat = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.BLACK
            textSize = 12f
            typeface = Typeface.create("serif", Typeface.NORMAL)
        }
        val lebarIsi = (LEBAR - MARGIN_KIRI - MARGIN_KANAN).toInt()
        val batas = TINGGI - MARGIN_BAWAH

        var nomor = 1
        var halaman = doc.startPage(PdfDocument.PageInfo.Builder(LEBAR, TINGGI, nomor).create())
        var kanvas = halaman.canvas
        var y = MARGIN_ATAS

        for (b in bagian) {
            val teks = b.teks
            val layout = StaticLayout.Builder.obtain(teks, 0, teks.length, cat, lebarIsi)
                .setAlignment(Layout.Alignment.ALIGN_NORMAL)
                .setLineSpacing(3f, 1f)
                .build()

            var lebarBlok = 0f
            for (i in 0 until layout.lineCount) {
                lebarBlok = maxOf(lebarBlok, layout.getLineWidth(i))
            }
            val x = if (b.rata == Rata.Kanan) MARGIN_KIRI + lebarIsi - lebarBlok else MARGIN_KIRI

            for (i in 0 until layout.lineCount) {
                val garisAtas = layout.getLineTop(i)
                val tinggi = (layout.getLineBottom(i) - garisAtas).toFloat()
                if (y + tinggi > batas) {
                    doc.finishPage(halaman)
                    nomor++
                    halaman = doc.startPage(PdfDocument.PageInfo.Builder(LEBAR, TINGGI, nomor).create())
                    kanvas = halaman.canvas
                    y = MARGIN_ATAS
                }
                val garisDasar = y + (layout.getLineBaseline(i) - garisAtas)
                val awal = layout.getLineStart(i)
                var akhir = layout.getLineEnd(i)
                if (akhir > awal && teks[akhir - 1] == '\n') akhir--
                kanvas.drawText(teks, awal, akhir, x, garisDasar, cat)
                y += tinggi
            }
            y += if (b.rapat) 2f else 14f
        }
        doc.finishPage(halaman)
    }
}

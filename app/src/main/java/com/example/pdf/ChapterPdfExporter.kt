package com.example.pdf

import android.content.Context
import android.content.Intent
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.RectF
import android.graphics.Typeface
import android.graphics.pdf.PdfDocument
import android.net.Uri
import android.text.Layout
import android.text.StaticLayout
import android.text.TextPaint
import androidx.compose.ui.graphics.toArgb
import androidx.core.content.FileProvider
import com.example.data.ChapterNote
import com.example.data.StudyLanguage
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream

object ChapterPdfExporter {

    private const val PAGE_WIDTH = 595
    private const val PAGE_HEIGHT = 842
    private const val MARGIN_X = 36f
    private const val CONTENT_WIDTH = (PAGE_WIDTH - MARGIN_X * 2).toInt()
    private const val BOTTOM_LIMIT = PAGE_HEIGHT - 54f

    suspend fun generateChapterPdfFile(
        context: Context,
        chapter: ChapterNote,
        language: StudyLanguage = StudyLanguage.HINGLISH
    ): File =
        withContext(Dispatchers.IO) {
            val outDir = File(context.cacheDir, "pdfs").apply { mkdirs() }
            val safeName = chapter.title.lowercase()
                .replace(Regex("[^a-z0-9]+"), "_")
                .trim('_')
            val outFile = File(outDir, "class9_${chapter.subjectId.shortCode.lowercase()}_${safeName}.pdf")

            val doc = PdfDocument()
            val accentArgb = chapter.subjectId.accentColor.toArgb()

            var pageNumber = 1
            var pageInfo = PdfDocument.PageInfo.Builder(PAGE_WIDTH, PAGE_HEIGHT, pageNumber).create()
            var page = doc.startPage(pageInfo)
            var canvas = page.canvas
            var y = 36f

            val bgPaint = Paint().apply { style = Paint.Style.FILL }
            val borderPaint = Paint().apply {
                style = Paint.Style.STROKE
                strokeWidth = 1f
                color = Color.parseColor("#DDD5C8")
            }

            fun drawFooter(c: Canvas, num: Int) {
                val footerPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
                    color = Color.parseColor("#6B7280")
                    textSize = 9.5f
                }
                c.drawLine(MARGIN_X, PAGE_HEIGHT - 36f, PAGE_WIDTH - MARGIN_X, PAGE_HEIGHT - 36f, borderPaint)
                c.drawText("Class 9 Guru • ${chapter.subjectId.title} • ${chapter.importance.label}", MARGIN_X, PAGE_HEIGHT - 20f, footerPaint)
                val pageTxt = "Page $num"
                val w = footerPaint.measureText(pageTxt)
                c.drawText(pageTxt, PAGE_WIDTH - MARGIN_X - w, PAGE_HEIGHT - 20f, footerPaint)
            }

            fun startNextPage() {
                drawFooter(canvas, pageNumber)
                doc.finishPage(page)
                pageNumber++
                pageInfo = PdfDocument.PageInfo.Builder(PAGE_WIDTH, PAGE_HEIGHT, pageNumber).create()
                page = doc.startPage(pageInfo)
                canvas = page.canvas
                y = 40f
                val miniPaint = Paint().apply { color = accentArgb }
                canvas.drawRect(0f, 0f, PAGE_WIDTH.toFloat(), 6f, miniPaint)
            }

            fun ensureSpace(needed: Float) {
                if (y + needed > BOTTOM_LIMIT) startNextPage()
            }

            fun drawWrapped(
                text: String,
                x: Float,
                width: Int,
                size: Float,
                color: Int,
                bold: Boolean = false,
                mono: Boolean = false
            ): Float {
                val tp = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
                    this.color = color
                    textSize = size
                    typeface = when {
                        mono && bold -> Typeface.create(Typeface.MONOSPACE, Typeface.BOLD)
                        mono -> Typeface.MONOSPACE
                        bold -> Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
                        else -> Typeface.DEFAULT
                    }
                }
                val layout = StaticLayout.Builder.obtain(text, 0, text.length, tp, width.coerceAtLeast(50))
                    .setAlignment(Layout.Alignment.ALIGN_NORMAL)
                    .setLineSpacing(2.5f, 1.15f)
                    .build()
                ensureSpace(layout.height.toFloat() + 6f)
                canvas.save()
                canvas.translate(x, y)
                layout.draw(canvas)
                canvas.restore()
                val h = layout.height.toFloat()
                y += h
                return h
            }

            // Header Banner
            bgPaint.color = accentArgb
            canvas.drawRoundRect(RectF(MARGIN_X, y, PAGE_WIDTH - MARGIN_X, y + 92f), 12f, 12f, bgPaint)
            val tagPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
                color = Color.argb(225, 255, 255, 255)
                textSize = 10.5f
                typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
            }
            canvas.drawText(
                "CLASS 9TH  •  ${chapter.subjectId.title.uppercase()}  •  CHAPTER ${chapter.chapterNumber}",
                MARGIN_X + 18f,
                y + 26f,
                tagPaint
            )
            val titlePaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
                color = Color.WHITE
                textSize = 20f
                typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
            }
            val titleLayout = StaticLayout.Builder.obtain(
                chapter.title, 0, chapter.title.length, titlePaint, CONTENT_WIDTH - 36
            ).setMaxLines(2).build()
            canvas.save()
            canvas.translate(MARGIN_X + 18f, y + 34f)
            titleLayout.draw(canvas)
            canvas.restore()
            val subPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
                color = Color.argb(220, 255, 255, 255)
                textSize = 11f
            }
            canvas.drawText(chapter.subtitle, MARGIN_X + 18f, y + 79f, subPaint)
            y += 108f

            // Quick Summary Box
            val summaryTextPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
                color = Color.parseColor("#1F2937")
                textSize = 11f
            }
            val summaryText = when (language) {
                StudyLanguage.HINGLISH -> chapter.quickSummary
                StudyLanguage.HINDI -> chapter.hindiSummary.ifBlank { chapter.quickSummary }
                StudyLanguage.ENGLISH -> chapter.englishSummary.ifBlank { chapter.quickSummary }
            }
            val summaryHeader = when (language) {
                StudyLanguage.HINGLISH -> "EK NAZAR MEIN (QUICK SUMMARY)"
                StudyLanguage.HINDI -> "एक नज़र में (हिंदी सारांश)"
                StudyLanguage.ENGLISH -> "QUICK SUMMARY (ENGLISH)"
            }
            val sumLayout = StaticLayout.Builder.obtain(
                summaryText, 0, summaryText.length, summaryTextPaint, CONTENT_WIDTH - 28
            ).setLineSpacing(2f, 1.18f).build()
            val boxH = sumLayout.height + 34f
            bgPaint.color = Color.parseColor("#FAF7F2")
            canvas.drawRoundRect(RectF(MARGIN_X, y, PAGE_WIDTH - MARGIN_X, y + boxH), 8f, 8f, bgPaint)
            canvas.drawRoundRect(RectF(MARGIN_X, y, PAGE_WIDTH - MARGIN_X, y + boxH), 8f, 8f, borderPaint)
            val headPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
                color = accentArgb
                textSize = 10f
                typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
            }
            canvas.drawText(summaryHeader, MARGIN_X + 14f, y + 18f, headPaint)
            canvas.save()
            canvas.translate(MARGIN_X + 14f, y + 25f)
            sumLayout.draw(canvas)
            canvas.restore()
            y += boxH + 16f

            // Sections
            chapter.sections.forEach { section ->
                ensureSpace(64f)
                drawWrapped(section.heading, MARGIN_X, CONTENT_WIDTH, 13f, accentArgb, bold = true)
                y += 6f
                if (section.isFormulaBox) {
                    val joined = section.points.joinToString("\n") { "• $it" }
                    val tp = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
                        color = Color.parseColor("#1E1B4B")
                        textSize = 10.5f
                        typeface = Typeface.MONOSPACE
                    }
                    val layout = StaticLayout.Builder.obtain(joined, 0, joined.length, tp, CONTENT_WIDTH - 28)
                        .setLineSpacing(3f, 1.22f).build()
                    val fh = layout.height + 20f
                    ensureSpace(fh + 10f)
                    bgPaint.color = Color.parseColor("#EEF2FF")
                    canvas.drawRoundRect(RectF(MARGIN_X, y, PAGE_WIDTH - MARGIN_X, y + fh), 8f, 8f, bgPaint)
                    canvas.save()
                    canvas.translate(MARGIN_X + 14f, y + 10f)
                    layout.draw(canvas)
                    canvas.restore()
                    y += fh + 14f
                } else {
                    section.points.forEach { pt ->
                        drawWrapped("•  $pt", MARGIN_X + 8f, CONTENT_WIDTH - 12, 11f, Color.parseColor("#1F2937"))
                        y += 4f
                    }
                    y += 10f
                }
            }

            // Key Formulas / Terms
            if (chapter.keyFormulasOrTerms.isNotEmpty()) {
                ensureSpace(50f)
                drawWrapped("KEY FORMULAS & EXAM TERMS", MARGIN_X, CONTENT_WIDTH, 11.5f, accentArgb, bold = true)
                y += 4f
                chapter.keyFormulasOrTerms.forEach { item ->
                    drawWrapped("★  $item", MARGIN_X + 8f, CONTENT_WIDTH - 12, 10.5f, Color.parseColor("#374151"), bold = true)
                    y += 3f
                }
                y += 12f
            }

            // Extra Solved Examples
            if (chapter.extraExamples.isNotEmpty()) {
                ensureSpace(64f)
                drawWrapped("EXTRA SOLVED EXAMPLES (${chapter.extraExamples.size})", MARGIN_X, CONTENT_WIDTH, 12.5f, accentArgb, bold = true)
                y += 6f
                chapter.extraExamples.forEachIndexed { idx, ex ->
                    ensureSpace(50f)
                    drawWrapped("Ex ${idx + 1}: ${ex.title}", MARGIN_X, CONTENT_WIDTH, 11f, Color.parseColor("#111827"), bold = true)
                    y += 2f
                    drawWrapped(ex.detail, MARGIN_X + 10f, CONTENT_WIDTH - 12, 10.5f, Color.parseColor("#374151"))
                    if (ex.hindiNote.isNotBlank() && language != StudyLanguage.ENGLISH) {
                        y += 2f
                        drawWrapped("Note: ${ex.hindiNote}", MARGIN_X + 10f, CONTENT_WIDTH - 12, 10f, Color.parseColor("#4B5563"))
                    }
                    y += 8f
                }
            }

            // Important Q&A
            if (chapter.importantQuestions.isNotEmpty()) {
                ensureSpace(64f)
                drawWrapped("IMPORTANT BOARD QUESTIONS & ANSWERS", MARGIN_X, CONTENT_WIDTH, 12.5f, accentArgb, bold = true)
                y += 8f
                chapter.importantQuestions.forEachIndexed { idx, qa ->
                    ensureSpace(60f)
                    drawWrapped("Q${idx + 1} [${qa.marksTag}]: ${qa.question}", MARGIN_X, CONTENT_WIDTH, 11f, Color.parseColor("#111827"), bold = true)
                    y += 3f
                    drawWrapped("Ans: ${qa.answer}", MARGIN_X + 10f, CONTENT_WIDTH - 12, 10.5f, Color.parseColor("#374151"))
                    y += 10f
                }
            }

            // Memory Trick Box
            val trickTp = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
                color = Color.parseColor("#78350F")
                textSize = 11f
            }
            val trickText = when (language) {
                StudyLanguage.HINGLISH -> chapter.memoryTrick
                StudyLanguage.HINDI -> chapter.hindiTrick.ifBlank { chapter.memoryTrick }
                StudyLanguage.ENGLISH -> chapter.englishTrick.ifBlank { chapter.memoryTrick }
            }
            val trickHeader = when (language) {
                StudyLanguage.HINGLISH -> "YAAD RAKHNE KI TRICK"
                StudyLanguage.HINDI -> "याद रखने की ट्रिक"
                StudyLanguage.ENGLISH -> "MEMORY TRICK"
            }
            val trickLayout = StaticLayout.Builder.obtain(
                trickText, 0, trickText.length, trickTp, CONTENT_WIDTH - 28
            ).setLineSpacing(2f, 1.15f).build()
            val th = trickLayout.height + 34f
            ensureSpace(th + 8f)
            bgPaint.color = Color.parseColor("#FEF3C7")
            canvas.drawRoundRect(RectF(MARGIN_X, y, PAGE_WIDTH - MARGIN_X, y + th), 8f, 8f, bgPaint)
            val thPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
                color = Color.parseColor("#B45309")
                textSize = 10f
                typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
            }
            canvas.drawText(trickHeader, MARGIN_X + 14f, y + 18f, thPaint)
            canvas.save()
            canvas.translate(MARGIN_X + 14f, y + 25f)
            trickLayout.draw(canvas)
            canvas.restore()

            drawFooter(canvas, pageNumber)
            doc.finishPage(page)

            FileOutputStream(outFile).use { fos -> doc.writeTo(fos) }
            doc.close()
            outFile
        }

    fun sharePdfFile(context: Context, file: File, title: String) {
        val uri = FileProvider.getUriForFile(
            context,
            "${context.packageName}.fileprovider",
            file
        )
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "application/pdf"
            putExtra(Intent.EXTRA_STREAM, uri)
            putExtra(Intent.EXTRA_SUBJECT, "Class 9 Guru Notes: $title")
            putExtra(Intent.EXTRA_TEXT, "Class 9th PDF Notes: $title — Padho aur Full Marks Lao!")
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        context.startActivity(Intent.createChooser(intent, "Share PDF Notes"))
    }

    suspend fun copyPdfToUri(context: Context, source: File, destUri: Uri) =
        withContext(Dispatchers.IO) {
            context.contentResolver.openOutputStream(destUri)?.use { out ->
                source.inputStream().use { input -> input.copyTo(out) }
            }
        }
}

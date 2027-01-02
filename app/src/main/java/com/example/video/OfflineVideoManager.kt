package com.example.video

import android.content.Context
import android.content.Intent
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.RectF
import android.graphics.Shader
import android.graphics.Typeface
import android.media.MediaCodec
import android.media.MediaCodecInfo
import android.media.MediaFormat
import android.media.MediaMetadataRetriever
import android.media.MediaMuxer
import android.net.Uri
import android.provider.OpenableColumns
import android.text.Layout
import android.text.StaticLayout
import android.text.TextPaint
import androidx.compose.ui.graphics.toArgb
import androidx.core.content.FileProvider
import com.example.data.ChapterNote
import com.example.data.OfflineVideoEntity
import com.example.data.StudyLanguage
import com.example.data.SubjectId
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream
import java.net.HttpURLConnection
import java.net.URL
import java.util.Locale
import java.util.UUID

object OfflineVideoManager {

    const val SOURCE_GENERATED_MP4 = "GENERATED_MP4"
    const val SOURCE_DOWNLOADED_URL = "DOWNLOADED_URL"
    const val SOURCE_IMPORTED_PHONE = "IMPORTED_PHONE"

    private const val VIDEO_WIDTH = 1280
    private const val VIDEO_HEIGHT = 720
    private const val VIDEO_FPS = 4
    private const val VIDEO_BITRATE = 1_500_000
    private const val MAX_DIRECT_DOWNLOAD_BYTES = 350L * 1024L * 1024L

    fun videosDir(context: Context): File =
        File(context.filesDir, "offline_videos").apply { mkdirs() }

    fun generatedVideoId(chapterId: String, language: StudyLanguage): String =
        "gen_${chapterId}_${language.name.lowercase()}"

    fun isYouTubeUrl(url: String): Boolean {
        val lower = url.lowercase(Locale.ROOT)
        return lower.contains("youtube.com") || lower.contains("youtu.be")
    }

    /**
     * Downloads a direct MP4/WebM lecture link into app-private storage for offline playback.
     */
    suspend fun downloadDirectVideo(
        context: Context,
        rawUrl: String,
        title: String,
        subjectId: SubjectId,
        onProgress: (Int) -> Unit
    ): OfflineVideoEntity = withContext(Dispatchers.IO) {
        val cleanUrl = rawUrl.trim()
        require(cleanUrl.startsWith("https://", true) || cleanUrl.startsWith("http://", true)) {
            "Sirf valid http:// ya https:// direct video link daalein."
        }
        require(!isYouTubeUrl(cleanUrl)) {
            "YouTube videos policy ke karan app ke andar direct download nahi ho sakte. Direct .mp4 link daalein ya In-App Class download karein."
        }

        val id = "dl_${UUID.randomUUID().toString().take(8)}"
        val ext = when {
            cleanUrl.substringBefore('?').endsWith(".webm", true) -> "webm"
            cleanUrl.substringBefore('?').endsWith(".mkv", true) -> "mkv"
            else -> "mp4"
        }
        val outFile = File(videosDir(context), "${id}.$ext")
        var connection: HttpURLConnection? = null
        try {
            var currentUrl = cleanUrl
            var redirects = 0
            while (redirects < 5) {
                val conn = (URL(currentUrl).openConnection() as HttpURLConnection).apply {
                    connectTimeout = 15_000
                    readTimeout = 30_000
                    instanceFollowRedirects = false
                    requestMethod = "GET"
                    setRequestProperty("User-Agent", "Class9Guru/2.0")
                }
                val code = conn.responseCode
                if (code in 300..399) {
                    val loc = conn.getHeaderField("Location") ?: break
                    currentUrl = URL(URL(currentUrl), loc).toString()
                    conn.disconnect()
                    redirects++
                } else {
                    connection = conn
                    break
                }
            }

            val conn = connection ?: error("Video link open nahi ho paaya.")
            val status = conn.responseCode
            if (status !in 200..299) {
                error("Download fail hua (HTTP $status). Direct .mp4 link check karein.")
            }
            val contentType = conn.contentType?.lowercase(Locale.ROOT).orEmpty()
            if (contentType.contains("text/html")) {
                error("Ye webpage link hai, direct .mp4 video link nahi.")
            }
            val totalBytes = conn.contentLengthLong
            if (totalBytes > MAX_DIRECT_DOWNLOAD_BYTES) {
                error("Video file 350 MB se badi hai — chhota video link use karein.")
            }

            var downloaded = 0L
            var lastReported = -1
            conn.inputStream.use { input ->
                FileOutputStream(outFile).use { output ->
                    val buffer = ByteArray(16 * 1024)
                    while (true) {
                        val read = input.read(buffer)
                        if (read == -1) break
                        output.write(buffer, 0, read)
                        downloaded += read
                        if (downloaded > MAX_DIRECT_DOWNLOAD_BYTES) {
                            error("Download size limit (350 MB) cross ho gayi.")
                        }
                        if (totalBytes > 0) {
                            val pct = ((downloaded * 100L) / totalBytes).toInt().coerceIn(0, 100)
                            if (pct != lastReported) {
                                lastReported = pct
                                onProgress(pct)
                            }
                        }
                    }
                }
            }
            onProgress(100)

            val durationMs = readDurationMs(outFile)
            OfflineVideoEntity(
                id = id,
                title = title.trim().ifBlank { "Downloaded Video Lecture" },
                subjectKey = subjectId.name,
                sourceType = SOURCE_DOWNLOADED_URL,
                localFilePath = outFile.absolutePath,
                sourceUrl = cleanUrl,
                fileSizeBytes = outFile.length(),
                durationMs = durationMs,
                languageTag = "MP4"
            )
        } catch (t: Throwable) {
            if (outFile.exists()) outFile.delete()
            throw t
        } finally {
            connection?.disconnect()
        }
    }

    /**
     * Imports a video selected via zero-permission Android Photo Picker (PickVisualMedia)
     * into app-private storage so it stays playable offline inside Class 9 Guru.
     */
    suspend fun importPhoneVideo(
        context: Context,
        sourceUri: Uri,
        subjectId: SubjectId,
        customTitle: String = ""
    ): OfflineVideoEntity = withContext(Dispatchers.IO) {
        val displayName = customTitle.trim().ifBlank { queryDisplayName(context, sourceUri) }
        val cleanTitle = displayName.substringBeforeLast('.').ifBlank { "Phone Lecture Video" }
        val id = "imp_${UUID.randomUUID().toString().take(8)}"
        val ext = displayName.substringAfterLast('.', "mp4").lowercase(Locale.ROOT)
            .takeIf { it in setOf("mp4", "mkv", "webm", "3gp", "mov") } ?: "mp4"
        val outFile = File(videosDir(context), "${id}.$ext")
        try {
            val stream = context.contentResolver.openInputStream(sourceUri)
                ?: error("Selected video open nahi ho paaya.")
            stream.use { input ->
                FileOutputStream(outFile).use { output ->
                    input.copyTo(output, bufferSize = 32 * 1024)
                }
            }
            val durationMs = readDurationMs(outFile)
            OfflineVideoEntity(
                id = id,
                title = cleanTitle,
                subjectKey = subjectId.name,
                sourceType = SOURCE_IMPORTED_PHONE,
                localFilePath = outFile.absolutePath,
                fileSizeBytes = outFile.length(),
                durationMs = durationMs,
                languageTag = "PHONE"
            )
        } catch (t: Throwable) {
            if (outFile.exists()) outFile.delete()
            throw t
        }
    }

    /**
     * Generates a genuine playable 1280x720 H.264 MP4 video directly on-device
     * using MediaCodec + InputSurface + MediaMuxer for any Class 9 chapter.
     */
    suspend fun generateChapterMp4(
        context: Context,
        chapter: ChapterNote,
        language: StudyLanguage,
        onProgress: (Int) -> Unit
    ): OfflineVideoEntity = withContext(Dispatchers.IO) {
        val slides = WhiteboardLessonBuilder.buildSlides(chapter, language)
        val totalDurationSec = WhiteboardLessonBuilder.totalDurationSeconds(slides)
        val id = generatedVideoId(chapter.id, language)
        val outFile = File(videosDir(context), "${id}.mp4")
        if (outFile.exists()) outFile.delete()

        var encoder: MediaCodec? = null
        var muxer: MediaMuxer? = null
        var inputSurface: android.view.Surface? = null
        var muxerStarted = false
        var trackIndex = -1
        var outputFrameIdx = 0L

        val bufferInfo = MediaCodec.BufferInfo()
        val frameDurationUs = 1_000_000L / VIDEO_FPS
        val accentColor = chapter.subjectId.accentColor.toArgb()

        try {
            val format = MediaFormat.createVideoFormat(
                MediaFormat.MIMETYPE_VIDEO_AVC,
                VIDEO_WIDTH,
                VIDEO_HEIGHT
            ).apply {
                setInteger(
                    MediaFormat.KEY_COLOR_FORMAT,
                    MediaCodecInfo.CodecCapabilities.COLOR_FormatSurface
                )
                setInteger(MediaFormat.KEY_BIT_RATE, VIDEO_BITRATE)
                setInteger(MediaFormat.KEY_FRAME_RATE, VIDEO_FPS)
                setInteger(MediaFormat.KEY_I_FRAME_INTERVAL, 2)
            }

            val codec = MediaCodec.createEncoderByType(MediaFormat.MIMETYPE_VIDEO_AVC)
            encoder = codec
            codec.configure(format, null, null, MediaCodec.CONFIGURE_FLAG_ENCODE)
            val surface = codec.createInputSurface()
            inputSurface = surface
            codec.start()

            val mp4Muxer = MediaMuxer(outFile.absolutePath, MediaMuxer.OutputFormat.MUXER_OUTPUT_MPEG_4)
            muxer = mp4Muxer

            fun drainEncoder(endOfStream: Boolean) {
                if (endOfStream) codec.signalEndOfInputStream()
                while (true) {
                    val outIndex = codec.dequeueOutputBuffer(bufferInfo, 10_000)
                    when {
                        outIndex == MediaCodec.INFO_TRY_AGAIN_LATER -> {
                            if (!endOfStream) break
                        }
                        outIndex == MediaCodec.INFO_OUTPUT_FORMAT_CHANGED -> {
                            if (!muxerStarted) {
                                trackIndex = mp4Muxer.addTrack(codec.outputFormat)
                                mp4Muxer.start()
                                muxerStarted = true
                            }
                        }
                        outIndex >= 0 -> {
                            val encodedData = codec.getOutputBuffer(outIndex)
                            if (encodedData != null && bufferInfo.size > 0 && muxerStarted) {
                                if ((bufferInfo.flags and MediaCodec.BUFFER_FLAG_CODEC_CONFIG) == 0) {
                                    encodedData.position(bufferInfo.offset)
                                    encodedData.limit(bufferInfo.offset + bufferInfo.size)
                                    bufferInfo.presentationTimeUs = outputFrameIdx * frameDurationUs
                                    outputFrameIdx++
                                    mp4Muxer.writeSampleData(trackIndex, encodedData, bufferInfo)
                                }
                            }
                            codec.releaseOutputBuffer(outIndex, false)
                            if ((bufferInfo.flags and MediaCodec.BUFFER_FLAG_END_OF_STREAM) != 0) break
                        }
                    }
                }
            }

            val totalFrames = totalDurationSec * VIDEO_FPS
            var drawnFrames = 0

            slides.forEach { slide ->
                val slideFrames = (slide.durationSec * VIDEO_FPS).coerceAtLeast(VIDEO_FPS * 3)
                for (f in 0 until slideFrames) {
                    val slideFrac = f.toFloat() / slideFrames.coerceAtLeast(1)
                    val overallFrac = drawnFrames.toFloat() / totalFrames.coerceAtLeast(1)
                    val canvas = lockSurfaceCanvas(surface)
                    drawSlideFrame(
                        canvas = canvas,
                        slide = slide,
                        chapterTitle = chapter.title,
                        accentColor = accentColor,
                        slideProgress = slideFrac,
                        overallProgress = overallFrac
                    )
                    surface.unlockCanvasAndPost(canvas)
                    drainEncoder(endOfStream = false)
                    drawnFrames++
                    if (drawnFrames % 2 == 0) {
                        onProgress(((drawnFrames * 95) / totalFrames.coerceAtLeast(1)).coerceIn(1, 95))
                    }
                }
            }

            drainEncoder(endOfStream = true)
            onProgress(100)

            OfflineVideoEntity(
                id = id,
                title = "Ch ${chapter.chapterNumber}: ${chapter.title}",
                subjectKey = chapter.subjectId.name,
                sourceType = SOURCE_GENERATED_MP4,
                chapterId = chapter.id,
                localFilePath = outFile.absolutePath,
                fileSizeBytes = outFile.length(),
                durationMs = totalDurationSec * 1000L,
                languageTag = language.badge
            )
        } catch (t: Throwable) {
            if (outFile.exists()) outFile.delete()
            throw t
        } finally {
            runCatching { encoder?.stop() }
            runCatching { encoder?.release() }
            runCatching { inputSurface?.release() }
            runCatching {
                if (muxerStarted) muxer?.stop()
                muxer?.release()
            }
        }
    }

    private fun lockSurfaceCanvas(surface: android.view.Surface): Canvas {
        return try {
            surface.lockHardwareCanvas()
        } catch (_: Throwable) {
            surface.lockCanvas(null)
        }
    }

    private fun drawSlideFrame(
        canvas: Canvas,
        slide: WhiteboardSlide,
        chapterTitle: String,
        accentColor: Int,
        slideProgress: Float,
        overallProgress: Float
    ) {
        val w = VIDEO_WIDTH.toFloat()
        val h = VIDEO_HEIGHT.toFloat()

        // Rich classroom dark slate gradient background
        val bgPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            shader = LinearGradient(
                0f, 0f, w, h,
                Color.parseColor("#0F172A"),
                Color.parseColor("#1E1B4B"),
                Shader.TileMode.CLAMP
            )
        }
        canvas.drawRect(0f, 0f, w, h, bgPaint)

        // Subtle grid accent bars
        val accentPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = accentColor }
        canvas.drawRect(0f, 0f, w, 10f, accentPaint)

        // Badge pill
        val badgePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = accentColor
            alpha = 215
        }
        canvas.drawRoundRect(RectF(64f, 44f, 460f, 92f), 16f, 16f, badgePaint)
        val badgeTextPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.WHITE
            textSize = 22f
            typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
        }
        canvas.drawText(slide.badge.take(28), 84f, 76f, badgeTextPaint)

        // Slide counter top-right
        val counterPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#CBD5E1")
            textSize = 24f
            textAlign = Paint.Align.RIGHT
        }
        canvas.drawText(
            "Slide ${slide.index + 1} / ${slide.totalSlides}  •  Class 9 Guru",
            w - 64f,
            76f,
            counterPaint
        )

        // Card container
        val cardPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.argb(235, 30, 41, 59)
        }
        val cardBorder = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            strokeWidth = 3f
            color = Color.argb(90, 255, 255, 255)
        }
        val cardRect = RectF(64f, 120f, w - 64f, h - 98f)
        canvas.drawRoundRect(cardRect, 28f, 28f, cardPaint)
        canvas.drawRoundRect(cardRect, 28f, 28f, cardBorder)

        // Slide Title
        val titleTp = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.WHITE
            textSize = if (slide.kind == SlideKind.INTRO) 54f else 40f
            typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
        }
        val titleLayout = StaticLayout.Builder.obtain(
            slide.title, 0, slide.title.length, titleTp, (w - 220f).toInt()
        ).setMaxLines(2).setLineSpacing(6f, 1.08f).build()
        canvas.save()
        canvas.translate(108f, 160f)
        titleLayout.draw(canvas)
        canvas.restore()

        // Bullets reveal gradually with slideProgress
        var curY = 160f + titleLayout.height + 34f
        val visibleCount = ((slideProgress * (slide.bullets.size + 1)).toInt() + 1)
            .coerceIn(1, slide.bullets.size.coerceAtLeast(1))

        val bulletTp = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#E2E8F0")
            textSize = if (slide.kind == SlideKind.FORMULA) 30f else 28f
            typeface = if (slide.kind == SlideKind.FORMULA) {
                Typeface.create(Typeface.MONOSPACE, Typeface.BOLD)
            } else {
                Typeface.DEFAULT
            }
        }
        val dotPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = accentColor }

        slide.bullets.take(visibleCount).forEach { pt ->
            if (curY > h - 140f) return@forEach
            canvas.drawCircle(118f, curY + 18f, 8f, dotPaint)
            val layout = StaticLayout.Builder.obtain(
                pt, 0, pt.length, bulletTp, (w - 260f).toInt()
            ).setMaxLines(3).setLineSpacing(4f, 1.15f).build()
            canvas.save()
            canvas.translate(144f, curY)
            layout.draw(canvas)
            canvas.restore()
            curY += layout.height + 24f
        }

        // Bottom bar + chapter title + overall video progress
        val barBg = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = Color.parseColor("#334155") }
        canvas.drawRoundRect(RectF(64f, h - 60f, w - 64f, h - 46f), 8f, 8f, barBg)
        val barFill = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = accentColor }
        val fillRight = 64f + (w - 128f) * overallProgress.coerceIn(0f, 1f)
        canvas.drawRoundRect(RectF(64f, h - 60f, fillRight.coerceAtLeast(78f), h - 46f), 8f, 8f, barFill)

        val footerTp = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#94A3B8")
            textSize = 20f
        }
        canvas.drawText(chapterTitle.take(60), 64f, h - 18f, footerTp)
    }

    fun shareVideoFile(context: Context, file: File, title: String) {
        val uri = FileProvider.getUriForFile(
            context,
            "${context.packageName}.fileprovider",
            file
        )
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "video/mp4"
            putExtra(Intent.EXTRA_STREAM, uri)
            putExtra(Intent.EXTRA_SUBJECT, "Class 9 Guru Video: $title")
            putExtra(Intent.EXTRA_TEXT, "Class 9th Offline Video Class: $title")
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        context.startActivity(Intent.createChooser(intent, "Share Video (.mp4)"))
    }

    suspend fun copyVideoToUri(context: Context, source: File, destUri: Uri) =
        withContext(Dispatchers.IO) {
            context.contentResolver.openOutputStream(destUri)?.use { out ->
                source.inputStream().use { input -> input.copyTo(out, bufferSize = 32 * 1024) }
            }
        }

    fun deleteLocalFile(path: String) {
        runCatching {
            val f = File(path)
            if (f.exists()) f.delete()
        }
    }

    fun readDurationMs(file: File): Long {
        val retriever = MediaMetadataRetriever()
        return try {
            retriever.setDataSource(file.absolutePath)
            retriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_DURATION)?.toLongOrNull() ?: 0L
        } catch (_: Throwable) {
            0L
        } finally {
            runCatching { retriever.release() }
        }
    }

    private fun queryDisplayName(context: Context, uri: Uri): String {
        return runCatching {
            context.contentResolver.query(uri, arrayOf(OpenableColumns.DISPLAY_NAME), null, null, null)
                ?.use { c ->
                    if (c.moveToFirst()) c.getString(0) else null
                }
        }.getOrNull().orEmpty().ifBlank { "lecture_${System.currentTimeMillis()}.mp4" }
    }

    fun formatFileSize(bytes: Long): String = when {
        bytes <= 0L -> "0 KB"
        bytes < 1024L * 1024L -> "${(bytes / 1024.0).toInt()} KB"
        else -> String.format(Locale.US, "%.1f MB", bytes / (1024.0 * 1024.0))
    }

    fun formatDuration(durationMs: Long): String {
        val totalSec = (durationMs / 1000L).coerceAtLeast(0L)
        val min = totalSec / 60L
        val sec = totalSec % 60L
        return String.format(Locale.US, "%d:%02d", min, sec)
    }
}

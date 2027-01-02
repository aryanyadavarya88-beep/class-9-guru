package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.PictureAsPdf
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.TextDecrease
import androidx.compose.material.icons.rounded.TextIncrease
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.ChapterNote
import com.example.data.StudyLanguage
import com.example.data.SubjectId
import com.example.pdf.ChapterPdfExporter
import com.example.ui.components.ImportanceBadge
import com.example.ui.components.LanguageSwitcherBar
import com.example.ui.components.VideoLectureButton
import com.example.ui.components.adaptiveTint
import com.example.ui.theme.HalwaAmber
import com.example.ui.theme.HalwaCream
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.OnHalwaCream
import com.example.ui.theme.SuccessGreen
import kotlinx.coroutines.launch
import java.io.File

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChapterReaderScreen(
    chapter: ChapterNote,
    selectedLanguage: StudyLanguage,
    onSelectLanguage: (StudyLanguage) -> Unit,
    isBookmarked: Boolean,
    isCompleted: Boolean,
    onBack: () -> Unit,
    onToggleBookmark: () -> Unit,
    onToggleComplete: () -> Unit,
    onStartQuiz: (SubjectId) -> Unit,
    onOpenInAppVideo: (String) -> Unit = {},
    onMessage: (String) -> Unit
) {
    BackHandler(onBack = onBack)

    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var textScale by remember { mutableFloatStateOf(1f) }
    var isExporting by remember { mutableStateOf(false) }
    var pendingPdfFile by remember { mutableStateOf<File?>(null) }

    val savePdfLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("application/pdf")
    ) { uri ->
        val src = pendingPdfFile
        if (uri != null && src != null) {
            scope.launch {
                runCatching {
                    ChapterPdfExporter.copyPdfToUri(context, src, uri)
                }.onSuccess {
                    onMessage("PDF save ho gaya! 📄")
                }.onFailure {
                    onMessage("PDF save karne mein issue aaya.")
                }
            }
        }
        pendingPdfFile = null
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "PDF Notes • Ch ${chapter.chapterNumber}",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                        )
                        Text(
                            text = chapter.subjectId.title,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("reader_back_button")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(
                        onClick = { textScale = (textScale - 0.1f).coerceAtLeast(0.85f) },
                        modifier = Modifier.testTag("reader_font_decrease")
                    ) {
                        Icon(Icons.Rounded.TextDecrease, contentDescription = "Smaller text")
                    }
                    IconButton(
                        onClick = { textScale = (textScale + 0.1f).coerceAtMost(1.35f) },
                        modifier = Modifier.testTag("reader_font_increase")
                    ) {
                        Icon(Icons.Rounded.TextIncrease, contentDescription = "Larger text")
                    }
                    IconButton(
                        onClick = onToggleBookmark,
                        modifier = Modifier.testTag("reader_bookmark_button")
                    ) {
                        Icon(
                            imageVector = if (isBookmarked) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                            contentDescription = "Bookmark",
                            tint = if (isBookmarked) HalwaAmber else MaterialTheme.colorScheme.onSurface
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(innerPadding),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // PDF Action Bar (Download Real PDF + Share Real PDF)
            item {
                Row(
                    modifier = Modifier
                        .widthIn(max = 680.dp)
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Button(
                        onClick = {
                            if (isExporting) return@Button
                            isExporting = true
                            scope.launch {
                                runCatching {
                                    ChapterPdfExporter.generateChapterPdfFile(context, chapter, selectedLanguage)
                                }.onSuccess { file ->
                                    pendingPdfFile = file
                                    val fileName = "Class9_${chapter.subjectId.shortCode}_Ch${chapter.chapterNumber}.pdf"
                                    savePdfLauncher.launch(fileName)
                                }.onFailure {
                                    onMessage("PDF banane mein error aaya.")
                                }
                                isExporting = false
                            }
                        },
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("reader_download_pdf_btn"),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = chapter.subjectId.accentColor)
                    ) {
                        Icon(Icons.Rounded.Download, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.size(6.dp))
                        Text(if (isExporting) "Making..." else "Save PDF")
                    }
                    OutlinedButton(
                        onClick = {
                            if (isExporting) return@OutlinedButton
                            isExporting = true
                            scope.launch {
                                runCatching {
                                    val file = ChapterPdfExporter.generateChapterPdfFile(context, chapter, selectedLanguage)
                                    ChapterPdfExporter.sharePdfFile(context, file, chapter.title)
                                }.onFailure {
                                    onMessage("PDF share karne mein error aaya.")
                                }
                                isExporting = false
                            }
                        },
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("reader_share_pdf_btn"),
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.2.dp, chapter.subjectId.accentColor)
                    ) {
                        Icon(
                            Icons.Rounded.Share,
                            contentDescription = null,
                            tint = chapter.subjectId.accentColor,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(Modifier.size(6.dp))
                        Text("Share PDF", color = chapter.subjectId.accentColor)
                    }
                }
            }

            // 3-Language Switcher (Hinglish | हिंदी | English)
            item {
                LanguageSwitcherBar(
                    selected = selectedLanguage,
                    onSelect = onSelectLanguage,
                    modifier = Modifier.widthIn(max = 680.dp)
                )
            }

            // In-App Offline Video Class & Download MP4 Button
            item {
                Button(
                    onClick = { onOpenInAppVideo(chapter.id) },
                    modifier = Modifier
                        .widthIn(max = 680.dp)
                        .fillMaxWidth()
                        .height(50.dp)
                        .testTag("reader_in_app_video_btn"),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = SuccessGreen)
                ) {
                    Icon(Icons.Rounded.Download, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.size(6.dp))
                    Text("Watch & Download Video Class (Offline)")
                }
            }

            // Video Lecture Button (YouTube)
            if (chapter.videoSearchQuery.isNotBlank()) {
                item {
                    VideoLectureButton(
                        title = "Watch ${chapter.title} on YouTube",
                        query = chapter.videoSearchQuery,
                        modifier = Modifier.widthIn(max = 680.dp)
                    )
                }
            }

            // Crisp PDF Paper Page Card
            item {
                Card(
                    modifier = Modifier
                        .widthIn(max = 680.dp)
                        .fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.fillMaxWidth()) {
                        // Top Accent Header
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(chapter.subjectId.accentColor)
                                .padding(18.dp)
                        ) {
                            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Surface(
                                        color = Color.White.copy(alpha = 0.22f),
                                        shape = RoundedCornerShape(6.dp)
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                                        ) {
                                            Icon(
                                                Icons.Rounded.PictureAsPdf,
                                                contentDescription = null,
                                                tint = Color.White,
                                                modifier = Modifier.size(12.dp)
                                            )
                                            Text(
                                                text = "CLASS 9 • CH ${chapter.chapterNumber}",
                                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                                color = Color.White
                                            )
                                        }
                                    }
                                    ImportanceBadge(level = chapter.importance)
                                }
                                Text(
                                    text = chapter.title,
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = Color.White
                                )
                                Text(
                                    text = chapter.subtitle,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = Color.White.copy(alpha = 0.9f)
                                )
                            }
                        }

                        // Paper Body
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(18.dp)
                        ) {
                            // Summary Callout
                            Surface(
                                color = chapter.subjectId.adaptiveTint(),
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(
                                    modifier = Modifier.padding(14.dp),
                                    verticalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    val summaryTitle = when (selectedLanguage) {
                                        StudyLanguage.HINGLISH -> "EK NAZAR MEIN (HINGLISH SUMMARY)"
                                        StudyLanguage.HINDI -> "एक नज़र में (हिंदी सारांश)"
                                        StudyLanguage.ENGLISH -> "QUICK SUMMARY (ENGLISH)"
                                    }
                                    val summaryBody = when (selectedLanguage) {
                                        StudyLanguage.HINGLISH -> chapter.quickSummary
                                        StudyLanguage.HINDI -> chapter.hindiSummary.ifBlank { chapter.quickSummary }
                                        StudyLanguage.ENGLISH -> chapter.englishSummary.ifBlank { chapter.quickSummary }
                                    }
                                    Text(
                                        text = summaryTitle,
                                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                        color = chapter.subjectId.accentColor
                                    )
                                    Text(
                                        text = summaryBody,
                                        style = MaterialTheme.typography.bodyLarge.copy(fontSize = (15 * textScale).sp),
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }

                            // Sections
                            chapter.sections.forEach { section ->
                                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Text(
                                        text = section.heading,
                                        style = MaterialTheme.typography.titleLarge.copy(fontSize = (18 * textScale).sp),
                                        color = chapter.subjectId.accentColor
                                    )
                                    if (section.isFormulaBox) {
                                        Surface(
                                            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f),
                                            shape = RoundedCornerShape(12.dp),
                                            border = BorderStroke(1.dp, chapter.subjectId.accentColor.copy(alpha = 0.3f)),
                                            modifier = Modifier.fillMaxWidth()
                                        ) {
                                            Column(
                                                modifier = Modifier.padding(14.dp),
                                                verticalArrangement = Arrangement.spacedBy(7.dp)
                                            ) {
                                                section.points.forEach { pt ->
                                                    Text(
                                                        text = "• $pt",
                                                        fontFamily = JetBrainsMonoFontFamily,
                                                        fontSize = (13.5 * textScale).sp,
                                                        lineHeight = (20 * textScale).sp,
                                                        fontWeight = FontWeight.Medium,
                                                        color = MaterialTheme.colorScheme.onPrimaryContainer
                                                    )
                                                }
                                            }
                                        }
                                    } else {
                                        section.points.forEach { pt ->
                                            Row(
                                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                                verticalAlignment = Alignment.Top
                                            ) {
                                                Box(
                                                    modifier = Modifier
                                                        .padding(top = 8.dp)
                                                        .size(6.dp)
                                                        .clip(RoundedCornerShape(99.dp))
                                                        .background(chapter.subjectId.accentColor)
                                                )
                                                Text(
                                                    text = pt,
                                                    style = MaterialTheme.typography.bodyLarge.copy(
                                                        fontSize = (15 * textScale).sp,
                                                        lineHeight = (23 * textScale).sp
                                                    ),
                                                    color = MaterialTheme.colorScheme.onSurface
                                                )
                                            }
                                        }
                                    }
                                }
                            }

                            // Key Formulas / Terms
                            if (chapter.keyFormulasOrTerms.isNotEmpty()) {
                                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Text(
                                        text = "Exam Gold Terms & Shortcuts",
                                        style = MaterialTheme.typography.titleLarge,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    chapter.keyFormulasOrTerms.forEach { term ->
                                        Surface(
                                            color = MaterialTheme.colorScheme.surfaceVariant,
                                            shape = RoundedCornerShape(10.dp),
                                            modifier = Modifier.fillMaxWidth()
                                        ) {
                                            Text(
                                                text = "★  $term",
                                                style = MaterialTheme.typography.bodyMedium.copy(
                                                    fontWeight = FontWeight.SemiBold,
                                                    fontSize = (14 * textScale).sp
                                                ),
                                                color = MaterialTheme.colorScheme.onSurface,
                                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp)
                                            )
                                        }
                                    }
                                }
                            }

                            // Extra Solved Examples
                            if (chapter.extraExamples.isNotEmpty()) {
                                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Text(
                                        text = when (selectedLanguage) {
                                            StudyLanguage.HINGLISH -> "Extra Solved Examples (${chapter.extraExamples.size})"
                                            StudyLanguage.HINDI -> "अतिरिक्त हल किए गए उदाहरण (${chapter.extraExamples.size})"
                                            StudyLanguage.ENGLISH -> "Extra Solved Examples (${chapter.extraExamples.size})"
                                        },
                                        style = MaterialTheme.typography.titleLarge,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    chapter.extraExamples.forEachIndexed { idx, ex ->
                                        Surface(
                                            color = chapter.subjectId.adaptiveTint().copy(alpha = 0.7f),
                                            shape = RoundedCornerShape(12.dp),
                                            border = BorderStroke(1.dp, chapter.subjectId.accentColor.copy(alpha = 0.25f)),
                                            modifier = Modifier.fillMaxWidth()
                                        ) {
                                            Column(
                                                modifier = Modifier.padding(13.dp),
                                                verticalArrangement = Arrangement.spacedBy(4.dp)
                                            ) {
                                                Text(
                                                    text = "Example ${idx + 1}: ${ex.title}",
                                                    style = MaterialTheme.typography.titleSmall.copy(
                                                        fontWeight = FontWeight.Bold,
                                                        fontSize = (14.5 * textScale).sp
                                                    ),
                                                    color = chapter.subjectId.accentColor
                                                )
                                                Text(
                                                    text = ex.detail,
                                                    style = MaterialTheme.typography.bodyMedium.copy(
                                                        fontSize = (14 * textScale).sp,
                                                        lineHeight = (20 * textScale).sp
                                                    ),
                                                    color = MaterialTheme.colorScheme.onSurface
                                                )
                                                if (ex.hindiNote.isNotBlank() && selectedLanguage != StudyLanguage.ENGLISH) {
                                                    Text(
                                                        text = "💡 ${ex.hindiNote}",
                                                        style = MaterialTheme.typography.bodySmall.copy(
                                                            fontSize = (13 * textScale).sp,
                                                            lineHeight = (19 * textScale).sp,
                                                            fontWeight = FontWeight.Medium
                                                        ),
                                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                                    )
                                                }
                                            }
                                        }
                                    }
                                }
                            }

                            // Important Board Questions
                            if (chapter.importantQuestions.isNotEmpty()) {
                                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                    Text(
                                        text = "Important Questions & Answers",
                                        style = MaterialTheme.typography.titleLarge,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    chapter.importantQuestions.forEachIndexed { idx, qa ->
                                        Surface(
                                            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f),
                                            shape = RoundedCornerShape(12.dp),
                                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                                            modifier = Modifier.fillMaxWidth()
                                        ) {
                                            Column(
                                                modifier = Modifier.padding(14.dp),
                                                verticalArrangement = Arrangement.spacedBy(5.dp)
                                            ) {
                                                Row(
                                                    modifier = Modifier.fillMaxWidth(),
                                                    horizontalArrangement = Arrangement.SpaceBetween,
                                                    verticalAlignment = Alignment.CenterVertically
                                                ) {
                                                    Text(
                                                        text = "QUESTION ${idx + 1}",
                                                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                                        color = chapter.subjectId.accentColor
                                                    )
                                                    Surface(
                                                        color = chapter.subjectId.accentColor.copy(alpha = 0.14f),
                                                        shape = RoundedCornerShape(6.dp)
                                                    ) {
                                                        Text(
                                                            text = qa.marksTag,
                                                            style = MaterialTheme.typography.labelSmall,
                                                            color = chapter.subjectId.accentColor,
                                                            modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                                                        )
                                                    }
                                                }
                                                Text(
                                                    text = qa.question,
                                                    style = MaterialTheme.typography.titleMedium.copy(
                                                        fontWeight = FontWeight.Bold,
                                                        fontSize = (15 * textScale).sp
                                                    ),
                                                    color = MaterialTheme.colorScheme.onSurface
                                                )
                                                Text(
                                                    text = "Ans: ${qa.answer}",
                                                    style = MaterialTheme.typography.bodyMedium.copy(
                                                        fontSize = (14 * textScale).sp,
                                                        lineHeight = (21 * textScale).sp
                                                    ),
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                                )
                                            }
                                        }
                                    }
                                }
                            }

                            // Memory Trick Callout
                            Surface(
                                color = HalwaCream,
                                shape = RoundedCornerShape(14.dp),
                                border = BorderStroke(1.2.dp, HalwaAmber.copy(alpha = 0.5f)),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(14.dp),
                                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                                    verticalAlignment = Alignment.Top
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Lightbulb,
                                        contentDescription = null,
                                        tint = HalwaAmber,
                                        modifier = Modifier.size(22.dp)
                                    )
                                    Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                        val trickHeading = when (selectedLanguage) {
                                            StudyLanguage.HINGLISH -> "YAAD RAKHNE KI TRICK"
                                            StudyLanguage.HINDI -> "याद रखने की ट्रिक"
                                            StudyLanguage.ENGLISH -> "MEMORY TRICK"
                                        }
                                        val trickBody = when (selectedLanguage) {
                                            StudyLanguage.HINGLISH -> chapter.memoryTrick
                                            StudyLanguage.HINDI -> chapter.hindiTrick.ifBlank { chapter.memoryTrick }
                                            StudyLanguage.ENGLISH -> chapter.englishTrick.ifBlank { chapter.memoryTrick }
                                        }
                                        Text(
                                            text = trickHeading,
                                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                            color = HalwaAmber
                                        )
                                        Text(
                                            text = trickBody,
                                            style = MaterialTheme.typography.bodyLarge.copy(
                                                fontWeight = FontWeight.SemiBold,
                                                fontSize = (14.5 * textScale).sp
                                            ),
                                            color = OnHalwaCream
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Completion + Jump to Quiz CTAs
            item {
                Row(
                    modifier = Modifier
                        .widthIn(max = 680.dp)
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Button(
                        onClick = onToggleComplete,
                        modifier = Modifier
                            .weight(1f)
                            .height(52.dp)
                            .testTag("reader_mark_done_btn"),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isCompleted) SuccessGreen else MaterialTheme.colorScheme.primary
                        )
                    ) {
                        Icon(Icons.Rounded.CheckCircle, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.size(6.dp))
                        Text(if (isCompleted) "Mastered ✓" else "Yaad Ho Gaya")
                    }
                    OutlinedButton(
                        onClick = { onStartQuiz(chapter.subjectId) },
                        modifier = Modifier
                            .weight(1f)
                            .height(52.dp)
                            .testTag("reader_take_quiz_btn"),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Icon(Icons.Rounded.Quiz, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.size(6.dp))
                        Text("Quiz Khelo")
                    }
                }
            }

            item { Spacer(Modifier.height(14.dp)) }
        }
    }
}

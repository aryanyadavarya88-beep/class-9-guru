package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.WarningAmber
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
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.HalwaLesson
import com.example.data.StudyLanguage
import com.example.ui.components.LanguageSwitcherBar
import com.example.ui.components.VideoLectureButton
import com.example.ui.theme.ErrorRose
import com.example.ui.theme.ErrorRoseTint
import com.example.ui.theme.HalwaAmber
import com.example.ui.theme.HalwaCream
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.OnHalwaCream
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SuccessGreenTint

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HalwaLessonDetailScreen(
    lesson: HalwaLesson,
    selectedLanguage: StudyLanguage,
    onSelectLanguage: (StudyLanguage) -> Unit,
    isCompleted: Boolean,
    onBack: () -> Unit,
    onMarkMastered: () -> Unit
) {
    BackHandler(onBack = onBack)

    var revealedSteps by remember(lesson.id) { mutableIntStateOf(1) }
    val selectedMiniAnswers = remember(lesson.id) { mutableStateMapOf<String, Int>() }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Math Halwa Lesson", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))
                        Text(lesson.chapterRef, style = MaterialTheme.typography.labelSmall, color = HalwaAmber)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("halwa_detail_back")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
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
            // Header Title Card
            item {
                Card(
                    modifier = Modifier
                        .widthIn(max = 680.dp)
                        .fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = HalwaAmber)
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Surface(
                            color = Color.White.copy(alpha = 0.24f),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(
                                text = lesson.difficultyEasyLabel,
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = Color.White,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                        Text(
                            text = lesson.title,
                            style = MaterialTheme.typography.headlineMedium,
                            color = Color.White
                        )
                        Text(
                            text = lesson.tagline,
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.White.copy(alpha = 0.92f)
                        )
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

            // Video Class Button
            if (lesson.videoSearchQuery.isNotBlank()) {
                item {
                    VideoLectureButton(
                        title = "Watch ${lesson.title} Video",
                        query = lesson.videoSearchQuery,
                        modifier = Modifier.widthIn(max = 680.dp)
                    )
                }
            }

            // Dil Se Samjho (Desi Real-life Analogy)
            item {
                val analogyText = when (selectedLanguage) {
                    StudyLanguage.HINGLISH -> lesson.desiAnalogy
                    StudyLanguage.HINDI -> lesson.hindiAnalogy.ifBlank { lesson.desiAnalogy }
                    StudyLanguage.ENGLISH -> lesson.englishAnalogy.ifBlank { lesson.desiAnalogy }
                }
                Surface(
                    modifier = Modifier
                        .widthIn(max = 680.dp)
                        .fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    color = HalwaCream,
                    border = BorderStroke(1.2.dp, HalwaAmber.copy(alpha = 0.45f))
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(Icons.Rounded.AutoAwesome, null, tint = HalwaAmber, modifier = Modifier.size(18.dp))
                            Text(
                                text = when (selectedLanguage) {
                                    StudyLanguage.HINGLISH -> "DIL SE SAMJHO (HINGLISH)"
                                    StudyLanguage.HINDI -> "दिल से समझो (हिंदी में)"
                                    StudyLanguage.ENGLISH -> "SIMPLE CONCEPT (ENGLISH)"
                                },
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = HalwaAmber
                            )
                        }
                        Text(
                            text = analogyText,
                            style = MaterialTheme.typography.bodyLarge,
                            color = OnHalwaCream
                        )
                    }
                }
            }

            // Step-by-step Walkthrough
            item {
                Column(
                    modifier = Modifier
                        .widthIn(max = 680.dp)
                        .fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = lesson.solvedProblemTitle,
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.onBackground
                            )
                            Text(
                                text = "Step $revealedSteps of ${lesson.steps.size} khula hai",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    lesson.steps.forEachIndexed { index, step ->
                        AnimatedVisibility(
                            visible = index < revealedSteps,
                            enter = fadeIn() + expandVertically()
                        ) {
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(18.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                border = BorderStroke(
                                    1.2.dp,
                                    if (index == lesson.steps.lastIndex) SuccessGreen.copy(alpha = 0.5f)
                                    else MaterialTheme.colorScheme.outlineVariant
                                )
                            ) {
                                Column(
                                    modifier = Modifier.padding(14.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .size(28.dp)
                                                .clip(CircleShape)
                                                .background(
                                                    if (index == lesson.steps.lastIndex) SuccessGreen
                                                    else MaterialTheme.colorScheme.primary
                                                ),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Text(
                                                text = "${step.stepNumber}",
                                                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                                color = Color.White
                                            )
                                        }
                                        Text(
                                            text = step.title,
                                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                                        )
                                    }
                                    val stepExplanation = when (selectedLanguage) {
                                        StudyLanguage.HINGLISH -> step.explanation
                                        StudyLanguage.HINDI -> step.hindiExplanation.ifBlank { step.explanation }
                                        StudyLanguage.ENGLISH -> step.englishExplanation.ifBlank { step.explanation }
                                    }
                                    Text(
                                        text = stepExplanation,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    Surface(
                                        color = if (index == lesson.steps.lastIndex) SuccessGreenTint
                                        else MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f),
                                        shape = RoundedCornerShape(10.dp),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Text(
                                            text = step.mathLine,
                                            fontFamily = JetBrainsMonoFontFamily,
                                            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                                            color = if (index == lesson.steps.lastIndex) SuccessGreen
                                            else MaterialTheme.colorScheme.onPrimaryContainer,
                                            modifier = Modifier.padding(12.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        if (revealedSteps < lesson.steps.size) {
                            Button(
                                onClick = { revealedSteps++ },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(50.dp)
                                    .testTag("halwa_next_step_btn"),
                                shape = RoundedCornerShape(14.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = HalwaAmber)
                            ) {
                                Text("Agla Step Dikhao →")
                            }
                            OutlinedButton(
                                onClick = { revealedSteps = lesson.steps.size },
                                modifier = Modifier.height(50.dp),
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Text("All Steps")
                            }
                        }
                    }
                }
            }

            // Common Mistake Trap
            item {
                Surface(
                    modifier = Modifier
                        .widthIn(max = 680.dp)
                        .fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    color = ErrorRoseTint,
                    border = BorderStroke(1.dp, ErrorRose.copy(alpha = 0.35f))
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Icon(Icons.Rounded.WarningAmber, null, tint = ErrorRose, modifier = Modifier.size(22.dp))
                        Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                            val mistakeTitle = when (selectedLanguage) {
                                StudyLanguage.HINGLISH -> "AKSAR HONE WALI GALTI (BACHNA!)"
                                StudyLanguage.HINDI -> "अक्सर होने वाली गलती (बचें!)"
                                StudyLanguage.ENGLISH -> "COMMON MISTAKE TO AVOID"
                            }
                            val mistakeBody = when (selectedLanguage) {
                                StudyLanguage.HINGLISH -> lesson.commonMistake
                                StudyLanguage.HINDI -> lesson.hindiMistake.ifBlank { lesson.commonMistake }
                                StudyLanguage.ENGLISH -> lesson.englishMistake.ifBlank { lesson.commonMistake }
                            }
                            Text(
                                text = mistakeTitle,
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = ErrorRose
                            )
                            Text(
                                text = mistakeBody,
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color(0xFF881337)
                            )
                        }
                    }
                }
            }

            // Shortcut Trick
            item {
                Surface(
                    modifier = Modifier
                        .widthIn(max = 680.dp)
                        .fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f))
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Icon(Icons.Rounded.Lightbulb, null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(22.dp))
                        Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                            val shortcutTitle = when (selectedLanguage) {
                                StudyLanguage.HINGLISH -> "SHORTCUT TRICK"
                                StudyLanguage.HINDI -> "शॉर्टकट ट्रिक"
                                StudyLanguage.ENGLISH -> "EXAM SHORTCUT"
                            }
                            val shortcutBody = when (selectedLanguage) {
                                StudyLanguage.HINGLISH -> lesson.shortcutTrick
                                StudyLanguage.HINDI -> lesson.hindiShortcut.ifBlank { lesson.shortcutTrick }
                                StudyLanguage.ENGLISH -> lesson.englishShortcut.ifBlank { lesson.shortcutTrick }
                            }
                            Text(
                                text = shortcutTitle,
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = shortcutBody,
                                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        }
                    }
                }
            }

            // Worked Examples Section (10 Solved Examples)
            if (lesson.workedExamples.isNotEmpty()) {
                item {
                    Column(
                        modifier = Modifier
                            .widthIn(max = 680.dp)
                            .fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = when (selectedLanguage) {
                                StudyLanguage.HINGLISH -> "Solved Examples (${lesson.workedExamples.size} Examples)"
                                StudyLanguage.HINDI -> "हल किए गए उदाहरण (${lesson.workedExamples.size} प्रश्न)"
                                StudyLanguage.ENGLISH -> "Practice Solved Examples (${lesson.workedExamples.size})"
                            },
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        lesson.workedExamples.forEachIndexed { idx, ex ->
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(16.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                border = BorderStroke(1.dp, HalwaAmber.copy(alpha = 0.28f))
                            ) {
                                Column(
                                    modifier = Modifier.padding(14.dp),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .size(26.dp)
                                                .clip(CircleShape)
                                                .background(HalwaAmber.copy(alpha = 0.16f)),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Text(
                                                text = "${idx + 1}",
                                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                                color = HalwaAmber
                                            )
                                        }
                                        Text(
                                            text = ex.title,
                                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                    Surface(
                                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
                                        shape = RoundedCornerShape(10.dp),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Text(
                                            text = ex.detail,
                                            fontFamily = JetBrainsMonoFontFamily,
                                            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                                            modifier = Modifier.padding(10.dp)
                                        )
                                    }
                                    if (ex.hindiNote.isNotBlank() && selectedLanguage != StudyLanguage.ENGLISH) {
                                        Text(
                                            text = "💡 ${ex.hindiNote}",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Quick Check Mini-Quiz
            item {
                Column(
                    modifier = Modifier
                        .widthIn(max = 680.dp)
                        .fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = "Ab Khud Check Karo! (Mini Quiz)",
                        style = MaterialTheme.typography.titleLarge
                    )
                    lesson.miniQuiz.forEach { q ->
                        val picked = selectedMiniAnswers[q.id]
                        Card(
                            shape = RoundedCornerShape(18.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(q.question, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))
                                q.options.forEachIndexed { optIdx, opt ->
                                    val isChosen = picked == optIdx
                                    val isRight = optIdx == q.correctIndex
                                    val bg = when {
                                        picked == null -> MaterialTheme.colorScheme.surfaceVariant
                                        isRight -> SuccessGreenTint
                                        isChosen && !isRight -> ErrorRoseTint
                                        else -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                                    }
                                    Surface(
                                        color = bg,
                                        shape = RoundedCornerShape(12.dp),
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clickable(enabled = picked == null) {
                                                selectedMiniAnswers[q.id] = optIdx
                                            }
                                    ) {
                                        Text(
                                            text = opt,
                                            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                                            color = when {
                                                picked != null && isRight -> SuccessGreen
                                                picked != null && isChosen && !isRight -> ErrorRose
                                                else -> MaterialTheme.colorScheme.onSurface
                                            },
                                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 12.dp)
                                        )
                                    }
                                }
                                if (picked != null) {
                                    Text(
                                        text = q.explanation,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = SuccessGreen
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Mark Mastered CTA
            item {
                Button(
                    onClick = onMarkMastered,
                    modifier = Modifier
                        .widthIn(max = 680.dp)
                        .fillMaxWidth()
                        .height(54.dp)
                        .testTag("halwa_mark_mastered_btn"),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isCompleted) SuccessGreen else HalwaAmber
                    )
                ) {
                    Icon(Icons.Rounded.CheckCircle, null, modifier = Modifier.size(20.dp))
                    Spacer(Modifier.size(8.dp))
                    Text(if (isCompleted) "Halwa Ban Gaya! ✓" else "Samajh Aa Gaya! (+30 XP)")
                }
            }

            item { Spacer(Modifier.height(14.dp)) }
        }
    }
}

package com.example.ui.screens

import androidx.activity.compose.BackHandler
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.WarningAmber
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.GrammarChapter
import com.example.data.StudyLanguage
import com.example.data.SubjectId
import com.example.data.content.StudyContentCatalog
import com.example.ui.components.LanguageSwitcherBar
import com.example.ui.components.VideoLectureButton
import com.example.ui.theme.EnglishAccent
import com.example.ui.theme.EnglishTint
import com.example.ui.theme.ErrorRose
import com.example.ui.theme.ErrorRoseTint
import com.example.ui.theme.HalwaAmber
import com.example.ui.theme.HalwaCream
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.OnHalwaCream

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EnglishGrammarLabScreen(
    selectedLanguage: StudyLanguage,
    onSelectLanguage: (StudyLanguage) -> Unit,
    onBack: () -> Unit,
    onOpenChapter: (String) -> Unit,
    onStartEnglishQuiz: () -> Unit
) {
    BackHandler(onBack = onBack)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("English Grammar Lab", style = MaterialTheme.typography.headlineSmall) },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("grammar_lab_back")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background)
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(innerPadding),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            item {
                Card(
                    modifier = Modifier
                        .widthIn(max = 680.dp)
                        .fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = EnglishAccent)
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "8 FULL CHAPTERS • 96 SOLVED EXAMPLES",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = Color.White.copy(alpha = 0.85f)
                        )
                        Text(
                            text = "Poora Grammar — Aasan Bhasha Mein!",
                            style = MaterialTheme.typography.headlineSmall,
                            color = Color.White
                        )
                        Text(
                            text = "Har chapter alag se Hinglish, हिंदी aur English mein — 12 solved examples + video classes!",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.White.copy(alpha = 0.9f)
                        )
                        Button(
                            onClick = onStartEnglishQuiz,
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color.White, contentColor = EnglishAccent),
                            modifier = Modifier.height(48.dp)
                        ) {
                            Icon(Icons.Rounded.Quiz, null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.size(6.dp))
                            Text("English Grammar Quiz Khelo")
                        }
                    }
                }
            }

            item {
                LanguageSwitcherBar(
                    selected = selectedLanguage,
                    onSelect = onSelectLanguage,
                    modifier = Modifier.widthIn(max = 680.dp)
                )
            }

            items(StudyContentCatalog.allGrammarChapters, key = { it.id }) { ch ->
                Card(
                    modifier = Modifier
                        .widthIn(max = 680.dp)
                        .fillMaxWidth()
                        .testTag("grammar_card_${ch.id}")
                        .clickable { onOpenChapter(ch.id) },
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.2.dp, EnglishAccent.copy(alpha = 0.25f))
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .background(EnglishTint),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "G${ch.number}",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                color = EnglishAccent
                            )
                        }
                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                            Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                                Surface(color = EnglishAccent.copy(alpha = 0.14f), shape = RoundedCornerShape(6.dp)) {
                                    Text(
                                        text = ch.badge,
                                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                        color = EnglishAccent,
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                    )
                                }
                                Text("${ch.examples.size} examples", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            Text(ch.title, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))
                            Text(ch.subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Surface(color = EnglishTint, shape = CircleShape) {
                            Icon(
                                Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = "Open grammar chapter",
                                tint = EnglishAccent,
                                modifier = Modifier.padding(8.dp).size(18.dp)
                            )
                        }
                    }
                }
            }

            item { Spacer(Modifier.height(14.dp)) }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GrammarChapterDetailScreen(
    chapter: GrammarChapter,
    selectedLanguage: StudyLanguage,
    onSelectLanguage: (StudyLanguage) -> Unit,
    onBack: () -> Unit,
    onStartQuiz: (SubjectId) -> Unit
) {
    BackHandler(onBack = onBack)

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(chapter.title, style = MaterialTheme.typography.titleLarge)
                        Text("Grammar Ch ${chapter.number} • ${selectedLanguage.label}", style = MaterialTheme.typography.labelSmall, color = EnglishAccent)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("grammar_detail_back")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background)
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
            // 3-Language Switcher (Hinglish | हिंदी | English)
            item {
                LanguageSwitcherBar(
                    selected = selectedLanguage,
                    onSelect = onSelectLanguage,
                    modifier = Modifier.widthIn(max = 680.dp)
                )
            }

            // Intro Explanation in Selected Language
            item {
                Card(
                    modifier = Modifier.widthIn(max = 680.dp).fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = EnglishTint),
                    border = BorderStroke(1.dp, EnglishAccent.copy(alpha = 0.35f))
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            Icon(Icons.Rounded.MenuBook, null, tint = EnglishAccent, modifier = Modifier.size(18.dp))
                            Text(
                                text = when (selectedLanguage) {
                                    StudyLanguage.HINGLISH -> "ASAAN SAMAJH (HINGLISH)"
                                    StudyLanguage.HINDI -> "सरल समझ (हिंदी में)"
                                    StudyLanguage.ENGLISH -> "CONCEPT OVERVIEW (ENGLISH)"
                                },
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = EnglishAccent
                            )
                        }
                        Text(
                            text = chapter.intro.get(selectedLanguage),
                            style = MaterialTheme.typography.bodyLarge,
                            color = Color(0xFF2E1065)
                        )
                    }
                }
            }

            // Video Class Button
            item {
                VideoLectureButton(
                    title = "Watch ${chapter.title} Video Class",
                    query = chapter.videoSearchQuery,
                    modifier = Modifier.widthIn(max = 680.dp)
                )
            }

            // Rules Section
            item {
                Text(
                    text = when (selectedLanguage) {
                        StudyLanguage.HINGLISH -> "Rules & Formulas (${chapter.rules.size})"
                        StudyLanguage.HINDI -> "मुख्य नियम व सूत्र (${chapter.rules.size})"
                        StudyLanguage.ENGLISH -> "Core Rules & Formulas (${chapter.rules.size})"
                    },
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.widthIn(max = 680.dp).fillMaxWidth()
                )
            }

            items(chapter.rules) { rule ->
                Card(
                    modifier = Modifier.widthIn(max = 680.dp).fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(7.dp)) {
                        Text(rule.ruleTitle, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = EnglishAccent)
                        Surface(color = EnglishTint, shape = RoundedCornerShape(8.dp), modifier = Modifier.fillMaxWidth()) {
                            Text(
                                text = rule.formula,
                                fontFamily = JetBrainsMonoFontFamily,
                                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                                color = Color(0xFF4C1D95),
                                modifier = Modifier.padding(10.dp)
                            )
                        }
                        Text(
                            text = when (selectedLanguage) {
                                StudyLanguage.HINGLISH -> rule.hinglish
                                StudyLanguage.HINDI -> rule.hindi
                                StudyLanguage.ENGLISH -> rule.english
                            },
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }

            // 12 Examples Section
            item {
                Text(
                    text = when (selectedLanguage) {
                        StudyLanguage.HINGLISH -> "Solved Examples (${chapter.examples.size} Examples)"
                        StudyLanguage.HINDI -> "हल सहित उदाहरण (${chapter.examples.size} उदाहरण)"
                        StudyLanguage.ENGLISH -> "Worked Examples (${chapter.examples.size})"
                    },
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.widthIn(max = 680.dp).fillMaxWidth()
                )
            }

            items(chapter.examples) { ex ->
                Surface(
                    modifier = Modifier.widthIn(max = 680.dp).fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(modifier = Modifier.padding(13.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = ex.sentence,
                            style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.SemiBold),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = when (selectedLanguage) {
                                StudyLanguage.HINGLISH -> ex.explanationHinglish
                                StudyLanguage.HINDI -> ex.explanationHindi
                                StudyLanguage.ENGLISH -> ex.explanationEnglish
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = EnglishAccent
                        )
                    }
                }
            }

            // Common Mistake
            item {
                Surface(
                    modifier = Modifier.widthIn(max = 680.dp).fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    color = ErrorRoseTint,
                    border = BorderStroke(1.dp, ErrorRose.copy(alpha = 0.3f))
                ) {
                    Row(modifier = Modifier.padding(14.dp), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Icon(Icons.Rounded.WarningAmber, null, tint = ErrorRose, modifier = Modifier.size(20.dp))
                        Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                            Text("COMMON MISTAKE", style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = ErrorRose)
                            Text(chapter.commonMistake.get(selectedLanguage), style = MaterialTheme.typography.bodyMedium, color = Color(0xFF881337))
                        }
                    }
                }
            }

            // Memory Hack
            item {
                Surface(
                    modifier = Modifier.widthIn(max = 680.dp).fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    color = HalwaCream,
                    border = BorderStroke(1.dp, HalwaAmber.copy(alpha = 0.45f))
                ) {
                    Row(modifier = Modifier.padding(14.dp), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Icon(Icons.Rounded.Lightbulb, null, tint = HalwaAmber, modifier = Modifier.size(20.dp))
                        Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                            Text("MEMORY HACK", style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = HalwaAmber)
                            Text(chapter.memoryHack.get(selectedLanguage), style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold), color = OnHalwaCream)
                        }
                    }
                }
            }

            item {
                Button(
                    onClick = { onStartQuiz(SubjectId.ENGLISH) },
                    modifier = Modifier.widthIn(max = 680.dp).fillMaxWidth().height(52.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = EnglishAccent)
                ) {
                    Icon(Icons.Rounded.Quiz, null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.size(8.dp))
                    Text("English Grammar Quiz Practice")
                }
            }

            item { Spacer(Modifier.height(14.dp)) }
        }
    }
}

package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.Replay
import androidx.compose.material.icons.rounded.Shuffle
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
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
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.QuizQuestion
import com.example.data.SubjectId
import com.example.data.content.StudyContentCatalog
import com.example.ui.StudyUiState
import com.example.ui.components.adaptiveTint
import com.example.ui.components.icon
import com.example.ui.theme.ErrorRose
import com.example.ui.theme.ErrorRoseTint
import com.example.ui.theme.HalwaAmber
import com.example.ui.theme.HalwaCream
import com.example.ui.theme.IndigoPrimary
import com.example.ui.theme.OnHalwaCream
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SuccessGreenTint

@Composable
fun QuizHubScreen(
    uiState: StudyUiState,
    onStartQuiz: (SubjectId?) -> Unit,
    onResetDeck: (SubjectId?) -> Unit = {},
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            Column(
                modifier = Modifier
                    .widthIn(max = 680.dp)
                    .fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(3.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                        Text(
                            text = "Quiz Test Center",
                            style = MaterialTheme.typography.displaySmall,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Text(
                            text = "${StudyContentCatalog.allQuizzes.size} total Qs — pehle naye sawal, bina repeat ke!",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    if (uiState.seenQuizIds.isNotEmpty()) {
                        OutlinedButton(
                            onClick = { onResetDeck(null) },
                            shape = RoundedCornerShape(12.dp),
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
                            modifier = Modifier
                                .height(48.dp)
                                .testTag("quiz_reset_all_btn")
                        ) {
                            Icon(Icons.Rounded.Replay, contentDescription = "Reset all quiz questions", modifier = Modifier.size(16.dp))
                            Spacer(Modifier.size(4.dp))
                            Text("Reset", style = MaterialTheme.typography.labelLarge)
                        }
                    }
                }
            }
        }

        // Mega Mixed Test Card
        item {
            val mixedBest = uiState.bestScorePercent("MIXED")
            Card(
                modifier = Modifier
                    .widthIn(max = 680.dp)
                    .fillMaxWidth()
                    .testTag("quiz_card_mixed")
                    .clickable { onStartQuiz(null) },
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = IndigoPrimary)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.linearGradient(
                                colors = listOf(Color(0xFF3730A3), Color(0xFF6D28D9))
                            )
                        )
                        .padding(18.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(54.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .background(Color.White.copy(alpha = 0.2f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Shuffle,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(28.dp)
                        )
                    }
                    val totalAll = StudyContentCatalog.allQuizzes.size
                    val unseenAll = uiState.unseenQuestionsCount(null)
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "ALL SUBJECTS • $unseenAll / $totalAll NAYE Qs",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = HalwaCream
                        )
                        Text(
                            text = "Mega Board Challenge",
                            style = MaterialTheme.typography.headlineSmall,
                            color = Color.White
                        )
                        Text(
                            text = if (mixedBest != null) "Best Score: $mixedBest% • Fresh 10 Qs har baar"
                            else "Bina repeat wale shuffled sawal!",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.White.copy(alpha = 0.9f)
                        )
                    }
                    Surface(color = Color.White, shape = CircleShape) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                            contentDescription = "Start mixed quiz",
                            tint = IndigoPrimary,
                            modifier = Modifier
                                .padding(10.dp)
                                .size(20.dp)
                        )
                    }
                }
            }
        }

        // Per-Subject Quiz Buttons
        items(SubjectId.entries, key = { it.name }) { subject ->
            val qCount = StudyContentCatalog.quizzesFor(subject).size
            val unseen = uiState.unseenQuestionsCount(subject)
            val best = uiState.bestScorePercent(subject.name)
            val attempts = uiState.attemptsCount(subject.name)
            Card(
                modifier = Modifier
                    .widthIn(max = 680.dp)
                    .fillMaxWidth()
                    .testTag("quiz_card_${subject.name.lowercase()}")
                    .clickable { onStartQuiz(subject) },
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.2.dp, subject.accentColor.copy(alpha = 0.25f))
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
                            .size(50.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(subject.adaptiveTint()),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = subject.icon(),
                            contentDescription = null,
                            tint = subject.accentColor,
                            modifier = Modifier.size(26.dp)
                        )
                    }
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                        Text(
                            text = "${subject.title} Quiz",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Surface(
                            color = if (unseen > 0) SuccessGreenTint else HalwaCream,
                            shape = RoundedCornerShape(6.dp)
                        ) {
                            Text(
                                text = if (unseen > 0) "$unseen / $qCount Naye Qs Baaki" else "All $qCount Done • Reset Ready",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = if (unseen > 0) SuccessGreen else OnHalwaCream,
                                modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                            )
                        }
                        Text(
                            text = if (best != null) "Best: $best% ($attempts tries)"
                            else "Instant explanation + hints",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    if (unseen == 0) {
                        OutlinedButton(
                            onClick = { onResetDeck(subject) },
                            shape = RoundedCornerShape(12.dp),
                            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 8.dp),
                            modifier = Modifier.height(48.dp)
                        ) {
                            Text("Reset")
                        }
                    } else {
                        Button(
                            onClick = { onStartQuiz(subject) },
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = subject.accentColor),
                            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 10.dp),
                            modifier = Modifier.height(48.dp)
                        ) {
                            Text("Start")
                        }
                    }
                }
            }
        }

        item { Spacer(Modifier.height(10.dp)) }
    }
}

private data class WrongAnswerRecord(
    val question: QuizQuestion,
    val chosenIndex: Int
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuizPlayScreen(
    subjectId: SubjectId?,
    seenIds: Set<String>,
    onBack: () -> Unit,
    onQuizFinished: (score: Int, total: Int, answered: List<QuizQuestion>) -> Unit,
    onResetDeck: () -> Unit = {}
) {
    BackHandler(onBack = onBack)

    var replayKey by remember { mutableIntStateOf(0) }
    val batchPair = remember(subjectId, replayKey) {
        StudyContentCatalog.nextFreshQuizBatch(subjectId, seenIds, batchSize = 10)
    }
    val questions = batchPair.first
    val cycledBack = batchPair.second
    var currentIndex by remember(replayKey) { mutableIntStateOf(0) }
    var selectedOption by remember(currentIndex, replayKey) { mutableStateOf<Int?>(null) }
    var score by remember(replayKey) { mutableIntStateOf(0) }
    var streak by remember(replayKey) { mutableIntStateOf(0) }
    var showHint by remember(currentIndex, replayKey) { mutableStateOf(false) }
    var finished by remember(replayKey) { mutableStateOf(false) }
    var resultSaved by remember(replayKey) { mutableStateOf(false) }
    val wrongRecords = remember(replayKey) { mutableStateListOf<WrongAnswerRecord>() }

    val accent = subjectId?.accentColor ?: IndigoPrimary

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = subjectId?.let { "${it.title} Test" } ?: "Mega Challenge",
                        style = MaterialTheme.typography.titleLarge
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("quiz_play_back")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    if (streak >= 2 && !finished) {
                        Surface(
                            color = Color(0xFFFFEDD5),
                            shape = RoundedCornerShape(99.dp),
                            modifier = Modifier.padding(end = 12.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(3.dp)
                            ) {
                                Icon(Icons.Rounded.LocalFireDepartment, null, tint = Color(0xFFEA580C), modifier = Modifier.size(16.dp))
                                Text("$streak", style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold), color = Color(0xFFEA580C))
                            }
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background)
            )
        }
    ) { innerPadding ->
        if (finished) {
            val pct = if (questions.isNotEmpty()) ((score.toFloat() / questions.size) * 100).toInt() else 0
            val xp = (score * 10) + if (score == questions.size) 20 else 5
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.background)
                    .padding(innerPadding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                item {
                    Card(
                        modifier = Modifier
                            .widthIn(max = 620.dp)
                            .fillMaxWidth(),
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.2.dp, accent.copy(alpha = 0.3f))
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(72.dp)
                                    .clip(CircleShape)
                                    .background(HalwaCream),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.EmojiEvents,
                                    contentDescription = "Trophy",
                                    tint = HalwaAmber,
                                    modifier = Modifier.size(40.dp)
                                )
                            }
                            Text(
                                text = when {
                                    pct >= 90 -> "Topper Level!"
                                    pct >= 70 -> "Shabash! Bahut Badhiya!"
                                    pct >= 40 -> "Achhi Koshish!"
                                    else -> "Ek Baar Notes Dekho!"
                                },
                                style = MaterialTheme.typography.headlineMedium
                            )
                            Text(
                                text = "$score / ${questions.size} Correct ($pct%)",
                                style = MaterialTheme.typography.titleLarge,
                                color = accent
                            )
                            Surface(
                                color = SuccessGreenTint,
                                shape = RoundedCornerShape(99.dp)
                            ) {
                                Text(
                                    text = "+$xp XP Earned",
                                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                    color = SuccessGreen,
                                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                                )
                            }
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 8.dp),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                OutlinedButton(
                                    onClick = onBack,
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(48.dp),
                                    shape = RoundedCornerShape(14.dp)
                                ) {
                                    Text("Back")
                                }
                                Button(
                                    onClick = { replayKey++ },
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(48.dp)
                                        .testTag("quiz_replay_btn"),
                                    shape = RoundedCornerShape(14.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = accent)
                                ) {
                                    Icon(Icons.Rounded.Replay, null, modifier = Modifier.size(18.dp))
                                    Spacer(Modifier.size(6.dp))
                                    Text("Naye 10 Qs")
                                }
                            }
                            if (cycledBack) {
                                OutlinedButton(
                                    onClick = {
                                        onResetDeck()
                                        replayKey++
                                    },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(48.dp)
                                        .testTag("quiz_reset_deck_btn"),
                                    shape = RoundedCornerShape(14.dp)
                                ) {
                                    Text("Reset Deck & Restart Fresh")
                                }
                            }
                        }
                    }
                }

                if (wrongRecords.isNotEmpty()) {
                    item {
                        Text(
                            text = "Galat Wale Questions Review (${wrongRecords.size})",
                            style = MaterialTheme.typography.titleLarge,
                            modifier = Modifier
                                .widthIn(max = 620.dp)
                                .fillMaxWidth()
                        )
                    }
                    items(wrongRecords) { rec ->
                        Card(
                            modifier = Modifier
                                .widthIn(max = 620.dp)
                                .fillMaxWidth(),
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(5.dp)
                            ) {
                                Text(rec.question.question, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))
                                Text(
                                    text = "Sahi Answer: ${rec.question.options[rec.question.correctIndex]}",
                                    style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                                    color = SuccessGreen
                                )
                                Text(
                                    text = rec.question.explanation,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }
        } else {
            val q = questions[currentIndex]
            val progress = (currentIndex + 1).toFloat() / questions.size

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.background)
                    .padding(innerPadding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                item {
                    Column(
                        modifier = Modifier
                            .widthIn(max = 620.dp)
                            .fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "Question ${currentIndex + 1} of ${questions.size}",
                                style = MaterialTheme.typography.labelLarge,
                                color = accent
                            )
                            Text(
                                text = "Score: $score",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        LinearProgressIndicator(
                            progress = { progress },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp)
                                .clip(RoundedCornerShape(99.dp)),
                            color = accent,
                            trackColor = accent.copy(alpha = 0.16f)
                        )
                        if (cycledBack) {
                            Surface(
                                color = HalwaCream,
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = "Saare sawal ho gaye! Fresh shuffled round.",
                                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                        color = OnHalwaCream,
                                        modifier = Modifier.weight(1f)
                                    )
                                    androidx.compose.material3.TextButton(
                                        onClick = {
                                            onResetDeck()
                                            replayKey++
                                        },
                                        modifier = Modifier.height(48.dp)
                                    ) {
                                        Text(
                                            text = "Reset",
                                            style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                            color = HalwaAmber
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // Question Card
                item {
                    Card(
                        modifier = Modifier
                            .widthIn(max = 620.dp)
                            .fillMaxWidth(),
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Surface(
                                color = q.subjectId.adaptiveTint(),
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Text(
                                    text = q.subjectId.title,
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                    color = q.subjectId.accentColor,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                )
                            }
                            Text(
                                text = q.question,
                                style = MaterialTheme.typography.headlineSmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            if (selectedOption == null) {
                                OutlinedButton(
                                    onClick = { showHint = !showHint },
                                    shape = RoundedCornerShape(10.dp),
                                    modifier = Modifier.height(48.dp)
                                ) {
                                    Icon(Icons.Rounded.Lightbulb, null, tint = HalwaAmber, modifier = Modifier.size(16.dp))
                                    Spacer(Modifier.size(6.dp))
                                    Text(if (showHint) "Hint Chhupao" else "Ek Hint Do")
                                }
                                AnimatedVisibility(visible = showHint) {
                                    Surface(
                                        color = HalwaCream,
                                        shape = RoundedCornerShape(12.dp),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Text(
                                            text = "Hint: ${q.hint}",
                                            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                                            color = OnHalwaCream,
                                            modifier = Modifier.padding(12.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // Options
                item {
                    Column(
                        modifier = Modifier
                            .widthIn(max = 620.dp)
                            .fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        q.options.forEachIndexed { idx, opt ->
                            val isSelected = selectedOption == idx
                            val isCorrect = idx == q.correctIndex
                            val answered = selectedOption != null
                            val bg = when {
                                !answered -> MaterialTheme.colorScheme.surface
                                isCorrect -> SuccessGreenTint
                                isSelected && !isCorrect -> ErrorRoseTint
                                else -> MaterialTheme.colorScheme.surface.copy(alpha = 0.6f)
                            }
                            val borderColor = when {
                                !answered -> MaterialTheme.colorScheme.outline
                                isCorrect -> SuccessGreen
                                isSelected && !isCorrect -> ErrorRose
                                else -> MaterialTheme.colorScheme.outlineVariant
                            }
                            Surface(
                                shape = RoundedCornerShape(16.dp),
                                color = bg,
                                border = BorderStroke(1.4.dp, borderColor),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("quiz_option_$idx")
                                    .clickable(enabled = !answered) {
                                        selectedOption = idx
                                        if (idx == q.correctIndex) {
                                            score++
                                            streak++
                                        } else {
                                            streak = 0
                                            wrongRecords.add(WrongAnswerRecord(q, idx))
                                        }
                                    }
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 15.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(30.dp)
                                            .clip(CircleShape)
                                            .background(borderColor.copy(alpha = 0.16f)),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        when {
                                            answered && isCorrect -> Icon(Icons.Rounded.CheckCircle, null, tint = SuccessGreen, modifier = Modifier.size(18.dp))
                                            answered && isSelected && !isCorrect -> Icon(Icons.Rounded.Close, null, tint = ErrorRose, modifier = Modifier.size(18.dp))
                                            else -> Text(
                                                text = ('A' + idx).toString(),
                                                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                                color = MaterialTheme.colorScheme.onSurface
                                            )
                                        }
                                    }
                                    Text(
                                        text = opt,
                                        style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Medium),
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                        }
                    }
                }

                // Instant Explanation & Next Button
                if (selectedOption != null) {
                    item {
                        val gotRight = selectedOption == q.correctIndex
                        Surface(
                            modifier = Modifier
                                .widthIn(max = 620.dp)
                                .fillMaxWidth(),
                            shape = RoundedCornerShape(16.dp),
                            color = if (gotRight) SuccessGreenTint else HalwaCream
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Icon(
                                        Icons.Rounded.AutoAwesome,
                                        null,
                                        tint = if (gotRight) SuccessGreen else HalwaAmber,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Text(
                                        text = if (gotRight) "Ekdum Sahi!" else "Koi Baat Nahi, Seekh Lo!",
                                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                        color = if (gotRight) SuccessGreen else OnHalwaCream
                                    )
                                }
                                Text(
                                    text = q.explanation,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = if (gotRight) SuccessGreen else OnHalwaCream
                                )
                            }
                        }
                    }
                    item {
                        Button(
                            onClick = {
                                if (currentIndex < questions.lastIndex) {
                                    currentIndex++
                                } else {
                                    finished = true
                                    if (!resultSaved) {
                                        resultSaved = true
                                        onQuizFinished(score, questions.size, questions)
                                    }
                                }
                            },
                            modifier = Modifier
                                .widthIn(max = 620.dp)
                                .fillMaxWidth()
                                .height(54.dp)
                                .testTag("quiz_next_btn"),
                            shape = RoundedCornerShape(16.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = accent)
                        ) {
                            Text(if (currentIndex < questions.lastIndex) "Next Question →" else "Score Dekho 🏆")
                        }
                    }
                }
            }
        }
    }
}

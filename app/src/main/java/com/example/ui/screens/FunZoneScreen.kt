package com.example.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Extension
import androidx.compose.material.icons.rounded.Flip
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Replay
import androidx.compose.material.icons.rounded.SportsEsports
import androidx.compose.material.icons.rounded.Style
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.SubjectId
import com.example.data.content.StudyContentCatalog
import com.example.ui.StudyUiState
import com.example.ui.components.LocalBannerImage
import com.example.ui.components.adaptiveTint
import com.example.ui.theme.EnglishAccent
import com.example.ui.theme.ErrorRose
import com.example.ui.theme.ErrorRoseTint
import com.example.ui.theme.HalwaAmber
import com.example.ui.theme.HalwaCream
import com.example.ui.theme.OnHalwaCream
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SuccessGreenTint

private enum class FunTab(val label: String) {
    FLASHCARDS("Flashcards"),
    MATCH("Jodi Banao"),
    TRUE_FALSE("Fast T/F"),
    TRICKS("Mind Hacks")
}

@Composable
fun FunZoneScreen(
    uiState: StudyUiState,
    onToggleFlashcardMastered: (String, Boolean) -> Unit,
    onGameWon: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    var activeTab by remember { mutableStateOf(FunTab.FLASHCARDS) }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Fun Zone Hero Banner
        item {
            Box(
                modifier = Modifier
                    .widthIn(max = 680.dp)
                    .fillMaxWidth()
                    .height(162.dp)
                    .clip(RoundedCornerShape(24.dp))
                    .testTag("fun_zone_hero")
            ) {
                LocalBannerImage(
                    resId = R.drawable.img_fun_zone,
                    contentDescription = "Fun Zone study games banner",
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.horizontalGradient(
                                colors = listOf(
                                    Color(0xEE1E1B4B),
                                    Color(0xBB4C1D95),
                                    Color(0x221E1B4B)
                                )
                            )
                        )
                )
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(18.dp),
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Surface(color = Color(0xFF7C3AED), shape = RoundedCornerShape(99.dp)) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(Icons.Rounded.SportsEsports, null, tint = Color.White, modifier = Modifier.size(13.dp))
                            Text(
                                text = "MASTI + YAAD • ${uiState.stats.funGamesWon} WINS",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = Color.White
                            )
                        }
                    }
                    Column(modifier = Modifier.fillMaxWidth(0.75f)) {
                        Text(
                            text = "Fun Revision Zone",
                            style = MaterialTheme.typography.displaySmall,
                            color = Color.White
                        )
                        Text(
                            text = "Bina bore hue important formulas aur dates yaad karo!",
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.White.copy(alpha = 0.9f)
                        )
                    }
                }
            }
        }

        // Game Selector Chips
        item {
            LazyRow(
                modifier = Modifier
                    .widthIn(max = 680.dp)
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(FunTab.entries) { tab ->
                    val icon = when (tab) {
                        FunTab.FLASHCARDS -> Icons.Rounded.Style
                        FunTab.MATCH -> Icons.Rounded.Extension
                        FunTab.TRUE_FALSE -> Icons.Rounded.Bolt
                        FunTab.TRICKS -> Icons.Rounded.Lightbulb
                    }
                    FilterChip(
                        selected = activeTab == tab,
                        onClick = { activeTab = tab },
                        label = { Text(tab.label) },
                        leadingIcon = { Icon(icon, null, modifier = Modifier.size(16.dp)) },
                        modifier = Modifier.testTag("fun_tab_${tab.name.lowercase()}")
                    )
                }
            }
        }

        item {
            Box(
                modifier = Modifier
                    .widthIn(max = 680.dp)
                    .fillMaxWidth()
            ) {
                when (activeTab) {
                    FunTab.FLASHCARDS -> FlashcardGamePanel(
                        masteredIds = uiState.masteredFlashcardIds,
                        onToggleMastered = onToggleFlashcardMastered
                    )
                    FunTab.MATCH -> MatchPairGamePanel(onGameWon = { onGameWon(25) })
                    FunTab.TRUE_FALSE -> TrueFalseLightningPanel(onFinish = { onGameWon(15) })
                    FunTab.TRICKS -> MemoryTricksPanel()
                }
            }
        }

        item { Spacer(Modifier.height(14.dp)) }
    }
}

@Composable
private fun FlashcardGamePanel(
    masteredIds: Set<String>,
    onToggleMastered: (String, Boolean) -> Unit
) {
    var filterSubject by remember { mutableStateOf<SubjectId?>(null) }
    val cards = remember(filterSubject) { StudyContentCatalog.flashcardsFor(filterSubject) }
    var cardIndex by remember(filterSubject) { mutableIntStateOf(0) }
    var flipped by remember(cardIndex, filterSubject) { mutableStateOf(false) }

    val safeIndex = cardIndex.coerceIn(0, (cards.size - 1).coerceAtLeast(0))
    val card = cards[safeIndex]
    val rotation by animateFloatAsState(
        targetValue = if (flipped) 180f else 0f,
        animationSpec = tween(380),
        label = "flashcard_flip"
    )
    val isMastered = masteredIds.contains(card.id)

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            item {
                FilterChip(
                    selected = filterSubject == null,
                    onClick = { filterSubject = null },
                    label = { Text("All") }
                )
            }
            items(SubjectId.entries) { sub ->
                FilterChip(
                    selected = filterSubject == sub,
                    onClick = { filterSubject = sub },
                    label = { Text(sub.shortCode) }
                )
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Card ${safeIndex + 1} / ${cards.size}",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = "${cards.count { masteredIds.contains(it.id) }} yaad ho gaye ★",
                style = MaterialTheme.typography.labelLarge,
                color = SuccessGreen
            )
        }

        // 3D Flip Card
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(230.dp)
                .testTag("flashcard_flip_surface")
                .graphicsLayer {
                    rotationY = rotation
                    cameraDistance = 12f * density
                }
                .clickable { flipped = !flipped },
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = if (rotation <= 90f) card.subjectId.accentColor else MaterialTheme.colorScheme.surface
            ),
            border = if (rotation > 90f) BorderStroke(2.dp, card.subjectId.accentColor) else null
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(22.dp),
                contentAlignment = Alignment.Center
            ) {
                if (rotation <= 90f) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Surface(
                            color = Color.White.copy(alpha = 0.22f),
                            shape = RoundedCornerShape(99.dp)
                        ) {
                            Text(
                                text = "${card.subjectId.title} • ${card.tag}",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = Color.White,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                        Text(
                            text = card.front,
                            style = MaterialTheme.typography.headlineMedium,
                            color = Color.White,
                            textAlign = TextAlign.Center
                        )
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(5.dp)
                        ) {
                            Icon(Icons.Rounded.Flip, null, tint = Color.White.copy(alpha = 0.85f), modifier = Modifier.size(16.dp))
                            Text(
                                text = "Tap karke answer dekho",
                                style = MaterialTheme.typography.labelMedium,
                                color = Color.White.copy(alpha = 0.85f)
                            )
                        }
                    }
                } else {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier.graphicsLayer { rotationY = 180f }
                    ) {
                        Text(
                            text = "ANSWER",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = card.subjectId.accentColor
                        )
                        Text(
                            text = card.back,
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.onSurface,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        }

        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            OutlinedButton(
                onClick = { cardIndex = if (safeIndex > 0) safeIndex - 1 else cards.lastIndex },
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp),
                shape = RoundedCornerShape(14.dp)
            ) {
                Text("← Pichhla")
            }
            Button(
                onClick = {
                    onToggleMastered(card.id, !isMastered)
                    if (!isMastered && safeIndex < cards.lastIndex) cardIndex = safeIndex + 1
                },
                modifier = Modifier
                    .weight(1.3f)
                    .height(48.dp)
                    .testTag("flashcard_master_btn"),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isMastered) SuccessGreen else card.subjectId.accentColor
                )
            ) {
                Icon(Icons.Rounded.CheckCircle, null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.size(6.dp))
                Text(if (isMastered) "Mastered!" else "Yaad Ho Gaya")
            }
            OutlinedButton(
                onClick = { cardIndex = (safeIndex + 1) % cards.size },
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp),
                shape = RoundedCornerShape(14.dp)
            ) {
                Text("Agla →")
            }
        }
    }
}

@Composable
private fun MatchPairGamePanel(onGameWon: () -> Unit) {
    var roundKey by remember { mutableIntStateOf(0) }
    val pairs = remember(roundKey) { StudyContentCatalog.allMatchPairs.shuffled().take(5) }
    val shuffledRight = remember(roundKey) { pairs.shuffled() }

    var selectedLeftId by remember(roundKey) { mutableStateOf<String?>(null) }
    var matchedIds by remember(roundKey) { mutableStateOf<Set<String>>(emptySet()) }
    var wrongFlash by remember(roundKey) { mutableStateOf<String?>(null) }
    var moves by remember(roundKey) { mutableIntStateOf(0) }
    var winReported by remember(roundKey) { mutableStateOf(false) }

    val isWon = matchedIds.size == pairs.size

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Sahi Jodi Milao! (${matchedIds.size}/${pairs.size})",
                style = MaterialTheme.typography.titleLarge
            )
            Surface(color = HalwaCream, shape = RoundedCornerShape(99.dp)) {
                Text(
                    text = "Moves: $moves",
                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                    color = OnHalwaCream,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                )
            }
        }

        if (isWon) {
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = SuccessGreenTint),
                border = BorderStroke(1.5.dp, SuccessGreen)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text("Shabash! Sab Jodi Match! 🎉", style = MaterialTheme.typography.headlineSmall, color = SuccessGreen)
                    Text("Sirf $moves moves mein jeet gaye!", style = MaterialTheme.typography.bodyMedium, color = SuccessGreen)
                    Button(
                        onClick = { roundKey++ },
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = SuccessGreen)
                    ) {
                        Icon(Icons.Rounded.Replay, null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.size(6.dp))
                        Text("Naya Round Khelo")
                    }
                }
            }
        }

        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("CONCEPT", style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = MaterialTheme.colorScheme.onSurfaceVariant)
                pairs.forEach { p ->
                    val matched = matchedIds.contains(p.id)
                    val selected = selectedLeftId == p.id
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = when {
                            matched -> SuccessGreenTint
                            selected -> MaterialTheme.colorScheme.primaryContainer
                            else -> MaterialTheme.colorScheme.surface
                        },
                        border = BorderStroke(
                            1.5.dp,
                            when {
                                matched -> SuccessGreen
                                selected -> MaterialTheme.colorScheme.primary
                                else -> MaterialTheme.colorScheme.outlineVariant
                            }
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(60.dp)
                            .clickable(enabled = !matched) {
                                selectedLeftId = p.id
                                wrongFlash = null
                            }
                    ) {
                        Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(8.dp)) {
                            Text(
                                text = p.left,
                                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                                textAlign = TextAlign.Center,
                                color = if (matched) SuccessGreen else MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }

            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("MATCH", style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = MaterialTheme.colorScheme.onSurfaceVariant)
                shuffledRight.forEach { p ->
                    val matched = matchedIds.contains(p.id)
                    val isWrong = wrongFlash == p.id
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = when {
                            matched -> SuccessGreenTint
                            isWrong -> ErrorRoseTint
                            else -> MaterialTheme.colorScheme.surface
                        },
                        border = BorderStroke(
                            1.5.dp,
                            when {
                                matched -> SuccessGreen
                                isWrong -> ErrorRose
                                else -> MaterialTheme.colorScheme.outlineVariant
                            }
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(60.dp)
                            .clickable(enabled = !matched && selectedLeftId != null) {
                                moves++
                                if (selectedLeftId == p.id) {
                                    val updated = matchedIds + p.id
                                    matchedIds = updated
                                    selectedLeftId = null
                                    wrongFlash = null
                                    if (updated.size == pairs.size && !winReported) {
                                        winReported = true
                                        onGameWon()
                                    }
                                } else {
                                    wrongFlash = p.id
                                }
                            }
                    ) {
                        Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(8.dp)) {
                            Text(
                                text = p.right,
                                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                                textAlign = TextAlign.Center,
                                color = when {
                                    matched -> SuccessGreen
                                    isWrong -> ErrorRose
                                    else -> MaterialTheme.colorScheme.onSurface
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun TrueFalseLightningPanel(onFinish: () -> Unit) {
    var roundKey by remember { mutableIntStateOf(0) }
    val items = remember(roundKey) { StudyContentCatalog.allTrueFalse.shuffled() }
    var idx by remember(roundKey) { mutableIntStateOf(0) }
    var score by remember(roundKey) { mutableIntStateOf(0) }
    var picked by remember(idx, roundKey) { mutableStateOf<Boolean?>(null) }
    var done by remember(roundKey) { mutableStateOf(false) }

    if (done) {
        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.2.dp, EnglishAccent.copy(alpha = 0.4f))
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(22.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text("Lightning Round Complete! ⚡", style = MaterialTheme.typography.headlineSmall)
                Text("Score: $score / ${items.size}", style = MaterialTheme.typography.titleLarge, color = EnglishAccent)
                Button(
                    onClick = { roundKey++ },
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = EnglishAccent)
                ) {
                    Text("Phir Se Khelo")
                }
            }
        }
    } else {
        val current = items[idx]
        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Surface(color = current.subjectId.adaptiveTint(), shape = RoundedCornerShape(8.dp)) {
                        Text(
                            text = current.subjectId.title,
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = current.subjectId.accentColor,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                    Text("${idx + 1}/${items.size} • Score $score", style = MaterialTheme.typography.labelLarge)
                }
                Text(
                    text = current.statement,
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Button(
                        onClick = {
                            if (picked == null) {
                                picked = true
                                if (current.isTrue) score++
                            }
                        },
                        modifier = Modifier
                            .weight(1f)
                            .height(52.dp),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = SuccessGreen)
                    ) {
                        Text("SACH (TRUE)")
                    }
                    Button(
                        onClick = {
                            if (picked == null) {
                                picked = false
                                if (!current.isTrue) score++
                            }
                        },
                        modifier = Modifier
                            .weight(1f)
                            .height(52.dp),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = ErrorRose)
                    ) {
                        Text("JHOOTH (FALSE)")
                    }
                }
                if (picked != null) {
                    val right = picked == current.isTrue
                    Surface(
                        color = if (right) SuccessGreenTint else HalwaCream,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "${if (right) "Sahi! " else "Oops! "}${current.funNote}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = if (right) SuccessGreen else OnHalwaCream,
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                    Button(
                        onClick = {
                            if (idx < items.lastIndex) idx++
                            else {
                                done = true
                                onFinish()
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Text(if (idx < items.lastIndex) "Next →" else "Finish (+15 XP)")
                    }
                }
            }
        }
    }
}

@Composable
private fun MemoryTricksPanel() {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text(
            text = "Ratta Nahi, Jugaad! (Top Memory Hacks)",
            style = MaterialTheme.typography.titleLarge
        )
        StudyContentCatalog.allMemoryTricks.forEach { trick ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, trick.subjectId.accentColor.copy(alpha = 0.25f))
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Surface(color = trick.subjectId.adaptiveTint(), shape = RoundedCornerShape(6.dp)) {
                            Text(
                                text = trick.subjectId.shortCode,
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = trick.subjectId.accentColor,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                        Text(
                            text = trick.title,
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                        )
                    }
                    Surface(
                        color = HalwaCream,
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = trick.trickText,
                            style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold),
                            color = OnHalwaCream,
                            modifier = Modifier.padding(10.dp)
                        )
                    }
                    Text(
                        text = trick.whatItHelps,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

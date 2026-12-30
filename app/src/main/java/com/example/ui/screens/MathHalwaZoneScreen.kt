package com.example.ui.screens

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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Calculate
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.HalwaCategory
import com.example.data.HalwaLesson
import com.example.data.content.StudyContentCatalog
import com.example.ui.StudyUiState
import com.example.ui.components.LocalBannerImage
import com.example.ui.theme.HalwaAmber
import com.example.ui.theme.HalwaCream
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.OnHalwaCream
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SuccessGreenTint
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.sqrt

@Composable
fun MathHalwaZoneScreen(
    uiState: StudyUiState,
    onOpenLesson: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var modeIndex by remember { mutableIntStateOf(0) } // 0 = Aasan Lessons, 1 = Live Halwa Solver
    var selectedCategory by remember { mutableStateOf(HalwaCategory.ALL) }

    val lessons = remember(selectedCategory) {
        if (selectedCategory == HalwaCategory.ALL) StudyContentCatalog.allHalwaLessons
        else StudyContentCatalog.allHalwaLessons.filter { it.category == selectedCategory }
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Warm Halwa Hero Banner
        item {
            Box(
                modifier = Modifier
                    .widthIn(max = 680.dp)
                    .fillMaxWidth()
                    .height(170.dp)
                    .clip(RoundedCornerShape(24.dp))
                    .testTag("math_halwa_hero")
            ) {
                LocalBannerImage(
                    resId = R.drawable.img_math_halwa,
                    contentDescription = "Math Halwa Zone banner",
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.horizontalGradient(
                                colors = listOf(
                                    Color(0xF5FEF3C7),
                                    Color(0xD9FEF3C7),
                                    Color(0x11FEF3C7)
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
                    Surface(
                        color = HalwaAmber,
                        shape = RoundedCornerShape(99.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(Icons.Rounded.AutoAwesome, null, tint = Color.White, modifier = Modifier.size(13.dp))
                            Text(
                                text = "BILKUL AASAN • DIL SE MATH",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = Color.White
                            )
                        }
                    }
                    Column(modifier = Modifier.fillMaxWidth(0.72f)) {
                        Text(
                            text = "Math Halwa Zone",
                            style = MaterialTheme.typography.displaySmall,
                            color = OnHalwaCream
                        )
                        Text(
                            text = "Jo chapter sabse darawna lagta tha, ab sabse halwa lagega!",
                            style = MaterialTheme.typography.bodyMedium,
                            color = OnHalwaCream.copy(alpha = 0.9f),
                            maxLines = 2
                        )
                    }
                }
            }
        }

        // Toggle: Lessons vs Live Step-by-Step Solver
        item {
            SingleChoiceSegmentedButtonRow(
                modifier = Modifier
                    .widthIn(max = 680.dp)
                    .fillMaxWidth()
            ) {
                SegmentedButton(
                    selected = modeIndex == 0,
                    onClick = { modeIndex = 0 },
                    shape = SegmentedButtonDefaults.itemShape(index = 0, count = 2),
                    icon = { Icon(Icons.Rounded.MenuBook, null, modifier = Modifier.size(18.dp)) },
                    modifier = Modifier.testTag("halwa_tab_lessons")
                ) {
                    Text("Aasan Lessons")
                }
                SegmentedButton(
                    selected = modeIndex == 1,
                    onClick = { modeIndex = 1 },
                    shape = SegmentedButtonDefaults.itemShape(index = 1, count = 2),
                    icon = { Icon(Icons.Rounded.Calculate, null, modifier = Modifier.size(18.dp)) },
                    modifier = Modifier.testTag("halwa_tab_solver")
                ) {
                    Text("Live Solver")
                }
            }
        }

        if (modeIndex == 0) {
            // Category filter chips
            item {
                LazyRow(
                    modifier = Modifier
                        .widthIn(max = 680.dp)
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(HalwaCategory.entries) { cat ->
                        FilterChip(
                            selected = selectedCategory == cat,
                            onClick = { selectedCategory = cat },
                            label = { Text(cat.label) }
                        )
                    }
                }
            }

            // Progress strip
            item {
                val done = uiState.completedHalwaIds.size
                val total = StudyContentCatalog.allHalwaLessons.size
                Surface(
                    modifier = Modifier
                        .widthIn(max = 680.dp)
                        .fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    color = HalwaCream.copy(alpha = 0.7f),
                    border = BorderStroke(1.dp, HalwaAmber.copy(alpha = 0.35f))
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Tumhari Halwa Progress",
                            style = MaterialTheme.typography.titleSmall,
                            color = OnHalwaCream
                        )
                        Text(
                            text = "$done / $total Mastered",
                            style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                            color = HalwaAmber
                        )
                    }
                }
            }

            items(lessons, key = { it.id }) { lesson ->
                HalwaLessonCard(
                    lesson = lesson,
                    isCompleted = uiState.completedHalwaIds.contains(lesson.id),
                    onClick = { onOpenLesson(lesson.id) },
                    modifier = Modifier
                        .widthIn(max = 680.dp)
                        .fillMaxWidth()
                )
            }
        } else {
            item {
                HalwaInteractiveSolver(
                    modifier = Modifier
                        .widthIn(max = 680.dp)
                        .fillMaxWidth()
                )
            }
        }

        item { Spacer(Modifier.height(14.dp)) }
    }
}

@Composable
private fun HalwaLessonCard(
    lesson: HalwaLesson,
    isCompleted: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .testTag("halwa_lesson_${lesson.id}")
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(
            1.2.dp,
            if (isCompleted) SuccessGreen.copy(alpha = 0.45f) else HalwaAmber.copy(alpha = 0.28f)
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(if (isCompleted) SuccessGreenTint else HalwaCream),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = if (isCompleted) Icons.Rounded.CheckCircle else Icons.Rounded.AutoAwesome,
                    contentDescription = null,
                    tint = if (isCompleted) SuccessGreen else HalwaAmber,
                    modifier = Modifier.size(24.dp)
                )
            }
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(3.dp)
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        color = HalwaAmber.copy(alpha = 0.14f),
                        shape = RoundedCornerShape(6.dp)
                    ) {
                        Text(
                            text = lesson.difficultyEasyLabel,
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = HalwaAmber,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                    Text(
                        text = lesson.chapterRef,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Text(
                    text = lesson.title,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = lesson.tagline,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Surface(color = HalwaCream, shape = CircleShape) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                    contentDescription = "Open lesson",
                    tint = HalwaAmber,
                    modifier = Modifier
                        .padding(8.dp)
                        .size(18.dp)
                )
            }
        }
    }
}

private enum class SolverTool(val label: String) {
    IDENTITY("(a+b)²"),
    HERON("Heron's Area"),
    CONE("Cone"),
    SPLIT("Factor x²+bx+c")
}

@Composable
private fun HalwaInteractiveSolver(modifier: Modifier = Modifier) {
    var selectedTool by remember { mutableStateOf(SolverTool.IDENTITY) }

    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(14.dp)) {
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(SolverTool.entries) { tool ->
                FilterChip(
                    selected = selectedTool == tool,
                    onClick = { selectedTool = tool },
                    label = { Text(tool.label) },
                    modifier = Modifier.testTag("solver_chip_${tool.name.lowercase()}")
                )
            }
        }

        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                when (selectedTool) {
                    SolverTool.IDENTITY -> IdentitySolverPanel()
                    SolverTool.HERON -> HeronSolverPanel()
                    SolverTool.CONE -> ConeSolverPanel()
                    SolverTool.SPLIT -> SplitFactorSolverPanel()
                }
            }
        }
    }
}

@Composable
private fun IdentitySolverPanel() {
    var aText by remember { mutableStateOf("10") }
    var bText by remember { mutableStateOf("3") }
    val a = aText.toDoubleOrNull()
    val b = bText.toDoubleOrNull()

    Text("Identity Magic: (a + b)² & (a − b)²", style = MaterialTheme.typography.titleLarge)
    Text(
        "Koi bhi do numbers daalo aur dekho step-by-step kaise solve hota hai!",
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant
    )
    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        OutlinedTextField(
            value = aText,
            onValueChange = { if (it.length <= 6) aText = it },
            label = { Text("a") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
            modifier = Modifier.weight(1f)
        )
        OutlinedTextField(
            value = bText,
            onValueChange = { if (it.length <= 6) bText = it },
            label = { Text("b") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
            modifier = Modifier.weight(1f)
        )
    }

    if (a != null && b != null) {
        val a2 = a * a
        val ab2 = 2 * a * b
        val b2 = b * b
        val plusTotal = a2 + ab2 + b2
        val minusTotal = a2 - ab2 + b2

        SolverStepBox(
            title = "(${fmt(a)} + ${fmt(b)})² ka Step-by-Step",
            lines = listOf(
                "Step 1: Formula = a² + 2ab + b²",
                "Step 2: ${fmt(a)}² + 2(${fmt(a)})(${fmt(b)}) + ${fmt(b)}²",
                "Step 3: ${fmt(a2)} + ${fmt(ab2)} + ${fmt(b2)}",
                "Answer: ${fmt(plusTotal)}  ✓"
            )
        )
        SolverStepBox(
            title = "(${fmt(a)} − ${fmt(b)})² ka Step-by-Step",
            lines = listOf(
                "Step 1: Formula = a² − 2ab + b²",
                "Step 2: ${fmt(a2)} − ${fmt(ab2)} + ${fmt(b2)}",
                "Answer: ${fmt(minusTotal)}  ✓"
            )
        )
    }
}

@Composable
private fun HeronSolverPanel() {
    var aText by remember { mutableStateOf("5") }
    var bText by remember { mutableStateOf("12") }
    var cText by remember { mutableStateOf("13") }
    val a = aText.toDoubleOrNull()
    val b = bText.toDoubleOrNull()
    val c = cText.toDoubleOrNull()

    Text("Heron's Formula Live Solver", style = MaterialTheme.typography.titleLarge)
    Text(
        "Triangle ki teeno sides (a, b, c) daalo — poora solution saamne aa jayega!",
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant
    )
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        OutlinedTextField(
            value = aText, onValueChange = { if (it.length <= 5) aText = it },
            label = { Text("Side a") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true, modifier = Modifier.weight(1f)
        )
        OutlinedTextField(
            value = bText, onValueChange = { if (it.length <= 5) bText = it },
            label = { Text("Side b") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true, modifier = Modifier.weight(1f)
        )
        OutlinedTextField(
            value = cText, onValueChange = { if (it.length <= 5) cText = it },
            label = { Text("Side c") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true, modifier = Modifier.weight(1f)
        )
    }

    if (a != null && b != null && c != null && a > 0 && b > 0 && c > 0) {
        if (a + b > c && b + c > a && a + c > b) {
            val s = (a + b + c) / 2.0
            val inside = s * (s - a) * (s - b) * (s - c)
            val area = sqrt(inside)
            SolverStepBox(
                title = "Bilkul Aasan Solution",
                lines = listOf(
                    "Step 1: s = (${fmt(a)} + ${fmt(b)} + ${fmt(c)}) / 2 = ${fmt(s)}",
                    "Step 2: s−a = ${fmt(s - a)},  s−b = ${fmt(s - b)},  s−c = ${fmt(s - c)}",
                    "Step 3: Area = √(${fmt(s)} × ${fmt(s - a)} × ${fmt(s - b)} × ${fmt(s - c)})",
                    "Step 4: Area = √${fmt(inside)} = ${fmt(area)} sq. units  ✓"
                )
            )
        } else {
            Surface(color = MaterialTheme.colorScheme.errorContainer, shape = RoundedCornerShape(12.dp)) {
                Text(
                    text = "Yeh valid triangle nahi ban sakta! Rule: Kisi bhi 2 sides ka sum teesri se bada hona chahiye.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onErrorContainer,
                    modifier = Modifier.padding(12.dp)
                )
            }
        }
    }
}

@Composable
private fun ConeSolverPanel() {
    var rText by remember { mutableStateOf("7") }
    var hText by remember { mutableStateOf("24") }
    val r = rText.toDoubleOrNull()
    val h = hText.toDoubleOrNull()

    Text("Cone (Birthday Cap) Solver", style = MaterialTheme.typography.titleLarge)
    Text(
        "Radius aur Height daalo — Slant height (l), CSA, TSA aur Volume turant nikalo!",
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant
    )
    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        OutlinedTextField(
            value = rText, onValueChange = { if (it.length <= 5) rText = it },
            label = { Text("Radius (r)") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true, modifier = Modifier.weight(1f)
        )
        OutlinedTextField(
            value = hText, onValueChange = { if (it.length <= 5) hText = it },
            label = { Text("Height (h)") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true, modifier = Modifier.weight(1f)
        )
    }

    if (r != null && h != null && r > 0 && h > 0) {
        val l = sqrt(r * r + h * h)
        val csa = PI * r * l
        val tsa = PI * r * (l + r)
        val vol = (1.0 / 3.0) * PI * r * r * h
        SolverStepBox(
            title = "Cone ke 4 Answers (π ≈ 3.1416)",
            lines = listOf(
                "Step 1: l = √(r² + h²) = √(${fmt(r * r)} + ${fmt(h * h)}) = ${fmt(l)}",
                "Step 2: CSA = πrl = ${fmt(csa)} sq. units",
                "Step 3: TSA = πr(l + r) = ${fmt(tsa)} sq. units",
                "Step 4: Volume = ⅓πr²h = ${fmt(vol)} cu. units  ✓"
            )
        )
    }
}

@Composable
private fun SplitFactorSolverPanel() {
    var bText by remember { mutableStateOf("7") }
    var cText by remember { mutableStateOf("12") }
    val b = bText.toIntOrNull()
    val c = cText.toIntOrNull()

    Text("Factor Finder: x² + bx + c", style = MaterialTheme.typography.titleLarge)
    Text(
        "b aur c daalo — woh 2 'magic numbers' khud mil jayenge!",
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant
    )
    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        OutlinedTextField(
            value = bText, onValueChange = { if (it.length <= 5) bText = it },
            label = { Text("b (Sum)") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true, modifier = Modifier.weight(1f)
        )
        OutlinedTextField(
            value = cText, onValueChange = { if (it.length <= 5) cText = it },
            label = { Text("c (Product)") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true, modifier = Modifier.weight(1f)
        )
    }

    if (b != null && c != null) {
        val disc = b * b - 4 * c
        val rootSq = if (disc >= 0) sqrt(disc.toDouble()) else -1.0
        val isPerfectInt = disc >= 0 && abs(rootSq - rootSq.toInt()) < 1e-9
        if (isPerfectInt) {
            val dInt = rootSq.toInt()
            if ((b + dInt) % 2 == 0 && (b - dInt) % 2 == 0) {
                val n1 = (b + dInt) / 2
                val n2 = (b - dInt) / 2
                fun term(n: Int) = if (n >= 0) "(x + $n)" else "(x − ${abs(n)})"
                SolverStepBox(
                    title = "Magic Numbers Mil Gaye! ★",
                    lines = listOf(
                        "Target: Sum = $b  |  Product = $c",
                        "Magic Pair: $n1 aur $n2",
                        "Check: $n1 + $n2 = ${n1 + n2},  $n1 × $n2 = ${n1 * n2}",
                        "Answer: ${term(n1)}${term(n2)}  ✓"
                    )
                )
            } else {
                Text("Integer split possible nahi hai — try values like b=7, c=12 or b=5, c=6!")
            }
        } else {
            Surface(color = HalwaCream, shape = RoundedCornerShape(12.dp)) {
                Text(
                    text = "Is pair ke simple whole-number factors nahi hain. Try b=9, c=20 ya b=−5, c=6!",
                    style = MaterialTheme.typography.bodySmall,
                    color = OnHalwaCream,
                    modifier = Modifier.padding(12.dp)
                )
            }
        }
    }
}

@Composable
private fun SolverStepBox(title: String, lines: List<String>) {
    Surface(
        color = HalwaCream.copy(alpha = 0.72f),
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(1.dp, HalwaAmber.copy(alpha = 0.4f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                color = HalwaAmber
            )
            lines.forEachIndexed { idx, line ->
                Text(
                    text = line,
                    fontFamily = JetBrainsMonoFontFamily,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontWeight = if (idx == lines.lastIndex) FontWeight.Bold else FontWeight.Medium
                    ),
                    color = if (idx == lines.lastIndex) SuccessGreen else OnHalwaCream
                )
            }
        }
    }
}

private fun fmt(v: Double): String {
    return if (abs(v - v.toLong()) < 1e-4) v.toLong().toString()
    else String.format("%.2f", v)
}

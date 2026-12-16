package com.valentinerutto.majibuai.ui.library

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.Image
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.valentinerutto.majibuai.ui.theme.AppBackground
import com.valentinerutto.majibuai.ui.theme.BorderLight
import com.valentinerutto.majibuai.ui.theme.MajibuShapes
import com.valentinerutto.majibuai.ui.theme.MintDark
import com.valentinerutto.majibuai.ui.theme.MintPrimary
import com.valentinerutto.majibuai.ui.theme.SurfaceSoft
import com.valentinerutto.majibuai.ui.theme.TextMuted
import com.valentinerutto.majibuai.ui.theme.TextPrimary
import com.valentinerutto.majibuai.ui.theme.TextSecondary
import com.valentinerutto.majibuai.R
import com.valentinerutto.majibuai.data.local.SavedAnswerEntity
import com.valentinerutto.majibuai.ui.SavedQuestion as SavedQuestionData
import com.valentinerutto.majibuai.ui.FlashcardsUiState
import com.valentinerutto.streammarkdowncompose.StreamingMarkdown
import com.valentinerutto.streammarkdowncompose.markdownStyle
import kotlinx.coroutines.flow.flowOf

private enum class LibrarySection {
    Flashcards,
    SavedAnswers,
}

@Composable
fun LibraryScreen(
    savedQuestions: List<SavedAnswerEntity> = emptyList(),
    onDeleteAnswer: (String) -> Unit ,
    onToggleFavorite: (String) -> Unit ,
    onGenerateFlashcards: (SavedAnswerEntity) -> Unit = {},
    flashcardsState: FlashcardsUiState = FlashcardsUiState(),
    onDismissFlashcards: () -> Unit = {},
    modifier: Modifier = Modifier,
) {


    var query by remember { mutableStateOf("") }
    // var selectedTopic by remember { mutableStateOf("All") }
    var selectedSection by remember { mutableStateOf(LibrarySection.SavedAnswers) }
    // val topics = listOf("All", "Android", "Kotlin", "AI", "Compose")
    val filteredQuestions = savedQuestions.filter { question ->


        val matchesQuery = query.isBlank() ||
            question.question.contains(query.trim(), ignoreCase = true) ||
            question.answer.contains(query.trim(), ignoreCase = true)

        // val matchesTopic = selectedTopic == "All" ||
        //     question.question.contains(selectedTopic, ignoreCase = true) ||
        //     question.answer.contains(selectedTopic, ignoreCase = true)
        // matchesQuery && matchesTopic
        matchesQuery
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(AppBackground)
            .padding(horizontal = 20.dp),
    ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Image(
                        painter = painterResource(R.drawable.ic_launcher_mascot),
                        contentDescription = "MajibuAI logo",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(32.dp)
                            .clip(CircleShape),
                    )
                    Text(
                        text = "Library",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary,
                        modifier = Modifier.padding(start = 12.dp),
                    )
                }
            }

            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                modifier = Modifier.fillMaxWidth().padding(top = 12.dp, bottom = 14.dp)
                ,
                singleLine = true,
                placeholder = { Text("Search saved questions...", color = TextMuted) },
                leadingIcon = {
                    Icon(Icons.Filled.Search, contentDescription = null, tint = TextMuted)
                },
                shape = MajibuShapes.extraLarge,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = MintPrimary,
                    unfocusedBorderColor = BorderLight,
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                ),
            )

            /*
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp, bottom = 14.dp)
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                topics.forEach { topic ->
                    val selected = selectedTopic == topic
                    FilterChip(
                        selected = selected,
                        onClick = { selectedTopic = topic },
                        label = { Text(topic) },
                        shape = MajibuShapes.large,
                        border = if (selected) null else BorderStroke(0.dp, Color.Transparent),
                        colors = androidx.compose.material3.FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MintPrimary,
                            selectedLabelColor = Color.White,
                            containerColor = SurfaceSoft,
                            labelColor = TextSecondary,
                        ),
                    )
                }
            }
            */

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                LibraryCountCard(
                    title = "Flashcards",
                    count = savedQuestions.size,
                    selected = selectedSection == LibrarySection.Flashcards,
                    onClick = { selectedSection = LibrarySection.Flashcards },
                    modifier = Modifier.weight(1f),
                )
                LibraryCountCard(
                    title = "Saved answers",
                    count = savedQuestions.size,
                    selected = selectedSection == LibrarySection.SavedAnswers,
                    onClick = { selectedSection = LibrarySection.SavedAnswers },
                    modifier = Modifier.weight(1f),
                )
            }

            when (selectedSection) {
                LibrarySection.SavedAnswers -> {
                    LazyColumn(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        items(filteredQuestions) { question ->
                            SavedQuestionCard(
                                question = question,
                                onDelete = { onDeleteAnswer(question.id) },
                                onGenerateFlashcards = { onGenerateFlashcards(question) },
                            )
                        }
                        if (filteredQuestions.isEmpty()) {
                            item {
                                Text(
                                    text = "No saved questions found",
                                    color = TextSecondary,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(top = 32.dp),
                                )
                            }
                        }
                        item { Spacer(Modifier.height(8.dp)) }
                    }
                }
                LibrarySection.Flashcards -> {
                    LazyColumn(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        items(filteredQuestions) { question ->
                            Card(
                                onClick = { onGenerateFlashcards(question) },
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(14.dp),
                                colors = CardDefaults.cardColors(containerColor = Color.White),
                                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 14.dp, vertical = 13.dp),
                                ) {
                                    Text(
                                        text = "Flashcard",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MintDark,
                                    )
                                    Text(
                                        text = question.question,
                                        style = MaterialTheme.typography.bodyMedium,
                                        fontWeight = FontWeight.Medium,
                                        color = TextPrimary,
                                        maxLines = 2,
                                        overflow = TextOverflow.Ellipsis,
                                        modifier = Modifier.padding(top = 4.dp),
                                    )
                                    Button(
                                        onClick = { onGenerateFlashcards(question) },
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(top = 10.dp),
                                    ) {
                                        Text("Generate flashcards")
                                    }
                                }
                            }
                        }
                        if (filteredQuestions.isEmpty()) {
                            item {
                                Text(
                                    text = "No flashcards available",
                                    color = TextSecondary,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(top = 32.dp),
                                )
                            }
                        }
                        item { Spacer(Modifier.height(8.dp)) }
                    }
                }
            }
    }

    if (flashcardsState.cards.isNotEmpty()) {
        FlashcardsDialog(
            state = flashcardsState,
            onDismiss = onDismissFlashcards,
        )
    }
}

@Composable
private fun SavedQuestionCard(
    question: SavedAnswerEntity,
    onDelete: () -> Unit,
    onGenerateFlashcards: () -> Unit,
)
{
    var expanded by remember(question.question, question.answer) { mutableStateOf(false) }

    Card(
        onClick = { expanded = !expanded },
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 13.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Image(
                painter = painterResource(R.drawable.ic_launcher_mascot),
                contentDescription = "MajibuAI",
                modifier = Modifier
                    .size(34.dp)
                    .clip(CircleShape),
                contentScale = ContentScale.Crop,
            )
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 10.dp, end = 8.dp),
            ) {
                Text(
                    text = question.question,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Medium,
                    color = TextPrimary,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = "Saved ${java.text.DateFormat.getDateInstance().format(java.util.Date(question.createdAt))}",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary,
                    modifier = Modifier.padding(top = 4.dp),
                )
            }
            IconButton(onClick = { expanded = !expanded }) {
                Icon(
                    imageVector = if (expanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                    contentDescription = if (expanded) "Hide answer" else "Show answer",
                    tint = MintDark,
                )
            }
            IconButton(onClick = onDelete) {
                Icon(
                    imageVector = Icons.Filled.DeleteOutline,
                    contentDescription = "Delete saved answer",
                    tint = MaterialTheme.colorScheme.error,
                )
            }
        }

        if (expanded) {
            HorizontalDivider(color = BorderLight)
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {


                Text(
                    text = "Answer",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.SemiBold,
                    color = MintDark,
                )


//

                StreamingMarkdown(
                    text = question.answer,
                )


                Button(
                    onClick = onGenerateFlashcards,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text("Generate flashcards")
                }
            }
        }
    }
}

@Composable
private fun FlashcardsDialog(
    state: FlashcardsUiState,
    onDismiss: () -> Unit,
) {
    var cardIndex by remember(state.cards) { mutableStateOf(0) }
    var showAnswer by remember(state.cards) { mutableStateOf(false) }
    val card = state.cards.getOrNull(cardIndex)

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Flashcards") },
        text = {
            when {
                card != null -> Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    Text("Card ${cardIndex + 1} of ${state.cards.size}", color = TextSecondary)
                    Card(
                        onClick = { showAnswer = !showAnswer },
                        colors = CardDefaults.cardColors(containerColor = SurfaceSoft),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(
                            modifier = Modifier.fillMaxWidth().padding(20.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            Text(if (showAnswer) "Answer" else "Question", color = MintDark,
                                style = MaterialTheme.typography.labelLarge)

                            StreamingMarkdown(
                                text = if (showAnswer) card.back else card.front,
                                style = markdownStyle().copy(
                                    body = markdownStyle().body.copy(
                                        color = TextPrimary,
                                        fontSize = 18.sp,
                                        lineHeight = 21.sp,
                                    )
                                )
                            )

                            Text("Tap card to ${if (showAnswer) "see question" else "reveal answer"}",
                                color = TextMuted, style = MaterialTheme.typography.bodySmall)
                        }
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        androidx.compose.material3.TextButton(
                            onClick = { cardIndex--; showAnswer = false },
                            enabled = cardIndex > 0,
                        ) { Text("Previous") }
                        androidx.compose.material3.TextButton(
                            onClick = { cardIndex++; showAnswer = false },
                            enabled = cardIndex < state.cards.lastIndex,
                        ) { Text("Next") }
                    }
                }
            }
        },
        confirmButton = {
            androidx.compose.material3.TextButton(onClick = onDismiss) { Text("Done") }
        },
    )
}

@Composable
private fun LibraryCountCard(
    title: String,
    count: Int,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Card(
        onClick = onClick,
        modifier = modifier,
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (selected) MintPrimary else Color.White,
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = if (selected) 2.dp else 1.dp),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 12.dp),
        ) {
            Text(
                text = count.toString(),
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = if (selected) Color.White else TextPrimary,
            )
            Text(
                text = title,
                style = MaterialTheme.typography.bodySmall,
                color = if (selected) Color.White.copy(alpha = 0.9f) else TextSecondary,
                modifier = Modifier.padding(top = 2.dp),
            )
        }
    }
}

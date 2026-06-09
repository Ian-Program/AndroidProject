package com.example.myapplicationproject.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.myapplicationproject.data.Game
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditGameScreen(
    viewModel: GameViewModel,
    gameId: Int? = null,
    onNavigateBack: () -> Unit
) {
    val scope = rememberCoroutineScope()
    var title by remember { mutableStateOf("") }
    var platform by remember { mutableStateOf("PC") }
    var rating by remember { mutableIntStateOf(3) }
    var isCompleted by remember { mutableStateOf(false) }
    var genre by remember { mutableStateOf("") }
    var notes by remember { mutableStateOf("") }

    val platforms = listOf("PC", "PlayStation", "Xbox", "Switch")
    var expanded by remember { mutableStateOf(false) }

    LaunchedEffect(gameId) {
        if (gameId != null) {
            val game = viewModel.getGameById(gameId)
            if (game != null) {
                title = game.title
                platform = game.platform
                rating = game.rating
                isCompleted = game.isCompleted
                genre = game.genre
                notes = game.notes
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (gameId == null) "Agregar Juego" else "Editar Juego") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Atrás")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                label = { Text("Título") },
                modifier = Modifier.fillMaxWidth()
            )

            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = { expanded = !expanded }
            ) {
                OutlinedTextField(
                    value = platform,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Plataforma") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                    modifier = Modifier
                        .menuAnchor()
                        .fillMaxWidth()
                )
                ExposedDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    platforms.forEach { p ->
                        DropdownMenuItem(
                            text = { Text(p) },
                            onClick = {
                                platform = p
                                expanded = false
                            }
                        )
                    }
                }
            }

            OutlinedTextField(
                value = genre,
                onValueChange = { genre = it },
                label = { Text("Género") },
                modifier = Modifier.fillMaxWidth()
            )

            Column {
                Text("Calificación", style = MaterialTheme.typography.labelLarge)
                Row {
                    repeat(5) { index ->
                        val starRating = index + 1
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = null,
                            tint = if (starRating <= rating) Color(0xFFFFD700) else Color.Gray,
                            modifier = Modifier
                                .size(40.dp)
                                .clickable { rating = starRating }
                        )
                    }
                }
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(
                    checked = isCompleted,
                    onCheckedChange = { isCompleted = it }
                )
                Text("Completado 100%")
            }

            OutlinedTextField(
                value = notes,
                onValueChange = { notes = it },
                label = { Text("Notas") },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp),
                maxLines = 5
            )

            Button(
                onClick = {
                    if (title.isNotBlank()) {
                        val game = Game(
                            id = gameId ?: 0,
                            title = title,
                            platform = platform,
                            rating = rating,
                            isCompleted = isCompleted,
                            genre = genre,
                            notes = notes
                        )
                        if (gameId == null) {
                            viewModel.insertGame(game)
                        } else {
                            viewModel.updateGame(game)
                        }
                        onNavigateBack()
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Guardar")
            }
            
            if (gameId != null) {
                TextButton(
                    onClick = {
                        val game = Game(gameId, title, platform, rating, isCompleted, genre, notes)
                        viewModel.deleteGame(game)
                        onNavigateBack()
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.textButtonColors(contentColor = MaterialTheme.colorScheme.error)
                ) {
                    Text("Eliminar Juego")
                }
            }
        }
    }
}

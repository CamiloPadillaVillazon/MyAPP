package com.example.myapplication.features.movie.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import org.koin.androidx.compose.koinViewModel
import com.example.myapplication.features.movie.domain.model.MovieModel
import com.example.myapplication.ui.theme.ThemeTokens
import com.example.myapplication.ui.theme.appBackgroundBrush
import com.example.myapplication.ui.theme.OutlineNeutral

//@Composable
//fun MovieScreen(vm: MovieViewModel = koinViewModel()) {
//    val state by vm.state.collectAsState()
//    var query by rememberSaveable { mutableStateOf("") }
//    var selected by remember { mutableStateOf<MovieModel?>(null) }
//
//    LaunchedEffect(Unit) { vm.load() }
//
//    Box(
//        modifier = Modifier
//            .fillMaxSize()
//            .background(appBackgroundBrush())
//            .systemBarsPadding()
//            .padding(12.dp)
//    ) {
//        Column(Modifier.fillMaxSize()) {
//            Text("Películas", style = MaterialTheme.typography.titleLarge,
//                color = MaterialTheme.colorScheme.primary, modifier = Modifier.padding(4.dp, 8.dp))
//
//
//
//            Spacer(Modifier.height(8.dp))
//
//            when (val s = state) {
//                is MovieViewModel.UiState.Loading -> LinearProgressIndicator(Modifier.fillMaxWidth())
//                is MovieViewModel.UiState.Error -> Text(s.msg, color = MaterialTheme.colorScheme.error, modifier = Modifier.padding(16.dp), textAlign = TextAlign.Center)
//                is MovieViewModel.UiState.Success -> MovieGrid(s.data) { selected = it }
//                else -> {}
//            }
//        }
//
//        selected?.let { MovieDetailDialog(it) { selected = null } }
//    }
//}
//
//@Composable
//private fun MovieGrid(list: List<MovieModel>, onClick: (MovieModel) -> Unit) {
//    val base = "https://image.tmdb.org/t/p/w342"
//    LazyVerticalGrid(
//        columns = GridCells.Adaptive(140.dp),
//        modifier = Modifier.fillMaxSize(),
//        contentPadding = PaddingValues(8.dp),
//        horizontalArrangement = Arrangement.spacedBy(12.dp),
//        verticalArrangement = Arrangement.spacedBy(12.dp)
//    ) {
//        items(list) { m ->
//            Card(
//                modifier = Modifier.fillMaxWidth().clickable { onClick(m) },
//                shape = RoundedCornerShape(ThemeTokens.GridRadius.dp),
//                elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
//                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
//            ) {
//                AsyncImage(
//                    model = m.posterPath?.let { base + it },
//                    contentDescription = m.title,
//                    modifier = Modifier
//                        .fillMaxWidth()
//                        .height(200.dp)
//                        .clip(RoundedCornerShape(topStart = ThemeTokens.GridRadius.dp, topEnd = ThemeTokens.GridRadius.dp)),
//                    contentScale = ContentScale.Crop
//                )
//                Text(
//                    m.title,
//                    style = MaterialTheme.typography.bodyMedium,
//                    color = MaterialTheme.colorScheme.onSurface,
//                    modifier = Modifier.padding(10.dp),
//                    maxLines = 2
//                )
//            }
//        }
//    }
//}
//
//@Composable
//private fun MovieDetailDialog(movie: MovieModel, onDismiss: () -> Unit) {
//    val base = "https://image.tmdb.org/t/p/w500"
//    AlertDialog(
//        onDismissRequest = onDismiss,
//        confirmButton = { TextButton(onClick = onDismiss) { Text("Cerrar") } },
//        title = { Text(movie.title) },
//        text = {
//            AsyncImage(
//                model = movie.posterPath?.let { base + it },
//                contentDescription = movie.title,
//                modifier = Modifier.fillMaxWidth().height(420.dp),
//                contentScale = ContentScale.Crop
//            )
//        }
//    )
//}




@Composable
fun MovieScreen(vm: MovieViewModel = koinViewModel()) {
    val state by vm.state.collectAsState()
    var selected by remember { mutableStateOf<MovieModel?>(null) }

    LaunchedEffect(Unit) { vm.load() }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .systemBarsPadding()
            .padding(12.dp)
    ) {
        Column(Modifier.fillMaxSize()) {
            // Encabezado
            Text(
                "🎬 Películas",
                style = MaterialTheme.typography.headlineSmall,
                color = Color.Red,
                modifier = Modifier.padding(vertical = 12.dp)
            )

            Spacer(Modifier.height(8.dp))

            when (val s = state) {
                is MovieViewModel.UiState.Loading ->
                    LinearProgressIndicator(
                        Modifier.fillMaxWidth(),
                        color = Color.Red
                    )

                is MovieViewModel.UiState.Error ->
                    Text(
                        s.msg,
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier.padding(16.dp),
                        textAlign = TextAlign.Center
                    )

                is MovieViewModel.UiState.Success ->
                    MovieGrid(s.data) { selected = it }

                else -> {}
            }
        }

        selected?.let { MovieDetailDialog(it) { selected = null } }
    }
}

@Composable
private fun MovieGrid(list: List<MovieModel>, onClick: (MovieModel) -> Unit) {
    val base = "https://image.tmdb.org/t/p/w342"
    LazyVerticalGrid(
        columns = GridCells.Adaptive(140.dp),
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(8.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(list) { m ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onClick(m) },
                shape = RoundedCornerShape(ThemeTokens.GridRadius.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
                colors = CardDefaults.cardColors(containerColor = Color.DarkGray)
            ) {
                Box(modifier = Modifier.fillMaxWidth()) {
                    AsyncImage(
                        model = m.posterPath?.let { base + it },
                        contentDescription = m.title,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp)
                            .clip(
                                RoundedCornerShape(
                                    topStart = ThemeTokens.GridRadius.dp,
                                    topEnd = ThemeTokens.GridRadius.dp
                                )
                            ),
                        contentScale = ContentScale.Crop
                    )


                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(60.dp)
                            .align(Alignment.BottomCenter)
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.8f))
                                )
                            )
                    )

                    Text(
                        text = m.title,
                        color = Color.White,
                        style = MaterialTheme.typography.bodyMedium,
                        maxLines = 2,
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(8.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun MovieDetailDialog(movie: MovieModel, onDismiss: () -> Unit) {
    val base = "https://image.tmdb.org/t/p/w500"
    AlertDialog(
        onDismissRequest = onDismiss,
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("Cerrar", color = Color.Red)
            }
        },
        title = {
            Text(movie.title, color = Color.White)
        },
        text = {
            AsyncImage(
                model = movie.posterPath?.let { base + it },
                contentDescription = movie.title,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(420.dp),
                contentScale = ContentScale.Crop
            )
        },
        containerColor = Color(0xFF1C1C1C),
        tonalElevation = 6.dp
    )
}
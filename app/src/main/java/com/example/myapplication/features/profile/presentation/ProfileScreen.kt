package com.example.myapplication.features.profile.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import org.koin.androidx.compose.koinViewModel
import com.example.myapplication.ui.theme.ThemeTokens
import com.example.myapplication.ui.theme.appBackgroundBrush
import com.example.myapplication.ui.theme.OutlineNeutral

@Composable
fun ProfileScreen(
    profileViewModel: ProfileViewModel = koinViewModel(),
    onGoToGithub: () -> Unit,
    onGoToMovies: () -> Unit
) {
    val state by profileViewModel.state.collectAsState()
    LaunchedEffect(Unit) { profileViewModel.showProfile() }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(appBackgroundBrush())
            .systemBarsPadding()
            .padding(16.dp)
    ) {
        when (val s = state) {
            is ProfileViewModel.ProfileUiState.Success -> {
                Column(
                    modifier = Modifier.align(Alignment.Center).widthIn(max = 420.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(18.dp)
                ) {
                    Text("Perfil", style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.primary)

                    Card(
                        shape = RoundedCornerShape(ThemeTokens.CardRadius.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        modifier = Modifier.widthIn(min = 280.dp, max = 360.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            AsyncImage(
                                model = s.profile.pathUrl,
                                contentDescription = "Foto de perfil de ${s.profile.name}",
                                modifier = Modifier.size(120.dp).clip(CircleShape),
                                contentScale = ContentScale.Crop
                            )
                            Text(s.profile.name, style = MaterialTheme.typography.titleMedium)
                            Text(s.profile.email, style = MaterialTheme.typography.bodyMedium)
                            Text(s.profile.cellphone, style = MaterialTheme.typography.bodyMedium)
                            Text(
                                s.profile.summary,
                                style = MaterialTheme.typography.bodySmall,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.padding(top = 8.dp)
                            )
                        }
                    }

                    OutlinedButton(
                        onClick = onGoToGithub,
                        modifier = Modifier.height(48.dp),
                        border = ButtonDefaults.outlinedButtonBorder.copy(width = 1.dp, brush = androidx.compose.ui.graphics.SolidColor(OutlineNeutral)),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = MaterialTheme.colorScheme.primary),
                        shape = RoundedCornerShape(28.dp)
                    ) { Text("Ir a GitHub") }

                    OutlinedButton(
                        onClick = onGoToMovies,
                        modifier = Modifier.height(48.dp),
                        border = ButtonDefaults.outlinedButtonBorder.copy(width = 1.dp, brush = androidx.compose.ui.graphics.SolidColor(OutlineNeutral)),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = MaterialTheme.colorScheme.primary),
                        shape = RoundedCornerShape(28.dp)
                    ) { Text("Ver películas") }
                }
            }
            is ProfileViewModel.ProfileUiState.Error -> {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.error),
                    modifier = Modifier.align(Alignment.Center).widthIn(min = 280.dp, max = 360.dp)
                ) {
                    Text(
                        s.message,
                        modifier = Modifier.padding(16.dp),
                        color = MaterialTheme.colorScheme.onError,
                        textAlign = TextAlign.Center
                    )
                }
            }
            ProfileViewModel.ProfileUiState.Init,
            ProfileViewModel.ProfileUiState.Loading -> {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(color = MaterialTheme.colorScheme.primary, strokeWidth = 4.dp)
                }
            }
        }
    }
}

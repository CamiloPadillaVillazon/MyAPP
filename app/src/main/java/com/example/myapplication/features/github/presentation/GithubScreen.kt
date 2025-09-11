package com.example.myapplication.features.github.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import org.koin.androidx.compose.koinViewModel
// Paleta
private object GitPalette {
    val BgTop = Color(0xFFEFFAFB)
    val BgBottom = Color(0xFFF7FBFF)
    val Cyan = Color(0xFF06B6D4)
    val CyanSoft = Color(0xFF67E8F9)
    val RedSoft = Color(0xFFFCA5A5)
}

@Composable
fun GithubScreen(
    modifier: Modifier,
    vm: GithubViewModel = koinViewModel()
) {
    var nickname by remember { mutableStateOf("") }
        val state by vm.state.collectAsState()

    // Fondo suave
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(listOf(GitPalette.BgTop, GitPalette.BgBottom))
            )
            .systemBarsPadding()
            .padding(16.dp)
    ) {
        // Contenedor centrado
        Column(
            modifier = Modifier
                .align(Alignment.Center)
                .widthIn(max = 420.dp)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(18.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Título minimalista
            Text(
                "GitHub",
                style = MaterialTheme.typography.titleLarge,
                color = GitPalette.Cyan
            )

            // Tarjeta del formulario
            Card(
                shape = RoundedCornerShape(20.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    OutlinedTextField(
                        value = nickname,
                        onValueChange = { nickname = it },
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("Nickname") },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Ascii),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = GitPalette.Cyan,
                            focusedLabelColor = GitPalette.Cyan,
                            cursorColor = GitPalette.Cyan
                        )
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center
                    ){
                        Button(
                            onClick = { vm.fetchAlias(nickname.trim()) },
                            enabled = nickname.trim().isNotEmpty(),
                            modifier = Modifier
                                .wrapContentWidth()
                                .height(48.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color.White,
                                contentColor = GitPalette.Cyan,
                                disabledContainerColor = Color.White
                            ),
                            shape = RoundedCornerShape(28.dp),
                            border = ButtonDefaults.outlinedButtonBorder.copy()
                        ) {
                            Text("Buscar")
                        }
                    }
                }
            }

            // Estado
            when (val st = state) {
                GithubViewModel.GithubStateUI.Init -> {
                    InfoCard("Ingresa un nickname y presiona Buscar.")
                }
                GithubViewModel.GithubStateUI.Loading -> {
                    LinearProgressIndicator(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(6.dp),
                        color = GitPalette.Cyan,
                        trackColor = GitPalette.CyanSoft
                    )
                }
                is GithubViewModel.GithubStateUI.Error -> {
                    InfoCard(st.message, bg = GitPalette.RedSoft)
                }
                is GithubViewModel.GithubStateUI.Success -> {
                    ResultCard(
                        nick = st.github.nickname,
                        avatar = st.github.pathUrl
                    )
                }
            }
        }
    }
}

@Composable
private fun ResultCard(nick: String, avatar: String?) {
    Card(
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 10.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .padding(18.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = avatar,
                contentDescription = null,
                modifier = Modifier
                    .size(72.dp)
                    .clip(CircleShape),
                contentScale = ContentScale.Crop
            )
            Spacer(Modifier.width(16.dp))
            Column(Modifier.weight(1f)) {
                Text(nick, style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(6.dp))
                Surface(color = GitPalette.CyanSoft, shape = RoundedCornerShape(8.dp)) {
                    Text(
                        "GitHub",
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        color = Color.Black,
                        style = MaterialTheme.typography.labelMedium
                    )
                }
            }
        }
    }
}

@Composable
private fun InfoCard(text: String, bg: Color = Color(0xFFF8FAFC)) {
    Card(
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        colors = CardDefaults.cardColors(containerColor = bg),
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            text,
            modifier = Modifier.padding(16.dp),
            color = Color(0xFF0F172A),
            style = MaterialTheme.typography.bodyMedium
        )
    }
}
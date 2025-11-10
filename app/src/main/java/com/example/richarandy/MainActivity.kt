package com.example.richarandy

import android.media.MediaPlayer
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import java.time.Duration
import java.time.LocalDateTime
import java.time.ZoneId

class MainActivity : ComponentActivity() {

    private lateinit var mediaPlayer: MediaPlayer

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Música de fondo
        mediaPlayer = MediaPlayer.create(this, R.raw.tengo_ganas)
        mediaPlayer.setVolume(0.4f, 0.4f)
        mediaPlayer.isLooping = true
        mediaPlayer.start()

        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color(0xFFFFF5E1) // Fondo crema
                ) {
                    AppContent()
                }
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        mediaPlayer.release()
    }
}

@Composable
fun AppContent() {
    var showSplash by remember { mutableStateOf(true) }

    LaunchedEffect(Unit) {
        delay(3000)
        showSplash = false
    }

    if (showSplash) {
        SplashScreen()
    } else {
        CountdownScreen()
    }
}

@Composable
fun SplashScreen() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "Equipo Richarandy 💙🦋",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun CountdownScreen() {
    val start1 = LocalDateTime.of(2024, 12, 18, 0, 0)
    val start2 = LocalDateTime.of(2024, 12, 31, 0, 0)

    val now = remember { mutableStateOf(LocalDateTime.now(ZoneId.systemDefault())) }
    LaunchedEffect(Unit) {
        while (true) {
            now.value = LocalDateTime.now(ZoneId.systemDefault())
            delay(1000)
        }
    }

    val duration1 = Duration.between(start1, now.value)
    val duration2 = Duration.between(start2, now.value)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            HeartAnimation()

            CountdownItem("18-12-2024 - La promesa", duration1)
            Spacer(modifier = Modifier.height(16.dp))
            CountdownItem("31-12-2024 - El comienzo", duration2)
            Spacer(modifier = Modifier.height(32.dp))

            Text(
                text = "∞ Que estos contadores, sean como nuestro amor, con un comienzo, pero sin final",
                textAlign = TextAlign.Center,
                fontSize = 18.sp,
                modifier = Modifier.padding(12.dp)
            )
        }
    }
}


@Composable
fun CountdownItem(title: String, duration: Duration) {
    val months = duration.toDays() / 30
    val days = duration.toDays() % 30
    val hours = duration.toHours() % 24
    val minutes = duration.toMinutes() % 60
    val seconds = duration.seconds % 60

    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(title, fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
        Text(
            text = "$months meses $days días %02d:%02d:%02d".format(hours, minutes, seconds),
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun HeartAnimation() {
    val infiniteTransition = rememberInfiniteTransition()
    val alpha by infiniteTransition.animateFloat(
        initialValue = 0.3f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(2000),
            repeatMode = RepeatMode.Reverse
        )
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(60.dp)
            .alpha(alpha),
        contentAlignment = Alignment.Center
    ) {
        Text("Ecuipo Richarandy 🥺✨🦋❤️‍🩹", fontSize = 24.sp)
    }
}

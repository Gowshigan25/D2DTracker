package com.d2dtracker.presentation.ui.screens

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.d2dtracker.presentation.ui.components.AppLogo
import com.d2dtracker.presentation.ui.theme.EnterpriseGradientEnd
import com.d2dtracker.presentation.ui.theme.EnterpriseGradientStart
import kotlinx.coroutines.delay

/**
 * Landing / splash screen shown once at app launch: brand mark, name and
 * tagline on a premium gradient, then auto-advances into the main app.
 */
@Composable
fun SplashScreen(onFinished: () -> Unit) {
    val logoScale = remember { Animatable(0.6f) }
    val contentAlpha = remember { Animatable(0f) }

    LaunchedEffect(Unit) {
        logoScale.animateTo(1f, animationSpec = tween(durationMillis = 550))
        contentAlpha.animateTo(1f, animationSpec = tween(durationMillis = 450))
        delay(1100L)
        onFinished()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(EnterpriseGradientStart, EnterpriseGradientEnd)
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(32.dp)
        ) {
            AppLogo(
                size = 120.dp,
                modifier = Modifier.graphicsLayer {
                    scaleX = logoScale.value
                    scaleY = logoScale.value
                }
            )

            Spacer(modifier = Modifier.height(28.dp))

            Text(
                text = "D2D Tracker",
                fontSize = 32.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color.White.copy(alpha = contentAlpha.value),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Your Complete Life, Organized.",
                style = MaterialTheme.typography.titleMedium,
                color = Color.White.copy(alpha = contentAlpha.value * 0.85f),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(48.dp))

            CircularProgressIndicator(
                modifier = Modifier
                    .height(28.dp)
                    .graphicsLayer { alpha = contentAlpha.value },
                color = Color.White,
                strokeWidth = 2.5.dp
            )
        }

        Text(
            text = "Finance  •  Habits  •  Study  •  Journal  •  Goals  •  To-Do",
            style = MaterialTheme.typography.labelMedium,
            color = Color.White.copy(alpha = contentAlpha.value * 0.7f),
            textAlign = TextAlign.Center,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 40.dp)
        )
    }
}

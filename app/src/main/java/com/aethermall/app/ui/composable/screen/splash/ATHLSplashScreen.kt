package com.aethermall.app.ui.composable.screen.splash

import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.aethermall.app.R
import com.aethermall.app.ui.theme.DeepIndigo
import com.aethermall.app.ui.theme.IndigoMedium
import com.aethermall.app.ui.theme.TealDark
import com.aethermall.app.ui.viewmodel.GRDSHSplashVM
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.koin.androidx.compose.koinViewModel

@Composable
fun SplashScreen(
    modifier: Modifier = Modifier,
    viewModel: GRDSHSplashVM = koinViewModel(),
    onNavigateToHomeScreen: () -> Unit,
    onNavigateToOnboarding: () -> Unit,
) {
    val onboardedState by viewModel.onboardedState.collectAsStateWithLifecycle()
    var startNavigation by remember { mutableStateOf(false) }

    LaunchedEffect(startNavigation) {
        if (startNavigation) {
            delay(500)
            if (onboardedState) onNavigateToHomeScreen() else onNavigateToOnboarding()
        }
    }

    SplashContent(
        modifier = modifier,
        onAnimationFinished = { startNavigation = true }
    )
}

@Composable
fun SplashContent(
    modifier: Modifier = Modifier,
    onAnimationFinished: () -> Unit = {}
) {
    val logoScale = remember { Animatable(0f) }
    val logoAlpha = remember { Animatable(0f) }
    val textAlpha = remember { Animatable(0f) }
    val textTranslationY = remember { Animatable(50f) }
    val backgroundAlpha = remember { Animatable(0f) }

    LaunchedEffect(Unit) {
        backgroundAlpha.animateTo(1f, animationSpec = tween(800))

        launch {
            logoAlpha.animateTo(1f, animationSpec = tween(900))
        }
        launch {
            logoScale.animateTo(1.08f, animationSpec = tween(600, easing = LinearOutSlowInEasing))
            logoScale.animateTo(1.0f, animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy))
        }

        delay(450)

        launch {
            textAlpha.animateTo(1f, animationSpec = tween(1100))
        }
        launch {
            textTranslationY.animateTo(0f, animationSpec = tween(1100, easing = EaseOutQuart))
        }

        delay(1600)
        onAnimationFinished()
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(DeepIndigo),
        contentAlignment = Alignment.Center,
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .alpha(backgroundAlpha.value)
                .background(
                    Brush.verticalGradient(
                        listOf(
                            DeepIndigo,
                            IndigoMedium,
                            TealDark.copy(alpha = 0.5f)
                        )
                    )
                )
        )

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .scale(logoScale.value)
                    .alpha(logoAlpha.value)
                    .size(148.dp)
                    .clip(RoundedCornerShape(32.dp))
                    .background(Color.White.copy(alpha = 0.10f)),
                contentAlignment = Alignment.Center,
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(10.dp)
                        .background(TealDark.copy(alpha = 0.15f), RoundedCornerShape(24.dp))
                )
                Image(
                    painter = painterResource(R.drawable.icon),
                    contentDescription = "AetherMall",
                    modifier = Modifier.size(96.dp),
                    contentScale = ContentScale.Fit,
                )
            }

            Spacer(modifier = Modifier.height(36.dp))

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .graphicsLayer {
                        translationY = textTranslationY.value
                        alpha = textAlpha.value
                    }
            ) {
                Text(
                    text = "AetherMall",
                    style = MaterialTheme.typography.displaySmall.copy(
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.White
                    )
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "Curated essentials for modern living",
                    style = MaterialTheme.typography.titleSmall,
                    color = Color.White.copy(alpha = 0.65f),
                    fontWeight = FontWeight.Normal
                )
            }
        }
    }
}

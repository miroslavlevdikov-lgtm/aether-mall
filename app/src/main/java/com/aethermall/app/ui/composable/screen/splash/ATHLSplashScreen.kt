package com.aethermall.app.ui.composable.screen.splash

import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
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
import com.aethermall.app.ui.theme.GoldAccent
import com.aethermall.app.ui.theme.NavyDark
import com.aethermall.app.ui.theme.OnPrimaryLight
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
            delay(500) // Small buffer for smooth transition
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
    val textTranslationY = remember { Animatable(40f) }
    
    val backgroundBrushAlpha = remember { Animatable(0f) }

    LaunchedEffect(Unit) {
        // Initial quick background fade
        backgroundBrushAlpha.animateTo(1f, animationSpec = tween(1000))
        
        // Logo pops in
        launch {
            logoAlpha.animateTo(1f, animationSpec = tween(1000))
        }
        launch {
            logoScale.animateTo(1.1f, animationSpec = tween(700, easing = LinearOutSlowInEasing))
            logoScale.animateTo(1.0f, animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy))
        }

        delay(500) // Stagger for text

        // Text content slides and fades
        launch {
            textAlpha.animateTo(1f, animationSpec = tween(1200))
        }
        launch {
            textTranslationY.animateTo(0f, animationSpec = tween(1200, easing = EaseOutQuart))
        }

        delay(1500) // Let the user see the full screen
        onAnimationFinished()
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(NavyDark),
        contentAlignment = Alignment.Center,
    ) {
        // Animated Gradient Layer
        Box(
            modifier = Modifier
                .fillMaxSize()
                .alpha(backgroundBrushAlpha.value)
                .background(
                    Brush.verticalGradient(
                        listOf(
                            NavyDark,
                            Color(0xFF232B3B),
                            GoldAccent.copy(alpha = 0.4f)
                        )
                    )
                )
        )

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Icon Container with soft glow
            Box(
                modifier = Modifier
                    .scale(logoScale.value)
                    .alpha(logoAlpha.value)
                    .size(140.dp)
                    .clip(CircleShape)
                    .background(Color.White.copy(alpha = 0.08f)),
                contentAlignment = Alignment.Center,
            ) {
                // Secondary pulse/glow layer
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(8.dp)
                        .background(GoldAccent.copy(alpha = 0.12f), CircleShape)
                )
                
                Image(
                    painter = painterResource(R.drawable.icon),
                    contentDescription = "Guardian Goods Logo",
                    modifier = Modifier.size(95.dp),
                    contentScale = ContentScale.Fit,
                )
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            
            // Textual branding with translation
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .graphicsLayer {
                        translationY = textTranslationY.value
                        alpha = textAlpha.value
                    }
            ) {
                Text(
                    text = "Guardian Goods",
                    style = MaterialTheme.typography.displaySmall.copy(
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.White
                    )
                )
                
                Spacer(modifier = Modifier.height(12.dp))
                
                Text(
                    text = "Your Trusted General Store",
                    style = MaterialTheme.typography.titleMedium,
                    color = OnPrimaryLight.copy(alpha = 0.7f),
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}

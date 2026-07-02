package com.selectpizza.presentation.splash

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.selectpizza.R
import com.selectpizza.presentation.catalog.SheetCurve
import com.selectpizza.presentation.theme.Card
import com.selectpizza.presentation.theme.ErrorRed
import com.selectpizza.presentation.theme.SplashPeach
import com.selectpizza.presentation.theme.SplashWhite
import com.selectpizza.presentation.theme.TextMuted

@Composable
fun SplashScreen(
    state: SplashUiState,
    onSlicesFinished: () -> Unit,
    onPanelShown: () -> Unit,
) {
    val bg = if (state.phase == SplashPhase.SLICES && !state.panelVisible) SplashWhite else SplashPeach
    val fadeOut = remember { Animatable(1f) }
    val panelIn = remember { Animatable(0f) }
    val screenAlpha = remember { Animatable(1f) }

    LaunchedEffect(state.slicesFinished) {
        if (state.slicesFinished) {
            fadeOut.animateTo(0f, tween(350))
            panelIn.animateTo(1f, tween(500))
            onPanelShown()
        }
    }

    LaunchedEffect(state.phase, state.dataReady, state.error) {
        if (state.phase == SplashPhase.WAIT && state.dataReady && state.error == null) {
            screenAlpha.animateTo(0f, tween(400))
        }
    }

    val screenH = LocalConfiguration.current.screenHeightDp.dp

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(bg)
            .graphicsLayer { alpha = screenAlpha.value },
    ) {
        if (!state.slicesFinished) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .graphicsLayer { alpha = fadeOut.value },
                contentAlignment = Alignment.Center,
            ) {
                PizzaAssemblyAnimation(
                    imageUrl = state.imageUrl,
                    onFinished = onSlicesFinished,
                )
            }
        }

        if (state.panelVisible) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .graphicsLayer {
                        alpha = panelIn.value
                        translationY = (1f - panelIn.value) * 40f
                    },
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(screenH * 0.58f)
                        .background(SplashPeach),
                ) {
                    SheetCurve(
                        modifier = Modifier.align(Alignment.BottomCenter),
                        fill = SplashPeach,
                        flip = true,
                    )
                }
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Card),
                )
            }
        }

        if (state.phase == SplashPhase.WAIT && !state.dataReady && state.error == null) {
            Text(
                text = stringResource(R.string.loading),
                color = TextMuted,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 48.dp),
            )
        }

        state.error?.let { msg ->
            Text(
                text = msg,
                color = ErrorRed,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(horizontal = 24.dp, vertical = 48.dp),
            )
        }
    }
}

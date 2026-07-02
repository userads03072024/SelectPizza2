package com.selectpizza.presentation.splash

enum class SplashPhase {
    SLICES,
    WAIT,
}

data class SplashUiState(
    val phase: SplashPhase = SplashPhase.SLICES,
    val slicesFinished: Boolean = false,
    val panelVisible: Boolean = false,
    val imageUrl: String? = null,
    val dataReady: Boolean = false,
    val error: String? = null,
)

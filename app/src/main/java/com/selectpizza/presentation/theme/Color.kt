package com.selectpizza.presentation.theme

import androidx.compose.ui.graphics.Color

val Background = Color(0xFFF8EBE3)
val SplashWhite = Color(0xFFFFFFFF)
val SplashPeach = Color(0xFFF7E8DE)
val Card = Color(0xFFFFFFFF)
val TextPrimary = Color(0xFF111111)
val TextSecondary = Color(0xFF555555)
val TextMuted = Color(0xFFB0B0B0)
val AddButton = Color(0xFF6FD4FA)
val SizeActive = Color(0xFF000000)
val SizeInactive = Color(0xFFFFFFFF)
val IconButton = Color(0xFFFFFFFF)
val QtyBg = Color(0xFFF3E4DA)
val ErrorRed = Color(0xFFE53935)

object PizzaScale {
    fun forSize(size: com.selectpizza.domain.model.PizzaSize): Float = when (size) {
        com.selectpizza.domain.model.PizzaSize.S -> 0.52f
        com.selectpizza.domain.model.PizzaSize.M -> 0.7f
        com.selectpizza.domain.model.PizzaSize.L -> 0.88f
    }
}

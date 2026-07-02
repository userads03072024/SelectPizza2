package com.selectpizza.presentation.splash

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage

private const val SLICES = 8
private const val PIZZA_DP = 240

@Composable
fun PizzaAssemblyAnimation(
    imageUrl: String?,
    onFinished: () -> Unit,
) {
    if (imageUrl == null) return

    val progress = remember { List(SLICES) { Animatable(0f) } }

    LaunchedEffect(imageUrl) {
        progress.forEach { it.snapTo(0f) }
        progress.forEachIndexed { i, anim ->
            if (i > 0) kotlinx.coroutines.delay(i * 120L)
            anim.animateTo(1f, tween(220))
        }
        kotlinx.coroutines.delay(400)
        onFinished()
    }

    Box(modifier = Modifier.size(PIZZA_DP.dp)) {
        repeat(SLICES) { i ->
            SliceWedge(
                url = imageUrl,
                index = i,
                alpha = progress[i].value,
            )
        }
    }
}

@Composable
private fun SliceWedge(
    url: String,
    index: Int,
    alpha: Float,
) {
    val step = 360f / SLICES
    val rotation = 90f + index * step

    val clip = remember(index) {
        androidx.compose.foundation.shape.GenericShape { size, _ ->
            val cx = size.width / 2f
            val cy = size.height / 2f
            val r = size.minDimension / 2f
            moveTo(cx, cy)
            arcTo(
                rect = androidx.compose.ui.geometry.Rect(cx - r, cy - r, cx + r, cy + r),
                startAngleDegrees = rotation - step / 2f,
                sweepAngleDegrees = step - 3f,
                forceMoveTo = false,
            )
            close()
        }
    }

    Box(
        modifier = Modifier
            .size(PIZZA_DP.dp)
            .graphicsLayer {
                this.alpha = alpha
                scaleX = 0.92f + alpha * 0.08f
                scaleY = 0.92f + alpha * 0.08f
            }
            .clip(clip),
    ) {
        AsyncImage(
            model = url,
            contentDescription = null,
            modifier = Modifier
                .size(PIZZA_DP.dp)
                .graphicsLayer {
                    transformOrigin = TransformOrigin.Center
                    rotationZ = rotation - step / 2f
                },
            contentScale = ContentScale.Crop,
        )
    }
}

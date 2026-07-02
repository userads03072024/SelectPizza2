package com.selectpizza.presentation.catalog

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.selectpizza.R

@Composable
fun BananaForScale(modifier: Modifier = Modifier) {
    val text = stringResource(R.string.banana_for_scale)
    val density = LocalDensity.current

    Column(
        modifier = modifier
            .width(112.dp)
            .height(62.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Canvas(modifier = Modifier.size(width = 112.dp, height = 22.dp)) {
            val path = android.graphics.Path().apply {
                moveTo(6.dp.toPx(), 18.dp.toPx())
                quadTo(size.width / 2f, 4.dp.toPx(), size.width - 6.dp.toPx(), 18.dp.toPx())
            }
            drawIntoCanvas { canvas ->
                val paint = android.graphics.Paint().apply {
                    color = android.graphics.Color.parseColor("#111111")
                    textSize = with(density) { 9.5.sp.toPx() }
                    isAntiAlias = true
                    textAlign = android.graphics.Paint.Align.CENTER
                }
                canvas.nativeCanvas.drawTextOnPath(text, path, 0f, -2f, paint)
            }
        }
        Image(
            painter = painterResource(R.drawable.banana),
            contentDescription = null,
            modifier = Modifier
                .size(width = 88.dp, height = 38.dp)
                .offset(y = (-2).dp),
        )
    }
}

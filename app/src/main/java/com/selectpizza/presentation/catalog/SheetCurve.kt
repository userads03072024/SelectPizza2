package com.selectpizza.presentation.catalog

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.unit.dp
import com.selectpizza.presentation.theme.Layout

@Composable
fun SheetCurve(
    modifier: Modifier = Modifier,
    fill: Color,
    flip: Boolean = false,
) {
    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height(Layout.curveHeight),
    ) {
        val path = Path()
        if (flip) {
            path.moveTo(0f, 0f)
            path.lineTo(size.width, 0f)
            path.lineTo(size.width, size.height)
            path.quadraticBezierTo(size.width / 2f, size.height + 18f, 0f, size.height)
            path.close()
        } else {
            path.moveTo(0f, size.height)
            path.quadraticBezierTo(size.width / 2f, 0f, size.width, size.height)
            path.lineTo(size.width, size.height)
            path.lineTo(0f, size.height)
            path.close()
        }
        drawPath(path, fill)
    }
}

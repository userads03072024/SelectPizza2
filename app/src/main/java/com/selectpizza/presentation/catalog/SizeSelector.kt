package com.selectpizza.presentation.catalog

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.selectpizza.domain.model.PizzaSize
import com.selectpizza.presentation.theme.Card
import com.selectpizza.presentation.theme.Layout
import com.selectpizza.presentation.theme.SizeActive
import com.selectpizza.presentation.theme.SizeInactive
import com.selectpizza.presentation.theme.TextPrimary

private val sizes = listOf(PizzaSize.S, PizzaSize.M, PizzaSize.L)

@Composable
fun SizeSelector(
    selected: PizzaSize,
    onSelect: (PizzaSize) -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(Layout.sizeBlockHeight)
            .padding(bottom = 4.dp),
        horizontalArrangement = Arrangement.Center,
    ) {
        sizes.forEach { size ->
            val active = size == selected
            Box(
                modifier = Modifier.size(width = Layout.sizeColumnWidth, height = Layout.sizeBlockHeight),
            ) {
                if (active) {
                    Box(
                        modifier = Modifier.align(Alignment.TopCenter),
                        contentAlignment = Alignment.TopCenter,
                    ) {
                        BananaForScale()
                    }
                }

                Box(
                    modifier = Modifier
                        .align(Alignment.TopCenter)
                        .offset(y = if (active) Layout.sizeActiveTop else 0.dp)
                        .size(if (active) Layout.sizeActive else Layout.sizeInactive)
                        .shadow(if (active) 0.dp else 2.dp, CircleShape)
                        .background(if (active) SizeActive else SizeInactive, CircleShape)
                        .clickable { onSelect(size) },
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = size.label,
                        color = if (active) Card else TextPrimary,
                        fontWeight = if (active) FontWeight.Bold else FontWeight.SemiBold,
                        fontSize = 16.sp,
                    )
                }
            }
        }
    }
}

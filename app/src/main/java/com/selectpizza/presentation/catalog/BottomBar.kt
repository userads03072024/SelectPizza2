package com.selectpizza.presentation.catalog

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.selectpizza.R
import com.selectpizza.presentation.theme.AddButton
import com.selectpizza.presentation.theme.Card
import com.selectpizza.presentation.theme.Layout
import com.selectpizza.presentation.theme.QtyBg
import com.selectpizza.presentation.theme.TextPrimary
import java.util.Locale

@Composable
fun BottomBar(
    qty: Int,
    total: Double,
    onMinus: () -> Unit,
    onPlus: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Card)
            .padding(horizontal = Layout.pad)
            .padding(top = 12.dp, bottom = 4.dp)
            .navigationBarsPadding(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(18.dp),
            modifier = Modifier.weight(1f),
        ) {
            Row(
                modifier = Modifier
                    .background(QtyBg, RoundedCornerShape(999.dp))
                    .padding(horizontal = 8.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                QtyButton(label = "−", enabled = qty > 1, onClick = onMinus)
                Text(
                    text = qty.toString(),
                    fontWeight = FontWeight.Bold,
                    fontSize = 17.sp,
                    color = TextPrimary,
                    modifier = Modifier.padding(horizontal = 2.dp),
                )
                QtyButton(label = "+", enabled = true, onClick = onPlus)
            }
            Text(
                text = String.format(Locale.US, "$%.2f", total),
                fontWeight = FontWeight.Bold,
                fontSize = 24.sp,
                letterSpacing = (-0.5).sp,
                color = TextPrimary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }

        Box(
            modifier = Modifier
                .height(54.dp)
                .background(AddButton, RoundedCornerShape(28.dp))
                .clickable { }
                .padding(horizontal = 36.dp),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = stringResource(R.string.add),
                color = Card,
                fontWeight = FontWeight.Bold,
                fontSize = 17.sp,
            )
        }
    }
}

@Composable
private fun QtyButton(
    label: String,
    enabled: Boolean,
    onClick: () -> Unit,
) {
    Box(
        modifier = Modifier
            .size(34.dp)
            .shadow(1.dp, CircleShape)
            .background(Card, CircleShape)
            .clickable(enabled = enabled, onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = label,
            fontSize = 20.sp,
            lineHeight = 22.sp,
            color = TextPrimary.copy(alpha = if (enabled) 1f else 0.4f),
        )
    }
}

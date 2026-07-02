package com.selectpizza.presentation.catalog

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.selectpizza.domain.model.PizzaSize
import com.selectpizza.presentation.theme.Background
import com.selectpizza.presentation.theme.Card
import com.selectpizza.presentation.theme.Layout
import com.selectpizza.presentation.theme.TextSecondary

@Composable
fun CatalogScreen(
    state: CatalogUiState,
    onPageChanged: (Int) -> Unit,
    onSizeSelected: (PizzaSize) -> Unit,
    onIncrease: () -> Unit,
    onDecrease: () -> Unit,
) {
    val pizza = state.current ?: return
    val screenH = LocalConfiguration.current.screenHeightDp
    val heroH = (screenH * 0.56f).dp

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .height(heroH),
        ) {
            CatalogHeader(title = pizza.name)
            PizzaCarousel(
                pizzas = state.pizzas,
                size = state.currentSize,
                page = state.selectedIndex,
                onPageChanged = onPageChanged,
                modifier = Modifier.weight(1f),
            )
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .offset(y = (-Layout.sheetOverlap)),
        ) {
            SheetCurve(fill = Card)

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Card)
                    .offset(y = (-28).dp),
            ) {
                SizeSelector(
                    selected = state.currentSize,
                    onSelect = onSizeSelected,
                )

                Text(
                    text = pizza.description,
                    color = TextSecondary,
                    fontSize = 15.sp,
                    lineHeight = 23.sp,
                    fontWeight = FontWeight.Normal,
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = Layout.pad)
                        .padding(top = 16.dp, bottom = 12.dp),
                )

                BottomBar(
                    qty = state.currentQty,
                    total = state.totalPrice,
                    onMinus = onDecrease,
                    onPlus = onIncrease,
                )
            }
        }
    }
}

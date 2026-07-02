package com.selectpizza.presentation.catalog

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PageSize
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.dp
import com.selectpizza.domain.model.Pizza
import com.selectpizza.domain.model.PizzaSize
import com.selectpizza.presentation.theme.PizzaScale

@Composable
fun PizzaCarousel(
    pizzas: List<Pizza>,
    size: PizzaSize,
    page: Int,
    onPageChanged: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    val screenW = LocalConfiguration.current.screenWidthDp
    val pageW = (screenW * 0.62f).dp
    val sidePad = ((screenW * 0.19f)).dp

    val scale by animateFloatAsState(
        targetValue = PizzaScale.forSize(size),
        animationSpec = spring(dampingRatio = Spring.DampingRatioNoBouncy, stiffness = Spring.StiffnessMedium),
        label = "pizzaScale",
    )

    val pagerState = rememberPagerState(
        initialPage = page.coerceIn(0, (pizzas.size - 1).coerceAtLeast(0)),
        pageCount = { pizzas.size.coerceAtLeast(1) },
    )

    LaunchedEffect(pagerState.currentPage) {
        onPageChanged(pagerState.currentPage)
    }

    LaunchedEffect(page) {
        if (pagerState.currentPage != page) {
            pagerState.scrollToPage(page)
        }
    }

    HorizontalPager(
        state = pagerState,
        modifier = modifier.fillMaxWidth(),
        pageSize = PageSize.Fixed(pageW),
        contentPadding = PaddingValues(horizontal = sidePad),
        beyondViewportPageCount = 1,
    ) { index ->
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center,
        ) {
            ZoomablePizzaImage(
                imageUrl = pizzas[index].imageUrl,
                sizeScale = scale,
            )
        }
    }
}

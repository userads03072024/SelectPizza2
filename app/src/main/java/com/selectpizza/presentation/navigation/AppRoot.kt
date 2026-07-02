package com.selectpizza.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.selectpizza.di.AppContainer
import com.selectpizza.presentation.catalog.CatalogScreen
import com.selectpizza.presentation.catalog.CatalogViewModel
import com.selectpizza.presentation.splash.SplashPhase
import com.selectpizza.presentation.splash.SplashScreen
import com.selectpizza.presentation.splash.SplashViewModel
import kotlinx.coroutines.delay

private object Routes {
    const val SPLASH = "splash"
    const val CATALOG = "catalog"
}

@Composable
fun AppRoot(container: AppContainer) {
    val nav = rememberNavController()

    NavHost(navController = nav, startDestination = Routes.SPLASH) {
        composable(Routes.SPLASH) {
            val vm: SplashViewModel = viewModel(factory = container.splashViewModelFactory())
            val state by vm.state.collectAsStateWithLifecycle()

            LaunchedEffect(state.phase, state.dataReady, state.error) {
                if (state.phase == SplashPhase.WAIT && state.dataReady && state.error == null) {
                    delay(300)
                    nav.navigate(Routes.CATALOG) {
                        popUpTo(Routes.SPLASH) { inclusive = true }
                    }
                }
            }

            SplashScreen(
                state = state,
                onSlicesFinished = vm::onSlicesFinished,
                onPanelShown = vm::onPanelShown,
            )
        }

        composable(Routes.CATALOG) {
            val vm: CatalogViewModel = viewModel(factory = container.catalogViewModelFactory())
            val state by vm.state.collectAsStateWithLifecycle()
            CatalogScreen(
                state = state,
                onPageChanged = vm::onPageChanged,
                onSizeSelected = vm::onSizeSelected,
                onIncrease = vm::increaseQty,
                onDecrease = vm::decreaseQty,
            )
        }
    }
}

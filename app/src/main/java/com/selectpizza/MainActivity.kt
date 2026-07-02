package com.selectpizza

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.ui.platform.ComposeView
import com.selectpizza.presentation.navigation.AppRoot
import com.selectpizza.presentation.theme.SelectPizzaTheme

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val container = (application as SelectPizzaApp).container
        findViewById<ComposeView>(R.id.compose_root).setContent {
            SelectPizzaTheme {
                AppRoot(container)
            }
        }
    }
}

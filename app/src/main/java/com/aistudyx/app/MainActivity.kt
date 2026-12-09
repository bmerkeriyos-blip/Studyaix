package com.aistudyx.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.aistudyx.app.ai.configureAppCheck
import com.aistudyx.app.ui.AistudyScreen
import com.aistudyx.app.ui.theme.AistudyTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Configure Firebase App Check with launch intent before any UI or Firebase operations
        configureAppCheck(this, intent)

        enableEdgeToEdge()
        setContent {
            AistudyTheme {
                AistudyScreen()
            }
        }
    }
}

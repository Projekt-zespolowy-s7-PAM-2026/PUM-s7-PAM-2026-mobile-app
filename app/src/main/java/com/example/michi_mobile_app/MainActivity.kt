package com.example.michi_mobile_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.michi_mobile_app.navigation.MichiNavHost
import com.example.michi_mobile_app.ui.theme.MichimobileappTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MichimobileappTheme {
                MichiNavHost()
            }
        }
    }
}
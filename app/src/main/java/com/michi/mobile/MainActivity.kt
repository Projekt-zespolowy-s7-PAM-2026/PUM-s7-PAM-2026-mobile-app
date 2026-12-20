package com.michi.mobile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import com.michi.mobile.data.local.TokenManager
import com.michi.mobile.navigation.AppNavigation
import com.michi.mobile.ui.theme.MichiTheme
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    @Inject
    lateinit var tokenManager: TokenManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MichiTheme {
                val hasCompletedOnboarding by tokenManager.hasCompletedOnboarding.collectAsState(initial = null)
                val scope = rememberCoroutineScope()

                Surface(modifier = Modifier.fillMaxSize()) {
                    AppNavigation(
                        hasCompletedOnboarding = hasCompletedOnboarding,
                        onCompleteOnboarding = {
                            scope.launch {
                                tokenManager.setOnboardingCompleted(true)
                            }
                        },
                    )
                }
            }
        }
    }
}

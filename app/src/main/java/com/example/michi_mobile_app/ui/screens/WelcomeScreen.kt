package com.example.michi_mobile_app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.michi_mobile_app.ui.components.*
import com.example.michi_mobile_app.ui.theme.*
@Composable
fun WelcomeScreen(onLogin: () -> Unit, onRegister: () -> Unit) {
    Column(
        Modifier.fillMaxSize().background(MichiBackground).padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Spacer(Modifier.weight(1f))

        // TODO: podmienić na Image(painterResource(R.drawable.michi_logo), ...)
        Text("Michi", fontSize = 64.sp, fontWeight = FontWeight.Bold, color = MichiDark)
        Text("BEYOND JOURNEY", color = MichiDark, letterSpacing = 2.sp)

        Spacer(Modifier.height(24.dp))
        Text("Kilometry mijają, wspomnienia zostają", color = MichiDark)
        Spacer(Modifier.height(8.dp))
        Text("Paths that fade. Memories that stay.", color = MichiDark)

        Spacer(Modifier.weight(1f))
        MichiPrimaryButton("Zaloguj się", onLogin)
        Spacer(Modifier.height(12.dp))
        MichiOutlinedButton("Załóż konto", onRegister, borderColor = MichiDark)
        Spacer(Modifier.height(32.dp))
    }
}

@Preview(widthDp = 360, heightDp = 770, showBackground = true)
@Composable
fun WelcomePreview() = WelcomeScreen({}, {})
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
fun LoginScreen(onLogin: (String, String) -> Unit, onGoToRegister: () -> Unit) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(
        Modifier.fillMaxSize().background(MichiBackground)
            .verticalScroll(rememberScrollState())
            .imePadding()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Spacer(Modifier.height(96.dp)) // miejsce na przyszłe logo

        Text(
            "Witaj z powrotem wędrowcze!",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = MichiDark,
        )
        Text("Zaloguj się.", color = MichiTextMuted)

        MichiTextField(email, { email = it }, "E-mail")
        MichiTextField(password, { password = it }, "Hasło", isPassword = true)

        Text(
            "Nie pamiętasz hasła?",
            color = MichiGreen,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.align(Alignment.End),
        )

        MichiPrimaryButton("Zaloguj się", { onLogin(email, password) })
        Text("lub", Modifier.align(Alignment.CenterHorizontally), color = MichiTextMuted)
        MichiOutlinedButton("Kontynuuj z Google", { /* Google Sign-In */ })

        TextButton(onClick = onGoToRegister, modifier = Modifier.align(Alignment.CenterHorizontally)) {
            Text("Nie masz konta? Zarejestruj się", color = MichiTextMuted)
        }
    }
}

@Preview(widthDp = 360, heightDp = 770, showBackground = true)
@Composable
fun LoginPreview() = LoginScreen({ _, _ -> }, {})
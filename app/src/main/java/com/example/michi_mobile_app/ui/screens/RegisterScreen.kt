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
fun RegisterScreen(onGoToLogin: () -> Unit, onRegister: () -> Unit = {}) {
    var firstName by remember { mutableStateOf("") }
    var lastName by remember { mutableStateOf("") }
    var username by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var repeatPassword by remember { mutableStateOf("") }
    var accepted by remember { mutableStateOf(true) }

    Column(
        Modifier.fillMaxSize().background(MichiBackground)
            .verticalScroll(rememberScrollState())
            .imePadding()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Spacer(Modifier.height(48.dp))

        Text(
            "Dołącz do nas",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = MichiDark,
        )
        Text("Załóż konto i zacznij zapisywać podróże.", color = MichiTextMuted)

        MichiTextField(firstName, { firstName = it }, "Imię")
        MichiTextField(lastName, { lastName = it }, "Nazwisko")
        MichiTextField(username, { username = it }, "Nazwa użytkownika")
        MichiTextField(email, { email = it }, "E-mail")
        MichiTextField(password, { password = it }, "Hasło", isPassword = true)
        MichiTextField(repeatPassword, { repeatPassword = it }, "Powtórz hasło", isPassword = true)

        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(
                checked = accepted,
                onCheckedChange = { accepted = it },
                colors = CheckboxDefaults.colors(checkedColor = MichiBeige, checkmarkColor = MichiGreen),
            )
            Text("Akceptuję regulamin i politykę prywatności", color = MichiTextMuted, fontSize = 12.sp)
        }

        MichiPrimaryButton("Utwórz konto", onRegister)
        MichiOutlinedButton("Zarejestruj przez Google", { /* Google Sign-In */ })

        TextButton(onClick = onGoToLogin, modifier = Modifier.align(Alignment.CenterHorizontally)) {
            Text("Masz już konto? Zaloguj się", color = MichiTextMuted)
        }
    }
}

@Preview(widthDp = 360, heightDp = 770, showBackground = true)
@Composable
fun RegisterPreview() = RegisterScreen({})
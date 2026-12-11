package com.example.michi_mobile_app.ui.components

import android.annotation.SuppressLint
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.example.michi_mobile_app.ui.theme.*

@Composable
fun MichiTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    isPassword: Boolean = false,
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        placeholder = { Text(label, color = MichiTextMuted) },
        singleLine = true,
        shape = RoundedCornerShape(16.dp),
        visualTransformation = if (isPassword) PasswordVisualTransformation() else VisualTransformation.None,
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = Color.White,
            unfocusedContainerColor = Color.White,
            focusedBorderColor = MichiGreen,
            unfocusedBorderColor = MichiGreen,
        ),
        modifier = modifier.fillMaxWidth().height(56.dp),
    )
}

@Composable
fun MichiPrimaryButton(text: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Button(
        onClick = onClick,
        shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.buttonColors(containerColor = MichiBeige, contentColor = MichiDark),
        modifier = modifier.fillMaxWidth().height(52.dp),
    ) { Text(text, fontWeight = FontWeight.Bold) }
}

@Composable
fun MichiOutlinedButton(
    text: String,
    onClick: () -> Unit,
    borderColor: Color = MichiGreen,
    @SuppressLint("ModifierParameter") modifier: Modifier = Modifier,
) {
    OutlinedButton(
        onClick = onClick,
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(2.dp, borderColor),
        colors = ButtonDefaults.outlinedButtonColors(contentColor = borderColor),
        modifier = modifier.fillMaxWidth().height(52.dp),
    ) { Text(text, fontWeight = FontWeight.Bold) }
}
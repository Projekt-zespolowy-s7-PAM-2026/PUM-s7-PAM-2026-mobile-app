package com.example.michi_mobile_app.ui.components

import androidx.compose.material3.*
import androidx.compose.runtime.*
import com.example.michi_mobile_app.ui.theme.MichiDark
import com.example.michi_mobile_app.ui.theme.MichiGreen
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MichiDatePicker(
    label: String,
    value: String,
    onDateSelected: (String) -> Unit
) {
    var showPicker by remember { mutableStateOf(false) }

    val formatter = remember {
        SimpleDateFormat("yyyy-MM-dd", Locale.ROOT).apply {
            timeZone = TimeZone.getTimeZone("UTC")
            isLenient = false
        }
    }

    MichiOutlinedButton(
        text = "$label: ${value.ifBlank { "Wybierz datę" }}",
        onClick = { showPicker = true }
    )

    if (showPicker) {
        val pickerState = rememberDatePickerState(
            initialSelectedDateMillis = runCatching {
                formatter.parse(value)?.time
            }.getOrNull()
        )

        DatePickerDialog(
            onDismissRequest = { showPicker = false },
            confirmButton = {
                TextButton(
                    enabled = pickerState.selectedDateMillis != null,
                    onClick = {
                        pickerState.selectedDateMillis?.let {
                            onDateSelected(formatter.format(Date(it)))
                        }
                        showPicker = false
                    }
                ) {
                    Text("Zatwierdź", color = MichiGreen)
                }
            },
            dismissButton = {
                TextButton(onClick = { showPicker = false }) {
                    Text("Anuluj", color = MichiDark)
                }
            }
        ) {
            DatePicker(
                state = pickerState,
                title = { Text(label) }
            )
        }
    }
}
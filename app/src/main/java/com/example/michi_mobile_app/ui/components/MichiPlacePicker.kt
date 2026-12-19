package com.example.michi_mobile_app.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.michi_mobile_app.data.TravelPlaceInput
import com.example.michi_mobile_app.data.findPlaces
import com.example.michi_mobile_app.ui.theme.*
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

@Composable
fun MichiPlacePicker(
    label: String,
    value: String,
    selected: Boolean,
    onQueryChange: (String) -> Unit,
    onSelect: (TravelPlaceInput) -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    var results by remember {
        mutableStateOf(emptyList<TravelPlaceInput>())
    }
    var loading by remember { mutableStateOf(false) }
    var message by remember { mutableStateOf<String?>(null) }

    Column(
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        MichiTextField(
            value = value,
            onValueChange = {
                results = emptyList()
                message = null
                onQueryChange(it)
            },
            label = label
        )

        MichiPrimaryButton(
            text = "Szukaj miejsca",
            onClick = {
                if (!loading && value.trim().length >= 3) {
                    val query = value.trim()

                    scope.launch {
                        loading = true
                        message = null
                        results = emptyList()

                        try {
                            results = findPlaces(context, query)

                            if (results.isEmpty()) {
                                message = "Nie znaleziono miejsca."
                            }
                        } catch (e: CancellationException) {
                            throw e
                        } catch (e: Exception) {
                            message = "Nie udało się wyszukać miejsca."
                        } finally {
                            loading = false
                        }
                    }
                }
            }
        )

        if (loading) {
            CircularProgressIndicator()
        }

        message?.let {
            Text(it, color = MaterialTheme.colorScheme.error)
        }

        results.forEach { place ->
            TextButton(
                onClick = {
                    onSelect(place)
                    results = emptyList()
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    "${place.name} (${place.countryCode}) " +
                            "${place.latitude}, ${place.longitude}",
                    color = MichiGreen
                )
            }
        }

        if (selected) {
            Text("✓ Miejsce wybrane", color = MichiGreen)
        }
    }
}
package com.example.michi_mobile_app.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.michi_mobile_app.ui.theme.*
import com.mapbox.geojson.Point

@Composable
fun MichiMapDialog(
    title: String,
    pins: List<Point>,
    lines: List<List<Point>> = emptyList(),
    onDismiss: () -> Unit,
    onPointSelected: ((Point) -> Unit)? = null
) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(
            usePlatformDefaultWidth = false
        )
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            Surface(
                color = MichiBeige,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleLarge,
                        modifier = Modifier.weight(1f)
                    )

                    TextButton(onClick = onDismiss) {
                        Text("Zamknij")
                    }
                }
            }

            MichiMap(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                pins = pins,
                lines = lines,
                onPointSelected = onPointSelected
            )

            if (onPointSelected != null) {
                Text(
                    text = "Dotknij mapy, aby wybrać punkt.",
                    modifier = Modifier.padding(16.dp),
                    color = MichiDark
                )
            }
        }
    }
}
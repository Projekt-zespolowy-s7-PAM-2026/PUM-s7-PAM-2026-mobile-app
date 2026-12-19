package com.example.michi_mobile_app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.michi_mobile_app.data.*
import com.example.michi_mobile_app.ui.components.*
import com.example.michi_mobile_app.ui.theme.*
import com.mapbox.geojson.Point

@Composable
fun TripDetailsScreen(
    trip: Travel,
    onBack: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    var confirmDelete by remember { mutableStateOf(false) }
    var showMap by remember { mutableStateOf(false) }

    val segments = trip.data.routeSegments.sortedBy { it.order }

    val lines = segments.map { segment ->
        val geometryPoints = segment.routeGeometry?.coordinates
            ?.filter { it.size >= 2 }
            ?.map { coordinate ->
                Point.fromLngLat(coordinate[0], coordinate[1])
            }
            .orEmpty()

        if (geometryPoints.size >= 2) {
            geometryPoints
        } else {
            listOf(
                Point.fromLngLat(
                    segment.start.longitude,
                    segment.start.latitude
                ),
                Point.fromLngLat(
                    segment.destination.longitude,
                    segment.destination.latitude
                )
            )
        }
    }

    val pins = segments.flatMap { segment ->
        listOf(
            Point.fromLngLat(
                segment.start.longitude,
                segment.start.latitude
            ),
            Point.fromLngLat(
                segment.destination.longitude,
                segment.destination.latitude
            )
        )
    }.distinctBy { it.longitude() to it.latitude() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MichiBackground)
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        MichiOutlinedButton(
            text = "← Wróć",
            onClick = onBack
        )

        Text(
            text = trip.data.title,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = MichiDark
        )

        Text(
            text = "Mapa podróży",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = MichiDark
        )

        if (pins.isNotEmpty()) {
            MichiMap(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp)
                    .clip(RoundedCornerShape(20.dp)),
                pins = pins,
                lines = lines
            )

            MichiOutlinedButton(
                text = "Otwórz mapę na pełnym ekranie",
                onClick = { showMap = true }
            )
        } else {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MichiBeige
                )
            ) {
                Text(
                    text = "Brak etapów do wyświetlenia na mapie.",
                    modifier = Modifier.padding(20.dp),
                    color = MichiTextMuted
                )
            }
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = MichiBeige
            )
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = "Termin podróży",
                    fontWeight = FontWeight.Bold,
                    color = MichiDark
                )

                Text(
                    text = "${trip.data.startDate} – ${trip.data.endDate}",
                    color = MichiDark
                )

                trip.data.description
                    ?.takeIf { it.isNotBlank() }
                    ?.let { description ->
                        Text(
                            text = "Opis",
                            fontWeight = FontWeight.Bold,
                            color = MichiDark
                        )

                        Text(
                            text = description,
                            color = MichiDark
                        )
                    }

                Text(
                    text = "Widoczność",
                    fontWeight = FontWeight.Bold,
                    color = MichiDark
                )

                Text(
                    text = when (trip.data.visibilityStatus) {
                        Visibility.Private -> "Prywatna"
                        Visibility.Friends -> "Znajomi"
                        Visibility.Public -> "Publiczna"
                    },
                    color = MichiTextMuted
                )

                Text(
                    text = "Łączny dystans: ${trip.totalDistanceKm.toInt()} km",
                    fontWeight = FontWeight.Bold,
                    color = MichiGreen
                )
            }
        }

        Text(
            text = "Etapy podróży",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = MichiDark
        )

        if (segments.isEmpty()) {
            Text(
                text = "Brak etapów podróży.",
                color = MichiTextMuted
            )
        }

        segments.forEach { segment ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MichiBeige
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "Etap ${segment.order}",
                        fontWeight = FontWeight.Bold,
                        color = MichiGreen
                    )

                    Text(
                        text = "${segment.start.name} → ${segment.destination.name}",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MichiDark
                    )

                    Text(
                        text = transportLabel(segment.transport),
                        color = MichiTextMuted
                    )

                    Text(
                        text = "${segment.distanceKm.toInt()} km",
                        color = MichiGreen,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        MichiPrimaryButton(
            text = "Edytuj podróż",
            onClick = onEdit
        )

        MichiOutlinedButton(
            text = "Usuń podróż",
            onClick = { confirmDelete = true },
            borderColor = MaterialTheme.colorScheme.error
        )

        Spacer(modifier = Modifier.height(16.dp))
    }

    if (showMap) {
        MichiMapDialog(
            title = trip.data.title,
            pins = pins,
            lines = lines,
            onDismiss = { showMap = false }
        )
    }

    if (confirmDelete) {
        AlertDialog(
            onDismissRequest = { confirmDelete = false },
            title = {
                Text("Usunąć podróż?")
            },
            text = {
                Text("Czy na pewno chcesz usunąć tę podróż?")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        confirmDelete = false
                        onDelete()
                    }
                ) {
                    Text(
                        text = "Usuń",
                        color = MaterialTheme.colorScheme.error
                    )
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { confirmDelete = false }
                ) {
                    Text("Anuluj")
                }
            }
        )
    }
}

fun transportLabel(type: TransportType): String = when (type) {
    TransportType.Car -> "Samochód"
    TransportType.Plane -> "Samolot"
    TransportType.Train -> "Pociąg"
}
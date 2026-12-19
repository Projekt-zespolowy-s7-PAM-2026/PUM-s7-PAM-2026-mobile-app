package com.example.michi_mobile_app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.michi_mobile_app.data.Travel
import com.example.michi_mobile_app.data.Visibility
import com.example.michi_mobile_app.ui.components.MichiPrimaryButton
import com.example.michi_mobile_app.ui.theme.*

@Composable
fun TripsScreen(
    trips: List<Travel>,
    onAdd: () -> Unit,
    onOpen: (Int) -> Unit
) {
    var search by remember { mutableStateOf("") }

    val filtered = trips.filter {
        it.data.title.contains(search, ignoreCase = true)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MichiBackground)
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Moje podróże",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = MichiDark
        )

        Text(
            text = "Twoje zapisane wyprawy",
            color = MichiTextMuted
        )

        OutlinedTextField(
            value = search,
            onValueChange = { search = it },
            placeholder = {
                Text("Szukaj podróży")
            },
            singleLine = true,
            shape = RoundedCornerShape(16.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                focusedBorderColor = MichiGreen,
                unfocusedBorderColor = MichiGreen
            ),
            modifier = Modifier.fillMaxWidth()
        )

        MichiPrimaryButton(
            text = "+ Dodaj podróż",
            onClick = onAdd
        )

        if (filtered.isEmpty()) {
            Text(
                text = "Brak podróży do wyświetlenia.",
                color = MichiTextMuted
            )
        }

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(bottom = 16.dp)
        ) {
            items(
                items = filtered,
                key = { it.id }
            ) { trip ->
                TripCard(
                    trip = trip,
                    onClick = { onOpen(trip.id) }
                )
            }
        }
    }
}

@Composable
private fun TripCard(
    trip: Travel,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = MichiBeige
        )
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = trip.data.title,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = MichiDark
            )

            Text(
                text = "${trip.data.startDate} – ${trip.data.endDate}",
                color = MichiTextMuted
            )

            Text(
                text = "${trip.totalDistanceKm.toInt()} km",
                fontWeight = FontWeight.Bold,
                color = MichiGreen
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
                text = "Zobacz szczegóły →",
                color = MichiGreen,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
package com.example.michi_mobile_app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.michi_mobile_app.data.*
import com.example.michi_mobile_app.ui.components.*
import com.example.michi_mobile_app.ui.theme.*
import java.text.SimpleDateFormat
import java.util.Locale

private data class SegmentDraft(
    val transport: TransportType = TransportType.Train,
    val startName: String = "",
    val startLongitude: String = "",
    val startLatitude: String = "",
    val startCountry: String = "PL",
    val endName: String = "",
    val endLongitude: String = "",
    val endLatitude: String = "",
    val endCountry: String = "PL",
    val distance: String = "",
    val geometry: RouteGeometryInput? = null
)

private fun RouteSegmentInput.toDraft() = SegmentDraft(
    transport = transport,
    startName = start.name,
    startLongitude = start.longitude.toString(),
    startLatitude = start.latitude.toString(),
    startCountry = start.countryCode,
    endName = destination.name,
    endLongitude = destination.longitude.toString(),
    endLatitude = destination.latitude.toString(),
    endCountry = destination.countryCode,
    distance = distanceKm.toString(),
    geometry = routeGeometry
)

private fun String.toNumber(): Double? =
    replace(',', '.').toDoubleOrNull()?.takeIf { it.isFinite() }

private fun validDate(value: String): Boolean {
    if (!Regex("""\d{4}-\d{2}-\d{2}""").matches(value)) return false

    val format = SimpleDateFormat("yyyy-MM-dd", Locale.ROOT)
    format.isLenient = false

    return try {
        format.parse(value)
        true
    } catch (_: Exception) {
        false
    }
}

private fun SegmentDraft.toInput(order: Int): RouteSegmentInput? {
    val slon = startLongitude.toNumber() ?: return null
    val slat = startLatitude.toNumber() ?: return null
    val elon = endLongitude.toNumber() ?: return null
    val elat = endLatitude.toNumber() ?: return null
    val km = distance.toNumber() ?: return null

    if (startName.isBlank() || endName.isBlank()) return null
    if (startCountry.trim().length != 2) return null
    if (endCountry.trim().length != 2) return null
    if (slon !in -180.0..180.0 || elon !in -180.0..180.0) return null
    if (slat !in -90.0..90.0 || elat !in -90.0..90.0) return null
    if (km < 0) return null

    return RouteSegmentInput(
        order = order,
        transport = transport,
        start = TravelPlaceInput(
            name = startName.trim(),
            longitude = slon,
            latitude = slat,
            countryCode = startCountry.trim().uppercase()
        ),
        destination = TravelPlaceInput(
            name = endName.trim(),
            longitude = elon,
            latitude = elat,
            countryCode = endCountry.trim().uppercase()
        ),
        distanceKm = km,
        routeGeometry = geometry
    )
}

@Composable
fun TripFormScreen(
    initial: TravelWriteRequest? = null,
    onBack: () -> Unit,
    onSave: (TravelWriteRequest) -> Unit
) {
    var title by remember { mutableStateOf(initial?.title.orEmpty()) }
    var description by remember {
        mutableStateOf(initial?.description.orEmpty())
    }
    var startDate by remember { mutableStateOf(initial?.startDate.orEmpty()) }
    var endDate by remember { mutableStateOf(initial?.endDate.orEmpty()) }
    var visibility by remember {
        mutableStateOf(initial?.visibilityStatus ?: Visibility.Private)
    }

    val segments = remember {
        mutableStateListOf<SegmentDraft>().apply {
            addAll(initial?.routeSegments?.map { it.toDraft() }.orEmpty())
        }
    }

    var error by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MichiBackground)
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        MichiOutlinedButton("← Wróć", onBack)

        Text(
            text = if (initial == null) "Nowa podróż" else "Edytuj podróż",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = MichiDark
        )

        MichiTextField(
            title,
            { title = it },
            "Tytuł podróży"
        )

        MichiTextField(
            description,
            { description = it },
            "Opis podróży"
        )

        MichiDatePicker(
            label = "Data rozpoczęcia",
            value = startDate,
            onDateSelected = { startDate = it }
        )

        MichiDatePicker(
            label = "Data zakończenia",
            value = endDate,
            onDateSelected = { endDate = it }
        )

        Text(
            "Widoczność",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = MichiDark
        )

        Visibility.values().forEach { option ->
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = visibility == option,
                    onClick = { visibility = option }
                )

                Text(
                    text = when (option) {
                        Visibility.Private -> "Prywatna"
                        Visibility.Friends -> "Znajomi"
                        Visibility.Public -> "Publiczna"
                    },
                    color = MichiDark
                )
            }
        }

        Text(
            "Etapy podróży",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = MichiDark
        )

        segments.forEachIndexed { index, segment ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MichiBeige
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        "Etap ${index + 1}",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MichiDark
                    )

                    TransportType.values().forEach { type ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(
                                selected = segment.transport == type,
                                onClick = {
                                    segments[index] = segment.copy(
                                        transport = type,
                                        geometry = null
                                    )
                                }
                            )

                            Text(
                                transportLabel(type),
                                color = MichiDark
                            )
                        }
                    }

                    MichiPlacePicker(
                        label = "Miejsce startowe",
                        value = segment.startName,
                        selected = segment.startLongitude.isNotBlank(),
                        onQueryChange = {
                            segments[index] = segments[index].copy(
                                startName = it,
                                startLongitude = "",
                                startLatitude = "",
                                startCountry = "",
                                distance = "",
                                geometry = null
                            )
                        },
                        onSelect = { place ->
                            segments[index] = segments[index].copy(
                                startName = place.name,
                                startLongitude = place.longitude.toString(),
                                startLatitude = place.latitude.toString(),
                                startCountry = place.countryCode,
                                distance = "",
                                geometry = null
                            )
                        }
                    )

                    MichiPlacePicker(
                        label = "Miejsce docelowe",
                        value = segment.endName,
                        selected = segment.endLongitude.isNotBlank(),
                        onQueryChange = {
                            segments[index] = segments[index].copy(
                                endName = it,
                                endLongitude = "",
                                endLatitude = "",
                                endCountry = "",
                                distance = "",
                                geometry = null
                            )
                        },
                        onSelect = { place ->
                            segments[index] = segments[index].copy(
                                endName = place.name,
                                endLongitude = place.longitude.toString(),
                                endLatitude = place.latitude.toString(),
                                endCountry = place.countryCode,
                                distance = "",
                                geometry = null
                            )
                        }
                    )

                    MichiTextField(
                        segment.distance,
                        {
                            segments[index] = segment.copy(distance = it)
                        },
                        "Dystans w km"
                    )

                    MichiOutlinedButton(
                        text = "Usuń etap",
                        onClick = { segments.removeAt(index) },
                        borderColor = MaterialTheme.colorScheme.error
                    )
                }
            }
        }

        MichiOutlinedButton(
            text = "+ Dodaj etap",
            onClick = { segments.add(SegmentDraft()) }
        )

        error?.let {
            Text(
                text = it,
                color = MaterialTheme.colorScheme.error
            )
        }

        MichiPrimaryButton(
            text = "Zapisz podróż",
            onClick = save@{
                error = null

                if (title.isBlank() || title.trim().length > 200) {
                    error = "Podaj tytuł do 200 znaków."
                    return@save
                }

                if (description.length > 5000) {
                    error = "Opis może mieć maksymalnie 5000 znaków."
                    return@save
                }

                if (!validDate(startDate) || !validDate(endDate) ||
                    endDate < startDate
                ) {
                    error = "Podaj poprawny termin podróży."
                    return@save
                }

                val inputs = segments.mapIndexed { index, draft ->
                    draft.toInput(index + 1)
                }

                if (inputs.any { it == null }) {
                    error = "Sprawdź dane i współrzędne etapów."
                    return@save
                }

                onSave(
                    TravelWriteRequest(
                        title = title.trim(),
                        description = description.trim().ifEmpty { null },
                        startDate = startDate,
                        endDate = endDate,
                        visibilityStatus = visibility,
                        routeSegments = inputs.filterNotNull()
                    )
                )
            }
        )
    }
}
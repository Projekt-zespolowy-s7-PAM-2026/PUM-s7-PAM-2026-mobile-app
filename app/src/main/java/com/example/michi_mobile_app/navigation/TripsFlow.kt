package com.example.michi_mobile_app.navigation

import androidx.activity.compose.BackHandler
import androidx.compose.runtime.*
import com.example.michi_mobile_app.data.*
import com.example.michi_mobile_app.ui.screens.*

@Composable
fun TripsFlow() {
    val trips = remember {
        mutableStateListOf<Travel>().apply {
            addAll(mockTrips())
        }
    }

    var screen by remember { mutableStateOf("list") }
    var selectedId by remember { mutableStateOf<Int?>(null) }

    val selected = trips.find { it.id == selectedId }

    fun goBack() {
        screen = when (screen) {
            "edit" -> "details"
            else -> "list"
        }
    }

    BackHandler(enabled = screen != "list") {
        goBack()
    }

    when (screen) {
        "list" -> {
            TripsScreen(
                trips = trips,
                onAdd = {
                    selectedId = null
                    screen = "add"
                },
                onOpen = { id ->
                    selectedId = id
                    screen = "details"
                }
            )
        }

        "details" -> {
            if (selected != null) {
                TripDetailsScreen(
                    trip = selected,
                    onBack = {
                        screen = "list"
                    },
                    onEdit = {
                        screen = "edit"
                    },
                    onDelete = {
                        trips.removeAll { it.id == selected.id }
                        selectedId = null
                        screen = "list"
                    }
                )
            }
        }

        "add", "edit" -> {
            val editing = screen == "edit"

            TripFormScreen(
                initial = if (editing) selected?.data else null,
                onBack = {
                    goBack()
                },
                onSave = { request ->
                    if (editing && selected != null) {
                        val index = trips.indexOfFirst {
                            it.id == selected.id
                        }

                        if (index >= 0) {
                            trips[index] = selected.copy(data = request)
                        }

                        screen = "details"
                    } else {
                        val nextId =
                            (trips.maxOfOrNull { it.id } ?: 0) + 1

                        trips.add(
                            Travel(
                                id = nextId,
                                data = request
                            )
                        )

                        screen = "list"
                    }
                }
            )
        }
    }
}
package com.example.michi_mobile_app.data

enum class Visibility {
    Private,
    Friends,
    Public
}

enum class TransportType {
    Car,
    Plane,
    Train
}

data class TravelPlaceInput(
    val name: String,
    val longitude: Double,
    val latitude: Double,
    val countryCode: String
)

data class RouteGeometryInput(
    val type: String = "LineString",
    val coordinates: List<List<Double>>
)

data class RouteSegmentInput(
    val order: Int,
    val transport: TransportType,
    val start: TravelPlaceInput,
    val destination: TravelPlaceInput,
    val distanceKm: Double,
    val routeGeometry: RouteGeometryInput? = null
)

data class TravelWriteRequest(
    val title: String,
    val description: String?,
    val startDate: String,
    val endDate: String,
    val visibilityStatus: Visibility,
    val routeSegments: List<RouteSegmentInput>
)

data class Travel(
    val id: Int,
    val data: TravelWriteRequest
) {
    val totalDistanceKm: Double
        get() = data.routeSegments.sumOf { it.distanceKm }
}
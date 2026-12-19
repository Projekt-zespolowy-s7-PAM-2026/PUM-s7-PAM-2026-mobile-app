package com.example.michi_mobile_app.data

fun mockTrips(): List<Travel> = listOf(
    Travel(
        id = 1,
        data = TravelWriteRequest(
            title = "Weekend w Krakowie",
            description = "Zwiedzanie Starego Miasta",
            startDate = "2026-07-10",
            endDate = "2026-07-12",
            visibilityStatus = Visibility.Public,
            routeSegments = listOf(
                RouteSegmentInput(
                    order = 1,
                    transport = TransportType.Train,
                    start = TravelPlaceInput(
                        name = "Warszawa",
                        longitude = 21.0122,
                        latitude = 52.2297,
                        countryCode = "PL"
                    ),
                    destination = TravelPlaceInput(
                        name = "Kraków",
                        longitude = 19.9445,
                        latitude = 50.0647,
                        countryCode = "PL"
                    ),
                    distanceKm = 252.0
                )
            )
        )
    ),
    Travel(
        id = 2,
        data = TravelWriteRequest(
            title = "Wyjazd do Berlina",
            description = "Weekend w Berlinie",
            startDate = "2026-08-03",
            endDate = "2026-08-08",
            visibilityStatus = Visibility.Private,
            routeSegments = listOf(
                RouteSegmentInput(
                    order = 1,
                    transport = TransportType.Car,
                    start = TravelPlaceInput(
                        name = "Poznań",
                        longitude = 16.9252,
                        latitude = 52.4064,
                        countryCode = "PL"
                    ),
                    destination = TravelPlaceInput(
                        name = "Berlin",
                        longitude = 13.4050,
                        latitude = 52.5200,
                        countryCode = "DE"
                    ),
                    distanceKm = 273.0
                )
            )
        )
    )
)
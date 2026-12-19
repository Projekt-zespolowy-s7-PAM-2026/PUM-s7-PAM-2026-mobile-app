package com.example.michi_mobile_app.data

import android.content.Context
import android.location.Geocoder
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.util.Locale

@Suppress("DEPRECATION")
suspend fun findPlaces(
    context: Context,
    query: String
): List<TravelPlaceInput> = withContext(Dispatchers.IO) {
    if (!Geocoder.isPresent()) {
        throw IllegalStateException("Geokoder jest niedostępny")
    }

    val geocoder = Geocoder(context, Locale("pl", "PL"))

    geocoder.getFromLocationName(query.trim(), 5)
        .orEmpty()
        .filter {
            it.hasLatitude() &&
                    it.hasLongitude() &&
                    it.countryCode?.length == 2
        }
        .map { address ->
            TravelPlaceInput(
                name = address.locality
                    ?: address.featureName
                    ?: query.trim(),
                longitude = address.longitude,
                latitude = address.latitude,
                countryCode = address.countryCode!!.uppercase(Locale.ROOT)
            )
        }
}
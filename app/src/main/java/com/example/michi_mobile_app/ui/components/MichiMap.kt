package com.example.michi_mobile_app.ui.components

import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.onSizeChanged
import com.mapbox.geojson.Point
import com.mapbox.maps.EdgeInsets
import com.mapbox.maps.extension.compose.MapboxMap
import com.mapbox.maps.extension.compose.animation.viewport.rememberMapViewportState
import com.mapbox.maps.extension.compose.annotation.generated.CircleAnnotation
import com.mapbox.maps.extension.compose.annotation.generated.PolylineAnnotation

@Composable
fun MichiMap(
    modifier: Modifier = Modifier,
    pins: List<Point> = emptyList(),
    lines: List<List<Point>> = emptyList(),
    onPointSelected: ((Point) -> Unit)? = null
) {
    var mapMeasured by remember { mutableStateOf(false) }

    val viewport = rememberMapViewportState {
        setCameraOptions {
            center(Point.fromLngLat(19.0, 52.0))
            zoom(5.0)
        }
    }

    val points = (pins + lines.flatten())
        .distinctBy { it.longitude() to it.latitude() }

    LaunchedEffect(points, mapMeasured) {
        if (!mapMeasured || points.isEmpty()) {
            return@LaunchedEffect
        }

        if (points.size == 1) {
            viewport.setCameraOptions {
                center(points.first())
                zoom(10.0)
            }
        } else {
            val camera = viewport.cameraForCoordinates(
                coordinates = points,
                coordinatesPadding = EdgeInsets(
                    50.0, 50.0, 50.0, 50.0
                ),
                maxZoom = 13.0
            )

            viewport.setCameraOptions(camera)
        }
    }

    MapboxMap(
        modifier = modifier.onSizeChanged {
            mapMeasured = it.width > 0 && it.height > 0
        },
        mapViewportState = viewport,
        onMapClickListener = { point ->
            if (onPointSelected != null) {
                onPointSelected(point)
                true
            } else {
                false
            }
        }
    ) {
        lines.filter { it.size >= 2 }.forEach { line ->
            PolylineAnnotation(points = line) {
                lineColor = Color(0xFF2E8B6E)
                lineWidth = 5.0
            }
        }

        pins.forEach { point ->
            CircleAnnotation(point = point) {
                circleRadius = 8.0
                circleColor = Color(0xFF2E8B6E)
                circleStrokeColor = Color.White
                circleStrokeWidth = 2.0
            }
        }
    }
}
package com.example.f1drivers.ui

import androidx.compose.runtime.Composable
import com.example.f1drivers.model.Driver

@Composable
fun F1App(
    drivers: List<Driver>,
    selectedDriver: Driver?,
    onSelectDriver: (Driver) -> Unit,
    onBack: () -> Unit
) {
    if (selectedDriver == null) {
        DriverListScreen(drivers = drivers, onSelectDriver = onSelectDriver)
    } else {
        DriverDetailsScreen(driver = selectedDriver, onBack = onBack)
    }
}

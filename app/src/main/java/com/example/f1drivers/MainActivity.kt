package com.example.f1drivers


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import com.example.f1drivers.data.SampleDrivers
import com.example.f1drivers.model.Driver
import com.example.f1drivers.ui.F1App
import com.example.f1drivers.ui.theme.F1Theme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            F1Theme {
                val selected = remember { mutableStateOf<Driver?>(null) }
                F1App(
                    drivers = SampleDrivers.drivers,
                    selectedDriver = selected.value,
                    onSelectDriver = { selected.value = it },
                    onBack = { selected.value = null }
                )
            }
        }
    }
}
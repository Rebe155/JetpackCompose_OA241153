package com.example.f1drivers.model

import androidx.annotation.DrawableRes

data class Driver(
    val id: Int,
    val name: String,
    val team: String,
    val number: Int,
    val country: String,
    val bio: String,
    @DrawableRes val imageResId: Int
)
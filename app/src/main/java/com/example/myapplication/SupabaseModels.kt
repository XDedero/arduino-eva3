package com.example.myapplication

import kotlinx.serialization.Serializable

@Serializable
data class LoginLog(
    val username: String,
    val status: String
)

@Serializable
data class DetectionLog(
    val counter_value: Int,
    val source: String = "arduino"
)

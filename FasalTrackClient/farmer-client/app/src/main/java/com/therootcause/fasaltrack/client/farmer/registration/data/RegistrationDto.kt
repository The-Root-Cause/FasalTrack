package com.therootcause.fasaltrack.client.farmer.registration.data

import kotlinx.serialization.Serializable
import java.time.LocalDateTime

@Serializable
data class RegistrationDto(
    val name: String,
    val aadhaarNo: String? = null,
    val phoneNo: String,
    val address: String,
    val village: String? = null,
    val district: String? = null,
    val state: String? = null,
    val role: String = "FARMER",
)

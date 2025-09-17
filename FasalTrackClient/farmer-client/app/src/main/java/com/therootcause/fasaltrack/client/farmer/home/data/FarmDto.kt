package com.therootcause.fasaltrack.client.farmer.home.data

import com.therootcause.fasaltrack.client.farmer.util.BigDecimalSerializer
import kotlinx.serialization.KSerializer
import kotlinx.serialization.Serializable
import kotlinx.serialization.descriptors.PrimitiveKind
import kotlinx.serialization.descriptors.PrimitiveSerialDescriptor
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder
import java.math.BigDecimal


@Serializable
data class FarmDto(
    val farmId: Long,
    val farmerId: Long,
    val address: String,
    val village: String? = null,
    val district: String? = null,
    val state: String? = null,
    @Serializable(with = BigDecimalSerializer::class)
    val areaAcres: BigDecimal
)

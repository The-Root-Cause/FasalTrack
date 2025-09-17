package com.therootcause.fasaltrack.client.farmer.home.presentation

import cafe.adriel.voyager.core.model.ScreenModel
import com.kanhaji.basics.networking.httpClient
import com.therootcause.fasaltrack.client.farmer.home.data.FarmDto
import com.therootcause.fasaltrack.client.farmer.util.ClientUtils
import com.therootcause.fasaltrack.client.farmer.util.bd
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.http.ContentType
import io.ktor.http.contentType
import kotlinx.coroutines.delay

class HomeScreenModel : ScreenModel {

    suspend fun getData(id: Long): List<FarmDto>? {
        return try {
            val response = httpClient.get(ClientUtils.BASE_URL + "/api/farms/$id") {
                contentType(ContentType.Application.Json)
            }
            val farmDto = response.body<List<FarmDto>>()
            farmDto
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

//    @Serializable
//    data class FarmDto(
//        val farmId: Long,
//        val farmerId: Long,
//        val address: String,
//        val village: String? = null,
//        val district: String? = null,
//        val state: String? = null,
//        @Serializable(with = BigDecimalSerializer::class)
//        val areaAcres: BigDecimal
//    )


    suspend fun getDummyData(): List<FarmDto> {
        delay(1000) // Simulate network delay
        return listOf(
            FarmDto(
                farmId = 1L,
                farmerId = 1L,
                address = "Near Shiv Mandir, Raipur Road",
                village = "Sarona",
                district = "Raipur",
                state = "Chhattisgarh",
                areaAcres = "2.5".bd
            ),
            FarmDto(
                farmId = 2L,
                farmerId = 1L,
                address = "Near Bus Stand",
                village = "Kumhari",
                district = "Durg",
                state = "Chhattisgarh",
                areaAcres = "1.0".bd
            ),
            FarmDto(
                farmId = 3L,
                farmerId = 1L,
                address = "Hudco Colony",
                village = "Bhilai",
                district = "Durg",
                state = "Chhattisgarh",
                areaAcres = "2.0".bd
            ),
            FarmDto(
                farmId = 4L,
                farmerId = 1L,
                address = "Near Water Tank",
                village = "Dhamtari",
                district = "Dhamtari",
                state = "Chhattisgarh",
                areaAcres = "3.75".bd
            ),
        )
    }

    fun parseAddress(
        address: String,
        village: String,
        district: String,
        state: String
    ) = "$address, $village, $district, $state"
}
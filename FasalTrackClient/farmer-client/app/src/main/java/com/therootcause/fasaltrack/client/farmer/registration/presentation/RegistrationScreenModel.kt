package com.therootcause.fasaltrack.client.farmer.registration.presentation

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import cafe.adriel.voyager.core.model.ScreenModel
import cafe.adriel.voyager.core.model.screenModelScope
import com.kanhaji.basics.networking.httpClient
import com.therootcause.fasaltrack.client.farmer.util.ClientUtils
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.statement.bodyAsText
import io.ktor.http.ContentType
import io.ktor.http.contentType
import kotlinx.coroutines.launch

class RegistrationScreenModel : ScreenModel {
    var name by mutableStateOf("")
    var aadhaarNo by mutableStateOf("")
    var phoneNo by mutableStateOf("")
    var address by mutableStateOf("")
    var village by mutableStateOf("")
    var district by mutableStateOf("")
    var state by mutableStateOf("")

    var testString by mutableStateOf("")

//    init {
//        screenModelScope.launch {
//            testString = test()
//        }
//    }

    suspend fun test(): String {
        return try {
            val response = httpClient.get(ClientUtils.BASE_URL + "/api/users") {
                contentType(ContentType.Application.Json)
            }.bodyAsText()
            response
        } catch (e: Exception) {
            e.printStackTrace()
            "Error: ${e.message}"
        }
    }


    suspend fun registerUser(): String {
        return try {
            val response = httpClient.post(ClientUtils.BASE_URL + "/api/users") {
                contentType(ContentType.Application.Json)
                setBody(
                    mapOf(
                        "name" to name,
                        "aadhaarNo" to aadhaarNo,
                        "phoneNo" to phoneNo,
                        "address" to address,
                        "village" to village,
                        "district" to district,
                        "state" to state,
                        "role" to "FARMER"
                    )
                )
            }.body<String>()
            response
        } catch (e: Exception) {
            e.printStackTrace()
            "Error: ${e.message}"
        }
    }

    fun registerApiCall() {
//        screenModelScope.launch {
//            testString = registerUser()
//        }
        testString = "Register button clicked"
    }
}
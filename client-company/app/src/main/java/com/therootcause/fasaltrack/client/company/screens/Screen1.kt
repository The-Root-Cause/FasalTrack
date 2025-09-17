package com.therootcause.fasaltrack.client.company.screens

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import cafe.adriel.voyager.core.screen.Screen
import com.therootcause.fasaltrack.client.company.components.AddressScreen
import com.therootcause.fasaltrack.client.company.components.BankDetailsScreen
import com.therootcause.fasaltrack.client.company.components.Farmer
import com.therootcause.fasaltrack.client.company.components.FarmerListScreen
import com.therootcause.fasaltrack.client.company.components.Screen1Component

object Screen1 : Screen {
    private fun readResolve(): Any = Screen1

    @Composable
    override fun Content() {
        val farmers = remember {
            listOf(
                Farmer(
                    id = "FT001",
                    name = "Ramesh Kumar",
                    location = "Nashik, MH",
                    phone = "9876543210",
                    imgUrl = "https://picsum.photos/seed/ft1/200/200"
                ),
                Farmer(
                    id = "FT002",
                    name = "Sita Devi",
                    location = "Guntur, AP",
                    phone = "9876501234",
                    imgUrl = "https://picsum.photos/seed/ft2/200/200"
                ),
                Farmer(
                    id = "FT003",
                    name = "Amar Singh",
                    location = "Ludhiana, PB",
                    phone = "9822012345",
                    imgUrl = "https://picsum.photos/seed/ft3/200/200"
                ),
                Farmer(
                    id = "FT004",
                    name = "Lakshmi",
                    location = "Mysuru, KA",
                    phone = "9811122233",
                    imgUrl = "https://picsum.photos/seed/ft4/200/200"
                ),
                Farmer(
                    id = "FT005",
                    name = "Jai Kishan",
                    location = "Nagpur, MH",
                    phone = "9000011122",
                    imgUrl = "https://picsum.photos/seed/ft5/200/200"
                ),
                Farmer(
                    id = "FT006",
                    name = "Geeta Rani",
                    location = "Patna, BR",
                    phone = "9123456780",
                    imgUrl = "https://picsum.photos/seed/ft6/200/200"
                ),
                Farmer(
                    id = "FT007",
                    name = "Vijay Patel",
                    location = "Surat, GJ",
                    phone = "9876509876",
                    imgUrl = "https://picsum.photos/seed/ft7/200/200"
                ),
            )
        }

        FarmerListScreen(farmers = farmers)
//        Screen1Component()
//        AddressScreen()
//        BankDetailsScreen()
    }
}
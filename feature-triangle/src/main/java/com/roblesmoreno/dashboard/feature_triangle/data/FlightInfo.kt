package com.roblesmoreno.dashboard.feature_triangle.data

import com.google.gson.annotations.SerializedName

data class FlightInfo(
    val flightNumber: String,
    val airline: String,
    val departure: FlightLocation,
    val arrival: FlightLocation,
    val duration: String,
    val stops: Int,
    @SerializedName("class")
    val cabinClass: String,
    val price: FlightPrice,
    val aircraft: String,
    val baggageAllowance: BaggageAllowance,
    val isRefundable: Boolean,
    val fareBasisCode: String
)

data class FlightLocation(
    val airport: String,
    val airportName: String,
    val city: String,
    val state: String,
    val country: String,
    val time: String,
    val terminal: String,
    val gate: String
)

data class FlightPrice(
    val amount: Double,
    val currency: String
)

data class BaggageAllowance(
    val checkedBags: Int,
    val carryOnBags: Int,
    val checkedBagDetails: String
)

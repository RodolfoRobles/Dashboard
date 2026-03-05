package com.roblesmoreno.dashboard.feature_triangle.data

import retrofit2.http.GET

interface FlightService {
    @GET("RodolfoRobles/83bd3b0a4afb5a27da4eed754787fd21/raw/cd449d32dd2d86350b1bde9ff17da4dfd9976343/flight_response.json")
    suspend fun getFlights(): FlightResponse
}

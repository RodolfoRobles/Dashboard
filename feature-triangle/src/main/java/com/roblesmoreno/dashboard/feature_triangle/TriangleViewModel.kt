package com.roblesmoreno.dashboard.feature_triangle

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.gson.GsonBuilder
import com.roblesmoreno.dashboard.feature_triangle.data.FlightInfo
import com.roblesmoreno.dashboard.feature_triangle.data.FlightService
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class TriangleViewModel : ViewModel() {
    private val _flights = MutableStateFlow<List<FlightInfo>>(emptyList())
    val flights: StateFlow<List<FlightInfo>> = _flights

    private val gson = GsonBuilder()
        .setLenient()
        .create()

    private val retrofit = Retrofit.Builder()
        .baseUrl("https://gist.githubusercontent.com/")
        .addConverterFactory(GsonConverterFactory.create(gson))
        .build()

    private val service = retrofit.create(FlightService::class.java)

    init {
        fetchFlights()
    }

    private fun fetchFlights() {
        viewModelScope.launch {
            Log.d("TriangleViewModel", "Fetching flights...")
            try {
                val response = service.getFlights()
                Log.d("TriangleViewModel", "Response received: ${response.status}")
                _flights.value = listOf(response.data)
            } catch (e: Exception) {
                Log.e("TriangleViewModel", "Error fetching flights", e)
                e.printStackTrace()
            }
        }
    }
}

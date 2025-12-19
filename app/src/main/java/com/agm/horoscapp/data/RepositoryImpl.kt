package com.agm.horoscapp.data

import android.util.Log
import com.agm.horoscapp.data.network.HoroscopeApiService
import com.agm.horoscapp.domain.Repository
import com.agm.horoscapp.domain.model.PredictionModel
import javax.inject.Inject

class RepositoryImpl @Inject constructor(private val apiService: HoroscopeApiService) : Repository {

        override suspend fun getPrediction(sign: String): PredictionModel? {
        runCatching { apiService.getHoroscope(sign) }
            .onSuccess { return it.toDomain() }
            .onFailure { Log.i("HoroscopeRepository", "Error: ${it.message}") }
        return null
    }
}



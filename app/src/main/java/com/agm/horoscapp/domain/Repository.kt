package com.agm.horoscapp.domain

import com.agm.horoscapp.data.network._response.PredictionResponse
import com.agm.horoscapp.domain.model.PredictionModel

interface Repository {
    suspend fun getPrediction(sign: String): PredictionModel?
}
package com.agm.horoscapp.ui.detail

import com.agm.horoscapp.domain.model.HoroscopeModel

sealed class HoroscopeDetailState {
    data object Loading: HoroscopeDetailState()
    data class Error(val error: String): HoroscopeDetailState()
    data class Success(val data: String): HoroscopeDetailState()
}
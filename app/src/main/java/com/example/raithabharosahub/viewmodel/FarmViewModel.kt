package com.example.raithabharosahub.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class FarmViewModel : ViewModel() {

    private val _status = MutableStateFlow("")
    val status: StateFlow<String> = _status

    fun checkSoil(moisture: Int) {

        if (moisture > 30) {
            _status.value = "Soil too wet to sow"
        } else {
            _status.value = "Good for sowing"
        }
    }
}
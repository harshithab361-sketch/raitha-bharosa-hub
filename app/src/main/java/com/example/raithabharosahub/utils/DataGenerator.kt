package com.example.raithabharosahub.utils

object DataGenerator {

    fun generateMoisture(): Int {
        return (10..40).random()
    }

    fun generateTemperature(): Int {
        return (20..40).random()
    }
}
package com.example.climaappcoroutine

/**
 * CAPA MODELO (Versión SIN Corrutinas - MALA PRÁCTICA)
 * Esta función bloquea el hilo desde el que se llama.
 */
class WeatherRepository {

    fun fetchWeather(): String {
        // BLOQUEO TOTAL: Thread.sleep detiene el hilo por completo.
        // Si se llama desde el Main Thread, la app dejará de responder (ANR).
        Thread.sleep(3000) 
        return "Clima actual: 20°C"
    }
}

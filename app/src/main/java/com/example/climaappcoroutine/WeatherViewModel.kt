package com.example.climaappcoroutine

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

/**
 * ESTADO DE LA UI
 */
data class WeatherUiState(
    val weatherResult: String = "Presiona el botón para ver el clima",
    val isLoading: Boolean = false
)

/**
 * CAPA VIEWMODEL (Versión SIN Corrutinas - MALA PRÁCTICA)
 * Aquí demostramos qué pasa cuando NO usamos corrutinas y bloqueamos el hilo de la UI.
 */
class WeatherViewModel : ViewModel() {
    
    private val repository = WeatherRepository()

    // Estado observable por la UI
    var uiState by mutableStateOf(WeatherUiState(weatherResult = "MODO: SIN Corrutinas (Bloqueante)"))
        private set

    fun consultarClima() {
        // Intentamos mostrar "Cargando...", pero Compose no llegará a dibujarlo 
        // porque bloquearemos el hilo inmediatamente después.
        uiState = uiState.copy(isLoading = true, weatherResult = "Cargando clima...")

        // BLOQUEO DEL HILO PRINCIPAL:
        // Llamamos a una función que usa Thread.sleep(3000) directamente.
        // El hilo de la UI se detiene y la aplicación se queda "congelada".
        val resultado = repository.fetchWeather()

        // Solo después de 3 segundos el hilo se libera y actualiza esto.
        uiState = uiState.copy(isLoading = false, weatherResult = resultado)
    }
}

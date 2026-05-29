# ClimaAppCoroutine 🌦️

Aplicación educativa para exposición universitaria sobre **Programación Asíncrona** y arquitectura **MVVM** en Android.

## 🎯 Objetivo
El propósito de esta aplicación es realizar una comparativa técnica entre el bloqueo del Hilo Principal (Main Thread) y el uso eficiente de hilos con **Kotlin Coroutines**.

## 🧪 El Experimento: Con vs Sin Corrutinas

### 1. Versión SIN Corrutinas (Estado Actual) ❌
En esta configuración, la aplicación ejecuta una tarea pesada directamente en el Hilo Principal usando `Thread.sleep(3000)`.
- **Qué observar**: Al pulsar el botón, la interfaz se congela totalmente. El indicador de carga no gira y la App no responde a ningún toque durante 3 segundos.
- **Explicación**: El hilo encargado de dibujar la pantalla está "dormido", por lo que no puede procesar los cambios visuales ni las interacciones.

### 2. Versión CON Corrutinas (Mejora) ✅
Utiliza `viewModelScope.launch` y `withContext(Dispatchers.IO)` con `delay(3000)`.
- **Qué observar**: La App permanece fluida. El círculo de carga gira suavemente y el usuario puede seguir interactuando con la interfaz mientras espera el resultado.
- **Explicación**: La tarea se suspende y se delega a un hilo de fondo, liberando al Hilo Principal para que siga atendiendo al usuario.

## 🛠️ Tecnologías Utilizadas
- **Jetpack Compose**: Para la interfaz de usuario moderna.
- **Kotlin Coroutines**: Para la programación asíncrona (cuando está activado).
- **ViewModel**: Para gestionar el estado de la pantalla y separar la lógica de la UI.
- **Repository Pattern**: Para la abstracción de la fuente de datos.

---

## 📝 Bitácora de Consultas (Prompts)
Durante el desarrollo, se utilizaron herramientas de IA para resolver dudas técnicas puntuales:

### Prompt 1: Concepto de Bloqueo de UI
> "Hola chat, soy estudiante y estoy haciendo una app de clima. ¿Cómo puedo demostrar en código que si no uso hilos la pantalla de Android se congela? Quiero usar un `Thread.sleep` en un ViewModel para que mi profesor vea el error y luego corregirlo con corrutinas."

### Prompt 2: Error de Configuración de AndroidX
> "Chat, mi proyecto de Android Studio marca error en `debugRuntimeClasspath` diciendo que faltan propiedades de AndroidX. ¿Qué debo poner en `gradle.properties` para que compile?"

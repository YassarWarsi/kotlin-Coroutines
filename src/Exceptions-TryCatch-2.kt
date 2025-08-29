/*
import kotlinx.coroutines.*

fun main() {

    runBlocking {
        println("Weather forecast")
        println(getWeatherReport())
        println("Have a good day.")
    }
}

suspend fun getWeatherReport() =
    coroutineScope {                                                //coroutineScope{} creates a local scope for this weather report task.
        val forecast: Deferred<String> = async { getForecast() }
        val temperature: Deferred<String> = async {
            try {
                getTemperature()
            } catch (e: AssertionError) {
                println("Caught Exception: $e")
                " { No temperature found } "  //In Kotlin, the last expression in a block is the return value. Called FALLBACK VALUE
            }
        }
        "${forecast.await()} ${temperature.await()}"
    }

suspend fun getForecast(): String {
    delay(1000)
    return "Sunny"
}

suspend fun getTemperature(): String {
    delay(500)
    throw AssertionError("Temperature is invalid")
    return "30\u00b0C"
}

*/

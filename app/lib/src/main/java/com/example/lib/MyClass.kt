package com.example.lib

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

fun main(){
//    print("Corrutinas")
//    // 1. Corrutina
//    // Las corrutinas necesitan un espacio donde ejecutarse, ese espacio se llama SCOPE / CONTEXTO
//    // 1. runBloking XXXXXXXX NO SE DEBE DE USAR EN PRODUCCIÓN
//    runBlocking {
//        println("Corriendo dentro de corrutina")
//        delay(4000)
//        println("Fin de ejecución")
//    }
    cAsync()
    println("Proceso terminado")
}

fun cLaunch() {
    runBlocking {
        println("Cargando la interfaz gráfica...")
        launch(Dispatchers.IO) {
            println("Haciendo una consulta a una API")
            delay(6000)
            println("El resultado de la consulta a la API fue exitoso")
        }
        println("Interfaz sigue cargando")
    }
}

fun cAsync() {
    runBlocking {
        println("Cargando la interfaz gráfica...")
        val result = async(Dispatchers.IO) {
            println("Haciendo una consulta a DB")
            delay(6000)
            "Hola"
        }
        val asyncResult = result.await()
        println("El resultado fue $asyncResult")
        println("Interfaz sigue cargando")
    }
}





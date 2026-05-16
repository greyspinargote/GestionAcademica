package com.example.gestionacademica

// SINGLETON - Configuraciones globales

object ConfiguracionSistema {
    val institucion: String = "Instituto Tecnológico"
    val notaMinimaAprobacion: Double = 7.0
}
// DATA CLASS - Modelo de datos del Estudiante

data class Estudiante(
    val id: Int,
    val nombre: String,
    val calificacion: Double,
    val observaciones: String? = null  // Campo anulable
)

// FUNCIONES con parámetros por defecto

// Determina el estado académico según la nota
fun determinarEstado(calificacion: Double, notaMinima: Double = 7.0): String {
    return when {
        calificacion < notaMinima -> "Reprobado"
        else -> "Aprobado"
    }
}

// Categoriza la nota usando when como expresión
fun categorizarNota(calificacion: Double): String {
    return when {
        calificacion in 0.0..6.9  -> "Reprobado"
        calificacion in 7.0..8.9  -> "Bueno"
        calificacion in 9.0..10.0 -> "Excelente"
        else -> "Nota inválida"
    }
}

// Calcula el promedio de una lista de estudiantes
fun calcularPromedio(estudiantes: List<Estudiante>, redondear: Boolean = true): Double {
    val promedio = estudiantes.map { it.calificacion }.average()
    return if (redondear) Math.round(promedio * 100.0) / 100.0 else promedio
}

package com.example.gestionacademica

import android.util.Log

object ReporteEstudiante {

    private const val TAG = "ReporteEstudiante"

    // Genera reporte individual de un estudiante
    fun generarReporte(estudiante: Estudiante, mostrarDetalle: Boolean = true) {

        // Operador de llamada segura (?.)
        val obsDetalle = estudiante.observaciones?.uppercase() ?: "SIN OBSERVACIONES"

        Log.d(TAG, "===== REPORTE INDIVIDUAL =====")
        Log.d(TAG, "Estudiante : ${estudiante.nombre}")
        Log.d(TAG, "ID         : ${estudiante.id}")
        Log.d(TAG, "Nota       : ${estudiante.calificacion}")
        Log.d(TAG, "Categoría  : ${categorizarNota(estudiante.calificacion)}")
        Log.d(TAG, "Estado     : ${determinarEstado(estudiante.calificacion)}")

        if (mostrarDetalle) {
            Log.d(TAG, "Observ.    : $obsDetalle")
        }
        Log.d(TAG, "==============================")
    }

    // Filtra solo los estudiantes aprobados
    fun obtenerAprobados(estudiantes: List<Estudiante>): List<Estudiante> {
        return estudiantes.filter {
            it.calificacion >= ConfiguracionSistema.notaMinimaAprobacion
        }
    }

    // Filtra solo los reprobados
    fun obtenerReprobados(estudiantes: List<Estudiante>): List<Estudiante> {
        return estudiantes.filter {
            it.calificacion < ConfiguracionSistema.notaMinimaAprobacion
        }
    }
}


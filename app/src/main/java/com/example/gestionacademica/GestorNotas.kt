package com.example.gestionacademica

import android.util.Log

object GestorNotas {

    private const val TAG = "GestorNotas"

    // Procesa la lista de estudiantes con bucle FOR
    fun procesarEstudiantes(estudiantes: List<Estudiante>) {

        Log.d(TAG, "========================================")
        Log.d(TAG, "  ${ConfiguracionSistema.institucion}")
        Log.d(TAG, "  Nota mínima: ${ConfiguracionSistema.notaMinimaAprobacion}")
        Log.d(TAG, "========================================")

        // BUCLE FOR - Itera sobre cada estudiante
        for (estudiante in estudiantes) {

            // NULL SAFETY - Operador Elvis (?:)
            val observacion = estudiante.observaciones ?: "Sin observaciones"

            // NULL SAFETY - Llamada segura (?.)
            val longitudObservacion = estudiante.observaciones?.length ?: 0

            val categoria  = categorizarNota(estudiante.calificacion)
            val estado     = determinarEstado(estudiante.calificacion)

            Log.d(TAG, "-------------------------------")
            Log.d(TAG, "ID        : ${estudiante.id}")
            Log.d(TAG, "Nombre    : ${estudiante.nombre}")
            Log.d(TAG, "Nota      : ${estudiante.calificacion}")
            Log.d(TAG, "Categoría : $categoria")
            Log.d(TAG, "Estado    : $estado")
            Log.d(TAG, "Observ.   : $observacion (largo: $longitudObservacion)")
        }

        // Promedio general
        val promedio = calcularPromedio(estudiantes)
        Log.d(TAG, "========================================")
        Log.d(TAG, "Promedio general del grupo: $promedio")
        Log.d(TAG, "========================================")
    }
}
package com.example.gestionacademica

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.util.Log

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Lista de estudiantes con val (inmutable)
        val estudiantes = listOf(
            Estudiante(1, "Ana García",    9.5, "Excelente desempeño"),
            Estudiante(2, "Luis Pérez",    6.0, null),
            Estudiante(3, "María Torres",  8.0, "Buena actitud"),
            Estudiante(4, "Carlos Ruiz",   4.5, null),
            Estudiante(5, "Sofía Mendoza", 10.0, "Estudiante sobresaliente")
        )

        // Procesar todos los estudiantes
        GestorNotas.procesarEstudiantes(estudiantes)

        // Reportes individuales
        ReporteEstudiante.generarReporte(estudiantes[0])
        ReporteEstudiante.generarReporte(estudiantes[1], mostrarDetalle = false)

        // Aprobados y reprobados
        val aprobados  = ReporteEstudiante.obtenerAprobados(estudiantes)
        val reprobados = ReporteEstudiante.obtenerReprobados(estudiantes)

        Log.d("MainActivity", "Total aprobados : ${aprobados.size}")
        Log.d("MainActivity", "Total reprobados: ${reprobados.size}")
    }
}
package com.example.reinscripcionalumnos.Presentador

import com.example.reinscripcionalumnos.Contrato.ReinscripcionContrato
import com.example.reinscripcionalumnos.Modelo.ReinscripcionModelo

class ReinscripcionPresentador (private val Vista: ReinscripcionContrato.Vista): ReinscripcionContrato.Presentador {
    companion object
    {
        const val MONTO_BASE = 1680.0
    }

    override fun EnviarPresentador(matricula: String, nombre: String, promedio: Double, carrera: String)
    {
        val estudiante = ReinscripcionModelo(matricula, nombre, promedio, carrera)

        val descuento = when
        {
            promedio >= 9.5 -> 40
            promedio >= 8.5 -> 20
            else -> 0
        }
        val montoFinal = MONTO_BASE - (MONTO_BASE * descuento / 100)
        Vista.EnviarVista(estudiante, montoFinal, descuento, MONTO_BASE)
    }
}
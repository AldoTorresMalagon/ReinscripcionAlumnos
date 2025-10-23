package com.example.reinscripcionalumnos.Contrato

import com.example.reinscripcionalumnos.Modelo.ReinscripcionModelo

interface ReinscripcionContrato
{
    interface Vista
    {
        fun EnviarVista(estudiante: ReinscripcionModelo, montoFinal: Double, descuento: Int, montoBase: Double)
    }

    interface Presentador
    {
        fun EnviarPresentador(matricula: String, nombre: String, promedio: Double, carrera: String)
    }
}
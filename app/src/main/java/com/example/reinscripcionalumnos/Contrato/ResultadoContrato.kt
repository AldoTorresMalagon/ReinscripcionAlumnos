package com.example.reinscripcionalumnos.Contrato

interface ResultadoContrato
{
    interface Vista
    {
        fun mostrarDatos(nombre: String, carrera: String, promedio: Double, montoBase: Double, descuento: Int, montoFinal: Double)
    }

    interface Presentador
    {
        fun cargarDatos(intentData: android.content.Intent)
    }
}
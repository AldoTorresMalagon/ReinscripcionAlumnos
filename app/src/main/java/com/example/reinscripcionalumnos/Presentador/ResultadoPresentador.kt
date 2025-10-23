package com.example.reinscripcionalumnos.Presentador

import android.content.Intent
import com.example.reinscripcionalumnos.Contrato.ResultadoContrato

class ResultadoPresentador(private val Vista: ResultadoContrato.Vista): ResultadoContrato.Presentador
{
    override fun cargarDatos(intentData: Intent)
    {
        val nombre = intentData.getStringExtra("nombre") ?: ""
        val carrera = intentData.getStringExtra("carrera") ?: ""
        val promedio = intentData.getDoubleExtra("promedio", 0.0)
        val montoBase = intentData.getDoubleExtra("montoBase", 0.0)
        val descuento = intentData.getIntExtra("descuento", 0)
        val montoFinal = intentData.getDoubleExtra("montoFinal", 0.0)

        Vista.mostrarDatos(nombre, carrera, promedio, montoBase, descuento, montoFinal)
    }
}
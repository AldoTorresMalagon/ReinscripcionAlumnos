package com.example.reinscripcionalumnos.Vista

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.reinscripcionalumnos.Contrato.ResultadoContrato
import com.example.reinscripcionalumnos.MainActivity
import com.example.reinscripcionalumnos.Presentador.ResultadoPresentador
import com.example.reinscripcionalumnos.R

class ResultadoVista : AppCompatActivity(), ResultadoContrato.Vista {

    private lateinit var presenter: ResultadoPresentador

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.resultado_vista)

        presenter = ResultadoPresentador(this)
        presenter.cargarDatos(intent)

        val btnRegresar = findViewById<Button>(R.id.btnRegresar)
        btnRegresar.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK)
            startActivity(intent)
            finish()
        }
    }

    override fun mostrarDatos(nombre: String, carrera: String, promedio: Double, montoBase: Double, descuento: Int, montoFinal: Double)
    {
        findViewById<TextView>(R.id.tvNombre).text = nombre
        findViewById<TextView>(R.id.tvCarrera).text = carrera
        findViewById<TextView>(R.id.tvPromedio).text = String.format("%.2f", promedio)
        findViewById<TextView>(R.id.tvMontoBase).text = String.format("$%.2f", montoBase)
        findViewById<TextView>(R.id.tvDescuento).text = "$descuento%"
        findViewById<TextView>(R.id.tvMontoFinal).text = String.format("$%.2f", montoFinal)
    }
}
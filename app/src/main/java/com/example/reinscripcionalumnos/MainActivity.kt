package com.example.reinscripcionalumnos

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.reinscripcionalumnos.Contrato.ReinscripcionContrato
import com.example.reinscripcionalumnos.Modelo.ReinscripcionModelo
import com.example.reinscripcionalumnos.Presentador.ReinscripcionPresentador
import com.example.reinscripcionalumnos.Vista.ResultadoVista

class MainActivity : AppCompatActivity(), ReinscripcionContrato.Vista {

    private lateinit var presentador: ReinscripcionContrato.Presentador

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        presentador = ReinscripcionPresentador(this)

        val etMatricula = findViewById<EditText>(R.id.etMatricula)
        val etNombre = findViewById<EditText>(R.id.etNombre)
        val etPromedio = findViewById<EditText>(R.id.etPromedio)
        val spinnerCarrera = findViewById<Spinner>(R.id.spinnerCarrera)
        val btnRegistrar = findViewById<Button>(R.id.btnRegistrar)

        val carreras = listOf("Ingeniería en TI", "Contaduria", "Administración", "Mecatrónica", "Gastronomía")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, carreras)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerCarrera.adapter = adapter

        btnRegistrar.setOnClickListener {
            val matricula = etMatricula.text.toString()
            val nombre = etNombre.text.toString()
            val promedioText = etPromedio.text.toString()
            val carrera = spinnerCarrera.selectedItem.toString()

            val promedio = promedioText.replace(",", ".").toDoubleOrNull() ?: 0.0

            presentador.EnviarPresentador(matricula, nombre, promedio, carrera)
        }
    }

    override fun EnviarVista(estudiante: ReinscripcionModelo, montoFinal: Double, descuento: Int, montoBase: Double) {
        val intent = Intent(this, ResultadoVista::class.java)
        intent.putExtra("nombre", estudiante.nombre)
        intent.putExtra("carrera", estudiante.carrera)
        intent.putExtra("promedio", estudiante.promedio)
        intent.putExtra("montoBase", montoBase)
        intent.putExtra("descuento", descuento)
        intent.putExtra("montoFinal", montoFinal)
        startActivity(intent)
    }
}
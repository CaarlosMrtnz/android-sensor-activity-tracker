package com.carlos.actividadfisicasensores

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.carlos.actividadfisicasensores.adapter.ActivitySessionAdapter
import com.carlos.actividadfisicasensores.model.ActivitySession
import java.util.Date

/**
 * Pantalla principal para el registro manual de actividades físicas.
 * Permite visualizar el historial en una lista y acceder al monitor de sensores.
 */
class MainActivity : AppCompatActivity() {

    private lateinit var etNombre: EditText
    private lateinit var etMinutos: EditText
    private lateinit var btnGuardar: Button
    private lateinit var btnIrSensores: Button
    private lateinit var rvLista: RecyclerView

    private lateinit var adapter: ActivitySessionAdapter
    private val listaSesiones = mutableListOf<ActivitySession>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initViews()
        setupRecyclerView()
        setupListeners()
    }

    private fun initViews() {
        etNombre = findViewById(R.id.etNombreAct)
        etMinutos = findViewById(R.id.etMinutos)
        btnGuardar = findViewById(R.id.btnGuardar)
        rvLista = findViewById(R.id.recyclerView)
        btnIrSensores = findViewById(R.id.btnIrSensores)
    }

    private fun setupRecyclerView() {
        adapter = ActivitySessionAdapter()
        rvLista.layoutManager = LinearLayoutManager(this)
        rvLista.adapter = adapter
    }

    private fun setupListeners() {

        btnGuardar.setOnClickListener {
            guardarActividad()
        }

        btnIrSensores.setOnClickListener {
            // Navegamos a la actividad de sensores pasando el nombre actual
            val intent = Intent(this, SensorActivity::class.java)
            intent.putExtra("ACTIVIDAD_SELECCIONADA", etNombre.text.toString())
            startActivity(intent)
        }
    }

    private fun guardarActividad() {
        val nombre = etNombre.text.toString()
        val minutosStr = etMinutos.text.toString()

        // Validación básica: evitamos campos vacíos o solo con espacios
        if (nombre.isEmpty() || minutosStr.isEmpty()) {
            Toast.makeText(this, "Please complete all fields.", Toast.LENGTH_SHORT).show()
            return
        }

        // Intentamos convertir a número. Si falla (null), avisamos al usuario.
        val minutos = minutosStr.toIntOrNull()
        if (minutos == null) {
            Toast.makeText(this, "Minute format is not valid.", Toast.LENGTH_SHORT).show()
            return
        }

        val nuevaSesion = ActivitySession( nombre, minutos, Date())

        // Actualizamos lista local y notificamos al adapter
        listaSesiones.add(nuevaSesion)
        adapter.submitList(listaSesiones)

        // Feedback al usuario y limpieza
        Toast.makeText(this, "¡Registered activity!", Toast.LENGTH_SHORT).show()
        limpiarFormulario()
    }

    private fun limpiarFormulario() {
        etNombre.text.clear()
        etMinutos.text.clear()
        etNombre.requestFocus() // Devuelve el foco al primer campo
    }
}
package com.carlos.actividadfisicasensores

import android.graphics.Color
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import kotlin.math.sqrt

/**
 * Pantalla de monitoreo en tiempo real.
 * Clasifica la intensidad de la actividad física basándose en la aceleración lineal.
 * Requiere que el dispositivo cuente con un sensor de tipo acelerómetro.
 */
class SensorActivity : AppCompatActivity(), SensorEventListener {

    private lateinit var tvEstado: TextView
    private lateinit var layoutRoot: LinearLayout
    private lateinit var tvTitulo: TextView
    private lateinit var sensorManager: SensorManager
    private lateinit var ivFoto: ImageView
    private var lastUpdate: Long = 0
    private var acelerometro: Sensor? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sensor)

        // Enlazamos las vistas con el XML
        tvTitulo = findViewById(R.id.tvTitulo)
        tvEstado = findViewById(R.id.tvEstado)
        ivFoto = findViewById(R.id.ivFotoEstado)
        layoutRoot = findViewById(R.id.layoutRoot)
        val btnFinalizar = findViewById<Button>(R.id.btnFinalizar)

        // Obtenemos el nombre o asignamos uno por defecto si viene nulo/vacío
        val nombreRecibido = intent.getStringExtra("ACTIVIDAD_SELECCIONADA")
        val nombreActividad = if (nombreRecibido.isNullOrBlank()) "Free mode" else nombreRecibido
        tvTitulo.text = "Preparing: $nombreActividad"

        btnFinalizar.setOnClickListener {
            finish()
        }

        sensorManager = getSystemService(SENSOR_SERVICE) as SensorManager
        acelerometro = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)

    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) { }

    override fun onSensorChanged(event: SensorEvent?) {
        if (event == null) return

        val curTime = System.currentTimeMillis()

        // Throttling: Solo procesamos datos si han pasado más de 500ms
        if ((curTime - lastUpdate) > 500) {

            lastUpdate = curTime

            val x = event.values[0]
            val y = event.values[1]
            val z = event.values[2]

            // Cálculo de la magnitud (fuerza G resultante).
            // Valor estático aproximado: 9.81 m/s²
            val magnitud = sqrt((x * x) + (y * y) + (z * z))

            // Clasificación por umbrales de intensidad
            when {
                magnitud < 10.5 -> {
                    // Reposo: Cerca de la gravedad terrestre
                    tvEstado.text = "No movement"
                    layoutRoot.setBackgroundColor(Color.GREEN)
                    ivFoto.setImageResource(R.drawable.quieto)
                }

                magnitud in 10.5..15.0 -> {
                    // Movimiento ligero: Caminata o balanceo
                    tvEstado.text = "Light activity"
                    layoutRoot.setBackgroundColor(Color.YELLOW)
                    ivFoto.setImageResource(R.drawable.mov_suave)
                }

                else -> {
                    // Movimiento intenso: Impactos o agitación rápida
                    tvEstado.text = "¡INTENSE ACTIVITY!"
                    layoutRoot.setBackgroundColor(Color.RED)
                    ivFoto.setImageResource(R.drawable.mov_rapido)
                }
            }
        }

    }

    override fun onResume() {
        super.onResume()
        // Registramos el listener con retardo suficiente para monitorizar actividad humana
        acelerometro?.let {
            sensorManager.registerListener(this, it, SensorManager.SENSOR_DELAY_NORMAL)
        }

    }
    override fun onPause() {
        super.onPause()
        // Liberar el sensor es obligatorio para evitar fugas de memoria y consumo de batería
        sensorManager.unregisterListener(this)
    }

}
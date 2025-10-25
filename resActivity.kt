package com.example.carreras.Vista

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.carreras.R

class resActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_res)


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        val nombre = intent.getStringExtra("nombre") ?: "N/A"
        val carrera = intent.getStringExtra("carrera") ?: "N/A"
        val promedio = intent.getFloatExtra("promedio", 0f)
        val pagar = intent.getFloatExtra("pagar", 0f)


        val tvNombre = findViewById<TextView>(R.id.Nombre)
        val tvCarrera = findViewById<TextView>(R.id.Carrera)
        val tvPromedio = findViewById<TextView>(R.id.Prom)
        val tvPago = findViewById<TextView>(R.id.Pago)


        tvNombre.text = "Nombre: $nombre"
        tvCarrera.text = "Inscrito a: $carrera"
        tvPromedio.text = "Promedio: $promedio"
        tvPago.text = "Debe pagar: $pagar"
    }
}

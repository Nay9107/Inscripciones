package com.example.carreras.Vista

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.carreras.Contrato.ContratoInscripcion
import com.example.carreras.Presentador.PresentadorInscripcion
import com.example.carreras.R

class MainActivity : AppCompatActivity(), ContratoInscripcion.Vista {

    private lateinit var presentador: ContratoInscripcion.Presentador

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val matricula: EditText = findViewById(R.id.matricula)
        val nombre: EditText = findViewById(R.id.Nom)
        val carrera: Spinner = findViewById(R.id.Carrera)
        val promedio: EditText = findViewById(R.id.prom)
        val btnir: Button = findViewById(R.id.btnIr)

        val opciones = arrayOf(
            "Agrobiotecnologia",
            "Administrador de Proyectos",
            "Procesos Alimentarios",
            "TI",
            "Mecatronica",
            "Mercadotecnia",
            "Gastronomia",
            "Mecanica Automotriz",
            "Construccion",
            "Contaduria"
        )

        val adaptador = ArrayAdapter(
            this,
            androidx.appcompat.R.layout.support_simple_spinner_dropdown_item,
            opciones
        )
        adaptador.setDropDownViewResource(androidx.appcompat.R.layout.support_simple_spinner_dropdown_item)
        carrera.adapter = adaptador

        presentador = PresentadorInscripcion(this)

        btnir.setOnClickListener {
            val mat = matricula.text.toString()
            val nom = nombre.text.toString()
            val carr = carrera.selectedItem.toString()
            val prom = promedio.text.toString().toFloatOrNull()

            if (mat.isBlank() || nom.isBlank() || prom == null) {
                showError("Por favor completa todos los campos correctamente")
                return@setOnClickListener
            }


            val montoPagar = (presentador as PresentadorInscripcion).calcularPago(prom)


            val intent = Intent(this, resActivity::class.java)
            intent.putExtra("matricula", mat)
            intent.putExtra("nombre", nom)
            intent.putExtra("carrera", carr)
            intent.putExtra("promedio", prom)
            intent.putExtra("pagar", montoPagar)
            startActivity(intent)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    override fun showPagar(pagar: Float) {
        android.widget.Toast.makeText(this, "Debe pagar: $pagar", android.widget.Toast.LENGTH_LONG).show()
    }

    override fun showError(msg: String) {
        android.widget.Toast.makeText(this, msg, android.widget.Toast.LENGTH_SHORT).show()
    }
}

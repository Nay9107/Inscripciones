package com.example.carreras.Modelo
import com.example.carreras.Contrato.ContratoInscripcion

class ModeloInscripcion: ContratoInscripcion.Modelo {

    override fun beca(prom: Float): Float {
        val montoBase = 1500f
        return when {
            prom >= 9.5f -> montoBase * 0.6f
            prom >= 8.3f -> montoBase * 0.8f
            else -> montoBase
        }
    }

    override fun valida(mat: String, nom: String, carr: String, prom: Float): Boolean {
        return mat.isNotBlank() && nom.isNotBlank() && carr.isNotBlank() && prom in 0f..10f
    }
}
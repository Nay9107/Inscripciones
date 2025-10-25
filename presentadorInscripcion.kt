package com.example.carreras.Presentador

import com.example.carreras.Contrato.ContratoInscripcion
import com.example.carreras.Modelo.ModeloInscripcion

class PresentadorInscripcion(
    private val vista: ContratoInscripcion.Vista,
    private val modelo: ContratoInscripcion.Modelo = ModeloInscripcion()
) : ContratoInscripcion.Presentador {


    override fun showBeca(prom: Float) {
        val montoFinal = modelo.beca(prom)
        vista.showPagar(montoFinal)
    }


    fun calcularPago(prom: Float): Float {
        return modelo.beca(prom)
    }
}
 package com.example.carreras.Contrato

 interface ContratoInscripcion {

     interface Modelo{
         fun beca(prom: Float): Float
         fun valida(mat: String, nom: String, carr: String, prom: Float): Boolean
     }

     interface Vista{
         fun showError(msg: String)
         fun showPagar(pagar:Float)
     }

     interface Presentador {
         fun showBeca(prom: Float)
     }
 }


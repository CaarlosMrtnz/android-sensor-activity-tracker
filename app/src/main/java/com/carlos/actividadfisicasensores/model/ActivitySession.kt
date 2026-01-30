package com.carlos.actividadfisicasensores.model

import java.util.Date

/**
 * Representa una entrada en el historial de actividad física.
 * * Nota: Se utiliza 'java.util.Date' por sencillez en este módulo,
 * pero se recomienda migrar a 'java.time' si se requiere manejo de zonas horarias.
 */
data class ActivitySession(
    val nombreActividad : String,
    val duracionMin : Int,
    val fechaRegistro : Date
)

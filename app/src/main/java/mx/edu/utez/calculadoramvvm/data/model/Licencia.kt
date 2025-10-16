package mx.edu.utez.calculadoramvvm.data.model

import androidx.annotation.DrawableRes


data class Licencia (

    val id: Int,
    val titulo: String,
    val subtitulo: String,
    val nombre: String,
    val apellido: String,
    val rfc: String,
    val nacionalidad: String,
    val expedicion: String,
    val vencimiento: String,
    val periodo: String,
    val antiguedad: String,
    val tipo: String,
    @DrawableRes val imagenMorelos: Int,
    @DrawableRes val imagenUsuario: Int
    )



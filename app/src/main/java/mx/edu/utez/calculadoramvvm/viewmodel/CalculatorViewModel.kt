package mx.edu.utez.calculadoramvvm.viewmodel

import android.R.attr.password
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class CalculatorViewModel: ViewModel() {

    var numero1 = mutableStateOf("")
    var numero2 = mutableStateOf("")
    var resultado = mutableStateOf("")



    fun suma() {
        if (numero1.value.isNotEmpty() && numero2.value.isNotEmpty()) {
            resultado.value = (numero1.value.toDouble() + numero2.value.toDouble()).toString()
        } else {
            resultado.value = "Ingresa los dos números primero"
        }
    }

    fun resta() {
        if (numero1.value.isNotEmpty() && numero2.value.isNotEmpty()) {
            resultado.value = (numero1.value.toDouble() - numero2.value.toDouble()).toString()
        } else {
            resultado.value = "Ingresa los dos números primero"
        }
    }

    fun multiplicacion() {
        if (numero1.value.isNotEmpty() && numero2.value.isNotEmpty()) {
            resultado.value = (numero1.value.toDouble() * numero2.value.toDouble()).toString()
        } else {
            resultado.value = "Ingresa los dos números primero"
        }
    }

    fun division() {
        if (numero1.value.isNotEmpty() && numero2.value.isNotEmpty()) {
            val num2 = numero2.value.toDouble()
            if (num2 != 0.0) {
                resultado.value = (numero1.value.toDouble() / num2).toString()
            } else {
                resultado.value = "No se puede dividir entre cero"
            }
        } else {
            resultado.value = "Ingresa los dos números primero"
        }
    }

    fun porcentaje() {
        if (numero1.value.isNotEmpty() && numero2.value.isNotEmpty()) {
            resultado.value = ((numero1.value.toDouble() % numero2.value.toDouble())).toString()
        } else {
            resultado.value = "Ingresa los dos números primero"
        }
    }

    fun potencia() {
        if (numero1.value.isNotEmpty() && numero2.value.isNotEmpty()) {
            resultado.value = (Math.pow(numero1.value.toDouble(), numero2.value.toDouble())).toString()
        } else {
            resultado.value = "Ingresa los dos números primero"
        }
    }

}
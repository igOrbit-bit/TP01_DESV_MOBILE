package com.example.calculadora

import android.R
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    lateinit var number1: EditText
    lateinit var number2: EditText
    lateinit var resultado: EditText

    lateinit var somar: Button
    lateinit var subtrair: Button
    lateinit var multiplicar: Button
    lateinit var dividir: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        number1 = findViewById(R.id.idNumber1)
        number2 = findViewById(R.id.idNumber2)
        resultado = findViewById(R.id.idResultado)

        somar = findViewById(R.id.idAdicionar)
        subtrair = findViewById(R.id.idSubtrair)
        multiplicar = findViewById(R.id.idMultiplicar)
        dividir = findViewById(R.id.idDividir)

        somar.setOnClickListener {
            calcular("+")
        }

        subtrair.setOnClickListener {
            calcular("-")
        }

        multiplicar.setOnClickListener {
            calcular("*")
        }

        dividir.setOnClickListener {
            calcular("/")
        }
    }

    private fun calcular(op: String) {

        val t1 = number1.text.toString()
        val t2 = number2.text.toString()

        if (t1.isEmpty() || t2.isEmpty()) {
            resultado.setText("Preencha os campos")
            return
        }

        val n1 = t1.toDouble()
        val n2 = t2.toDouble()

        val res = when (op) {
            "+" -> n1 + n2
            "-" -> n1 - n2
            "*" -> n1 * n2
            "/" -> if (n2 != 0.0) n1 / n2 else {
                resultado.setText("Divisão por zero")
                return
            }
            else -> 0.0
        }

        resultado.setText(res.toString())
    }
}
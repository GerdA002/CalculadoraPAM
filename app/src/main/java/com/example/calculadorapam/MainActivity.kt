package com.example.calculadorapam

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.customview.view.AbsSavedState
import kotlin.time.Instant

class MainActivity : AppCompatActivity() {
    private lateinit var tvResultado: TextView
    private var numeroActual =""
    private var numeroAlmacenado=""
    private var operador=""
    private var nuevaOperacion= false

    override fun onCreate(savedInstanceState: Bundle?){
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvResultado= findViewById(R.id.tvResultado)

        //Inicializando Botones
        val btn0 = findViewById<Button>(R.id.btn0)
        val btn1 = findViewById<Button>(R.id.btn1)
        val btn2 = findViewById<Button>(R.id.btn2)
        val btn3 = findViewById<Button>(R.id.btn3)
        val btn4 = findViewById<Button>(R.id.btn4)
        val btn5 = findViewById<Button>(R.id.btn5)
        val btn6 = findViewById<Button>(R.id.btn6)
        val btn7 = findViewById<Button>(R.id.btn7)
        val btn8 = findViewById<Button>(R.id.btn8)
        val btn9 = findViewById<Button>(R.id.btn9)
        val btnPunto = findViewById<Button>(R.id.btnPunto)
        val btnSigno = findViewById<Button>(R.id.btnSigno)
        val btnSumar = findViewById<Button>(R.id.btnSumar)
        val btnRestar = findViewById<Button>(R.id.btnRestar)
        val btnMultiplicar = findViewById<Button>(R.id.btnMultiplicar)
        val btnDividir = findViewById<Button>(R.id.btnDividir)
        val btnRaiz = findViewById<Button>(R.id.btnRaiz)
        val btnCUadrado = findViewById<Button>(R.id.btnCuadrado)
        val btnIgual = findViewById<Button>(R.id.btnIgual)
        val btnLimpiar = findViewById<Button>(R.id.btnLimpiar)

        //Números
        val numeros = listOf(btn0, btn1, btn2,btn3,btn4,btn5,btn6,btn7,btn8,btn9)

        numeros.forEach { button ->
            button.setOnClickListener {
                if(nuevaOperacion){
                    numeroActual = ""
                    nuevaOperacion= false
                }
                numeroActual +=button.text
                actualizarDisplay(numeroActual)
            }
        }

        btnPunto.setOnClickListener {
            if(!numeroActual.contains(".")){
                if(numeroActual.isEmpty()) numeroActual = "0"
                numeroActual += "."
                actualizarDisplay(numeroActual)
            }
        }

        btnSigno.setOnClickListener {
            if(numeroActual.isNotEmpty() && numeroActual != "0"){
                if(numeroActual.startsWith("-")){
                    numeroActual = numeroActual.substring(1)
                }else{
                    numeroActual = "-$numeroActual"
                }
                actualizarDisplay(numeroActual)
            }
        }

        btnSumar.setOnClickListener {setOperador("+")}
        btnRestar.setOnClickListener {setOperador("-")}
        btnMultiplicar.setOnClickListener {setOperador("*")}
        btnDividir.setOnClickListener { setOperador("/") }

        btnIgual.setOnClickListener {
            if (numeroActual.isNotEmpty() && numeroAlmacenado.isNotEmpty() && operador.isNotEmpty()) {
                try {
                    val num1 = numeroAlmacenado.toDouble()
                    val num2 = numeroActual.toDouble()
                    var resultado = 0.0

                    when (operador) {
                        "+" -> resultado = num1 + num2
                        "-" -> resultado = num1 - num2
                        "*" -> resultado = num1 * num2
                        "/" -> {
                            if (num2 != 0.0) resultado = num1 / num2
                            else {
                                tvResultado.text = "Error"
                                return@setOnClickListener
                            }
                        }
                    }

                    numeroActual = resultado.toString()
                    actualizarDisplay(numeroActual)
                    numeroAlmacenado = numeroActual
                    nuevaOperacion = true
                    operador = ""
                } catch (e: Exception) {
                    tvResultado.text = "Error"
                }
            }
        }
    }

    private fun setOperador(op: String){
        if(numeroActual.isNotEmpty()){
            if(numeroAlmacenado.isEmpty()){
                numeroAlmacenado = numeroActual
            }else if(operador.isNotEmpty() && !nuevaOperacion){
                try{
                    val num1 = numeroAlmacenado.toDouble()
                    val num2 = numeroActual.toDouble()
                    var resultado = 0.0
                    when (operador){
                        "+" -> resultado = num1 + num2
                        "-" -> resultado = num1 - num2
                        "*" -> resultado = num1 * num2
                        "/" -> if(num2 !=0.0) resultado = num1 / num2
                    }
                    numeroAlmacenado = resultado.toString()
                    actualizarDisplay(numeroAlmacenado)
                }catch (e: Exception){}
            }
            operador = op
            nuevaOperacion = true
        }
    }
    private fun actualizarDisplay(valor: String){
        tvResultado.text = valor
        numeroActual =valor
    }

}
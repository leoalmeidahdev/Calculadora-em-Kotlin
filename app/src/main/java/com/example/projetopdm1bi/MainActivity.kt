package com.example.calculadora

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.projetopdm1bi.R


class MainActivity : AppCompatActivity() {

    private lateinit var txtResultado: TextView

    private var numero1 = 0.0
    private var operacao = ""
    private var novoNumero = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        txtResultado = findViewById(R.id.txtResultado)

        val botoes = listOf(
            R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3,
            R.id.btn4, R.id.btn5, R.id.btn6,
            R.id.btn7, R.id.btn8, R.id.btn9
        )

        // Repetição (exigência do trabalho)
        for (id in botoes) {
            val botao = findViewById<Button>(id)
            botao.setOnClickListener {
                digitarNumero(botao.text.toString())
            }
        }

        findViewById<Button>(R.id.btnMais).setOnClickListener { selecionarOperacao("+") }
        findViewById<Button>(R.id.btnMenos).setOnClickListener { selecionarOperacao("-") }
        findViewById<Button>(R.id.btnMultiplicar).setOnClickListener { selecionarOperacao("*") }
        findViewById<Button>(R.id.btnDividir).setOnClickListener { selecionarOperacao("/") }

        findViewById<Button>(R.id.btnIgual).setOnClickListener { calcular() }
        findViewById<Button>(R.id.btnC).setOnClickListener { limpar() }
    }

    private fun digitarNumero(num: String) {
        if (novoNumero) {
            txtResultado.text = num
            novoNumero = false
        } else {
            txtResultado.append(num)
        }
    }

    private fun selecionarOperacao(op: String) {
        numero1 = txtResultado.text.toString().toDouble()
        operacao = op
        novoNumero = true
    }

    private fun calcular() {
        val numero2 = txtResultado.text.toString().toDouble()
        var resultado = 0.0

        // if/else (exigência do trabalho)
        if (operacao == "+") {
            resultado = numero1 + numero2
        } else if (operacao == "-") {
            resultado = numero1 - numero2
        } else if (operacao == "*") {
            resultado = numero1 * numero2
        } else if (operacao == "/") {
            if (numero2 == 0.0) {
                txtResultado.text = "Erro: divisão por zero"
                return
            } else {
                resultado = numero1 / numero2
            }
        }

        txtResultado.text = resultado.toString()
        novoNumero = true
    }

    private fun limpar() {
        txtResultado.text = "0"
        numero1 = 0.0
        operacao = ""
        novoNumero = true
    }
}
package com.proj.calculadoraimc

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        val peso = findViewById<EditText>(R.id.inputPeso)
        val altura = findViewById<EditText>(R.id.inputAltura)



        val btn = findViewById<Button>(R.id.btnEnviar)
        val txtResultado = findViewById<TextView>(R.id.txtResultado)
        val imagem = findViewById<ImageView>(R.id.imgResultado)
        val indicador = findViewById<View>(R.id.indicadorIMC)
        val barra = findViewById<View>(R.id.barraIMC)

        btn.setOnClickListener {
            val p = peso.text.toString().toDoubleOrNull()
            val aCm = altura.text.toString().toDoubleOrNull()

            if (p == null || aCm == null || aCm == 0.0) {
                txtResultado.text = "Ta faltando preencher tudo baiano"
                return@setOnClickListener
            }

            val a = aCm / 100

            val imc = p / (a * a)

            val categoria: String
            val cor: Int
            val imgRes: Int

            when {
                imc < 16 -> {
                    categoria = "Magreza extrema"
                    cor = Color.RED
                    imgRes = R.drawable.magreza
                }
                imc < 18.5 -> {
                    categoria = "Magreza"
                    cor = Color.GREEN
                    imgRes = R.drawable.magreza_extrema
                }
                imc < 25 -> {
                    categoria = "Normal"
                    cor = Color.GREEN
                    imgRes = R.drawable.normal
                }
                imc < 30 -> {
                    categoria = "Sobrepeso"
                    cor = Color.YELLOW
                    imgRes = R.drawable.sobrepeso
                }
                else -> {
                    categoria = "Obesidade"
                    cor = Color.RED
                    imgRes = R.drawable.obeso
                }
            }

            txtResultado.text = "IMC: %.2f\nCategoria: %s".format(imc, categoria)
            txtResultado.setTextColor(cor)
            imagem.setImageResource(imgRes)

            barra.post {
                val largura = barra.width.toFloat()
                val imcLimitado = imc.coerceIn(10.0, 40.0).toFloat()
                val pos = ((imcLimitado - 10f) / 30f) * largura
                indicador.translationX = pos
            }
        }
    }
}

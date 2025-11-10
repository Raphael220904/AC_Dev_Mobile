package com.example.descubraseusuperheroi

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.*

class ResultadoActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_resultado)

        val heroName = intent.getStringExtra("HERO") ?: "Desconhecido"
        val tvHero = findViewById<TextView>(R.id.tvHero)
        val imgHero = findViewById<ImageView>(R.id.imgHero)
        val btnShare = findViewById<Button>(R.id.btnShare)
        val btnRetry = findViewById<Button>(R.id.btnRetry)

        tvHero.text = "Você é como o $heroName!"

        when (heroName) {
            "Homem de Ferro" -> imgHero.setImageResource(R.drawable.ironman)
            "Hulk" -> imgHero.setImageResource(R.drawable.hulk)
            "Homem-Aranha" -> imgHero.setImageResource(R.drawable.spiderman)
            else -> imgHero.setImageResource(R.drawable.captain)
        }

        btnShare.setOnClickListener {
            val shareIntent = Intent().apply {
                action = Intent.ACTION_SEND
                putExtra(Intent.EXTRA_TEXT, "Eu sou como o $heroName! E você?")
                type = "text/plain"
            }
            startActivity(Intent.createChooser(shareIntent, "Compartilhar via"))
        }

        btnRetry.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
        }
    }
}

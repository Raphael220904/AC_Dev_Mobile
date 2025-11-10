package com.example.descubraseusuperheroi

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.*

class QuizActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quiz)

        val rg1 = findViewById<RadioGroup>(R.id.radioGroup1)
        val rg2 = findViewById<RadioGroup>(R.id.radioGroup2)
        val btnResult = findViewById<Button>(R.id.btnResult)

        btnResult.setOnClickListener {
            val q1 = rg1.checkedRadioButtonId
            val q2 = rg2.checkedRadioButtonId
            var hero = "Capitão América"

            if (q1 == R.id.rbTech) hero = "Homem de Ferro"
            if (q1 == R.id.rbStrength) hero = "Hulk"
            if (q2 == R.id.rbSolo) hero = "Homem-Aranha"

            val intent = Intent(this, ResultadoActivity::class.java)
            intent.putExtra("HERO", hero)
            startActivity(intent)
        }
    }
}

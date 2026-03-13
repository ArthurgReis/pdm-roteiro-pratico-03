package com.example.pdm_roteiro_pratico_03

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val nomeInput: EditText = findViewById(R.id.edit)
        val botao: Button = findViewById(R.id.button)
        val textoCumprimento: TextView = findViewById(R.id.cumprimento)


        botao.setOnClickListener {
            val userName = nomeInput.text.toString()

            if (userName.isNotBlank()) {
                textoCumprimento.text = "Bem-vindo, $userName!"
                val imagem: ImageView = findViewById(R.id.image)
                imagem.setImageResource(R.drawable.ic_launcher_foreground)

                nomeInput.text.clear()
            } else {
                Toast.makeText(this, "Por favor, digite seu nome", Toast.LENGTH_SHORT).show()


            }
        }
    }
}

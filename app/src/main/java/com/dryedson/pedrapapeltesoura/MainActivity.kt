package com.dryedson.pedrapapeltesoura

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    fun selecionarPedra(view: android.view.View){
        verificarGanhador("pedra")
    }
    fun selecionarPapel(view: android.view.View){
        verificarGanhador("papel")
    }
    fun selecionarTesoura(view: android.view.View){
        verificarGanhador("tesoura")
    }
    private fun escolhaApp(): String {
        val opcoes = arrayOf("pedra", "papel", "tesoura")
        val escolhaApp = opcoes.random()
        val imageApp: ImageView = findViewById(R.id.image_app)

        // TODO: Atualizar a imagem com base na escolha do App. Exemplo:
        when (escolhaApp) {
            "pedra" -> imageApp.setImageResource(R.drawable.pedra)
            "papel" -> imageApp.setImageResource(R.drawable.papel)
            "tesoura" -> imageApp.setImageResource(R.drawable.tesoura)
         }

        return escolhaApp
    }

    private fun verificarGanhador(escolhaUsuario : String){
        val escolhaDoApp = escolhaApp()
        // TODO: Implementar a lógica para verificar o ganhador
        val resultado: TextView = findViewById(R.id.resultado)
        if(escolhaDoApp == escolhaUsuario){
            resultado.text = "Empate"
        }else if (escolhaUsuario == "pedra" && escolhaDoApp == "tesoura" ||
            escolhaUsuario == "papel" && escolhaDoApp == "pedra" ||
            escolhaUsuario == "tesoura" && escolhaDoApp == "papel"){
            resultado.text = "Você ganhou"
        }else{
            resultado.text = "Você perdeu"
        }


    }


}
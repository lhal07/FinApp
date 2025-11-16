package br.dev.stormborn.finapp

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.view.View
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
        val bundle = intent.extras
        if ( bundle != null ) {
            val lista = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                bundle.getParcelable("extrato", Extrato::class.java)
            } else {
                bundle.getParcelable("extrato")
            }

            if (lista != null) {
                extrato = lista
            }
        }
        println("=====  Extrato:")
        for(cad in extrato.cadastros)
        {
            println("=====  Cadastro:")
            println(cad?.description)
            println(cad?.value)
            println(cad?.isCredit)
        }
    }

    var extrato: Extrato = Extrato()

    fun goCadastroActivity(view: View)
    {
        val intent = Intent(this, CadastroActivity::class.java)
        intent.putExtra("extrato",extrato)
        startActivity(intent)
    }

    fun goExtratoActivity(view: View)
    {
        val intent = Intent(this, ExtratoActivity::class.java)
        intent.putExtra("extrato",extrato)
        startActivity(intent)
    }

    fun sair(view: View)
    {
        finishAffinity()
    }
}
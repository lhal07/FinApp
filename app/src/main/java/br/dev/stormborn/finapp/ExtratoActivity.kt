package br.dev.stormborn.finapp

import android.os.Build
import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ExtratoActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_extrato)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val bundle = intent.extras
        if ( bundle != null ) {
            println("=====  Got extrato!")
            val dados = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                bundle.getParcelable("extrato", Extrato::class.java)
            } else {
                bundle.getParcelable("extrato")
            }
            if (dados != null) {
                extrato = dados
            }
        }
        println("=====  Extrato:")
        for(cad in extrato.cadastros)
        {
            println("=====  Cadastro:")
            println(cad.description)
            println(cad.value)
            println(cad.isCredit)
        }

        val cadastrosFormatados: ArrayList<String> = ArrayList()
        for (cad in extrato.cadastros) {
            val valorFormatado = "R$ %.2f".format(cad.value)
            val tipo = if (cad.isCredit) "Crédito" else "Débito"

            val linhaCompleta = "${cad.description} ($tipo)\n$valorFormatado"
            cadastrosFormatados.add(linhaCompleta)
        }

        val listView = findViewById<ListView>(R.id.listView)
        val adapter = ArrayAdapter<String>(this, android.R.layout.simple_list_item_1, cadastrosFormatados)
        listView.adapter = adapter
    }

    var extrato : Extrato = Extrato()

    fun voltar(view: View) {
        finish()
    }
}
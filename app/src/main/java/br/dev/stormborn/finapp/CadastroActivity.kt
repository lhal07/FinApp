package br.dev.stormborn.finapp

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.RadioGroup
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class CadastroActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_cadastro)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val bundle = intent.extras
        if ( bundle != null ) {
            println("=====  Got extrato")
            var dados = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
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
            println(cad?.description)
            println(cad?.value)
            println(cad?.isCredit)
        }
    }

    var extrato : Extrato = Extrato()

    fun cadastrar(view: View) {
        val descrInput = findViewById<EditText>(R.id.editTextDescricao)
        val valorInput = findViewById<EditText>(R.id.editTextNumberDecimal)
        val radioGroup = findViewById<RadioGroup>(R.id.radioGroup)
        val isCredit :Boolean = radioGroup.checkedRadioButtonId == R.id.radioButtonCredito
        val cadastro = Cadastro(
            descrInput.text.toString(),
            valorInput.text.toString().toDouble(),
            isCredit
        )
        extrato.cadastros.add(cadastro)
        val intent = Intent(this, MainActivity::class.java)
        intent.putExtra("extrato",extrato)
        startActivity(intent)
        finish()
    }
}
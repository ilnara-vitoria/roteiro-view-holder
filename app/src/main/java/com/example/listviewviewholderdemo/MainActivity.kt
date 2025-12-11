package com.example.listviewviewholderdemo

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ListView
import android.widget.Toast

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val listView: ListView = findViewById(R.id.listView_problema)

        // 1. Criar a fonte de dados (1.000 itens)
        val listaDeItens = ArrayList<String>()
        for (i in 1..1000) {
            listaDeItens.add("Item número $i")
        }

        // 2. Criar e ligar nosso Adapter Ingênuo
        val adapter = AdapterOtimizado(this, listaDeItens)
        listView.adapter = adapter

        // 3. Clique no item
        listView.setOnItemClickListener { _, _, position, _ ->
            val itemClicado = listaDeItens[position]

            Toast.makeText(
                this,
                "Você clicou no: $itemClicado",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}

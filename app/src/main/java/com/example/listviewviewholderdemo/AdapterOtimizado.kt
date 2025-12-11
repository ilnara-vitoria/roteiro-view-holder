package com.example.listviewviewholderdemo

import android.content.Context
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView

class AdapterOtimizado(
    private val context: Context,
    private val dados: List<String>
) : BaseAdapter() {

    private val layoutInflater = LayoutInflater.from(context)

    // ViewHolder guarda referências das views
    private class ViewHolder(view: View) {
        val imagem: ImageView = view.findViewById(R.id.item_imagem)
        val texto: TextView = view.findViewById(R.id.item_texto)
        // findViewById é chamado apenas aqui
    }

    override fun getCount(): Int {
        return dados.size
    }

    override fun getItem(position: Int): Any {
        return dados[position]
    }

    override fun getItemId(position: Int): Long {
        return position.toLong()
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val view: View
        val viewHolder: ViewHolder

        if (convertView == null) {
            // Não há view para reutilizar, inflar uma nova
            Log.d("AdapterOtimizado", "SOLUÇÃO 1: Inflou um NOVO XML para a posição $position")
            view = layoutInflater.inflate(R.layout.layout_item_linha, parent, false)
            viewHolder = ViewHolder(view)
            view.tag = viewHolder
            Log.d("AdapterOtimizado", "SOLUÇÃO 2: findViewById() chamado UMA SÓ VEZ para a posição $position")
        } else {
            // Reutilizando view existente
            Log.d("AdapterOtimizado", ">>> REUTILIZANDO view existente para a posição $position <<<")
            view = convertView
            viewHolder = view.tag as ViewHolder
        }

        val item = dados[position]
        viewHolder.texto.text = item

        return view
    }
}

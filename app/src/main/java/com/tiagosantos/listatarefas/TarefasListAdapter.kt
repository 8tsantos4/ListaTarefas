package com.tiagosantos.listatarefas

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.CheckBox
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class TarefasListAdapter (val tar: ArrayList<tarefasDados>): RecyclerView.Adapter<TarefasListAdapter.TarefasViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): TarefasViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_tarefas, parent, false)

        return TarefasViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: TarefasViewHolder,
        position: Int
    ) {
        val tarefa = tar[position]

        holder.task.text = tarefa.tarefa
        holder.prio.text = tarefa.prioridade

        // Actualiza o modelo quando o checkbox muda
        holder.checkbox.setOnCheckedChangeListener { _, isChecked ->
            tarefa.feito = isChecked
        }

        // Clicar no botão apagar
        holder.erase.setOnClickListener {
            tar.removeAt(position)
            notifyItemRemoved(position)
        }

    }

    override fun getItemCount(): Int {
        return tar.size
    }

    class TarefasViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        val task: TextView = itemView.findViewById(R.id.lbnTarefa)
        val prio: TextView = itemView.findViewById(R.id.lbnPrio)
        val checkbox: CheckBox = itemView.findViewById(R.id.checkFeito)
        val erase: Button = itemView.findViewById(R.id.btnApagar)
    }
}
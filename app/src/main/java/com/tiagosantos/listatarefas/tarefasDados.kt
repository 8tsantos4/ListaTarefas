package com.tiagosantos.listatarefas

data class tarefasDados(
    val tarefa: String,
    val prioridade: String,
    var feito: Boolean = false
)

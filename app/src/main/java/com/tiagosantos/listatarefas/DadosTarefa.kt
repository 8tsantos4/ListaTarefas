package com.tiagosantos.listatarefas

class DadosTarefa {

    val dadosTarefa = ArrayList<tarefasDados> ()


    fun adicionarTarefa(tarefa: String, prio: String){
        dadosTarefa.add(tarefasDados(tarefa, prio))
    }
}
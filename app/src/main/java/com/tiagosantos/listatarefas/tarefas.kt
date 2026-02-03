package com.tiagosantos.listatarefas

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.tiagosantos.listatarefas.databinding.ActivityTarefasBinding

class tarefas : AppCompatActivity() {
    private val binding by lazy { ActivityTarefasBinding.inflate(layoutInflater)}

    private lateinit var adapter: TarefasListAdapter
    private val dados = DadosTarefa()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)

        // Mensagem de Boas vindas com intent do user
        val nomeUser = intent.getStringExtra("user")

        if (!nomeUser.isNullOrEmpty()) {
            binding.mensagemBoas.text = "BEM-VINDO, ${nomeUser.uppercase()}!"
        } else {
            binding.mensagemBoas.text = "BEM-VINDO!"
        }


        // Configura RecyclerView

        adapter = TarefasListAdapter(dados.dadosTarefa)
        binding.recyclerViewTar.layoutManager = LinearLayoutManager(this)
        binding.recyclerViewTar.adapter = adapter


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Clicar no botão inserir
        binding.btnInserir.setOnClickListener {
            val tarefaTexto = binding.editTarefa.text.toString()

            if (tarefaTexto.isNotEmpty()) {
                // Verifica prioridade seleccionada
                val prioridade = when {
                    binding.raBtnAlta.isChecked -> "Alta"
                    binding.raBtnMedia.isChecked -> "Média"
                    binding.raBtnBaixa.isChecked -> "Baixa"
                    else -> "Sem prioridade"
                }

                // Adiciona no repositório de dados
                dados.adicionarTarefa(tarefaTexto, prioridade)

                // Actualiza RecyclerView
                adapter.notifyItemInserted(dados.dadosTarefa.size - 1)

                Toast.makeText(this, "Tarefa adicionada!", Toast.LENGTH_SHORT).show()

                // Limpa campo de editar tarefa
                binding.editTarefa.text.clear()
            } else {
                Toast.makeText(this, "Digite uma tarefa!", Toast.LENGTH_SHORT).show()
            }
        }

        // Clicar no botão sair
        binding.btnSair.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}
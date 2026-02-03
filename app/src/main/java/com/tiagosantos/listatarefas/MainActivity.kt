package com.tiagosantos.listatarefas

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.tiagosantos.listatarefas.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private val binding by lazy { ActivityMainBinding.inflate(layoutInflater) }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Clicar no botão LOGIN
        binding.btnLogin.setOnClickListener {
            val user = binding.editUser.text.toString().trim()
            val pass = binding.editPass.text.toString().trim()

            if (user.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Preencha Username e Password!", Toast.LENGTH_SHORT).show()
            } else if (user == "admin" && pass == "1234") {
                // Passa para a tela de tarefas
                val intent = Intent(this, tarefas::class.java)
                intent.putExtra("user",user)
                startActivity(intent)

            } else {
                Toast.makeText(this, "Username ou Password inválido!", Toast.LENGTH_SHORT).show()
            }
        }

    }
}
package com.example.login_mvc.View

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.login_mvc.R
import com.example.login_mvc.Controller.LoginController

class MainActivity : AppCompatActivity(), LoginController.LoginCallback{

    private lateinit var etEmail: EditText
    private lateinit var etPassword: EditText
    private lateinit var controller: LoginController

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // Inicialización de componentes
        etEmail = findViewById<EditText>(R.id.etEmail)
        etPassword = findViewById<EditText>(R.id.etPassword)
        val btnlogin = findViewById<Button>(R.id.btnLogin)

        // Instanciamos el controlador pasando el contexto como callback

        controller = LoginController(this)

        btnlogin.setOnClickListener {

            val email = etEmail.text.toString()
            val pass = etPassword.text.toString()
            controller.login(email,pass)
        }



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


    }

    override  fun onSucess(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }

    override fun onError(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}
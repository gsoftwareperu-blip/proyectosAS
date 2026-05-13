package com.example.login_mvc.Controller

import android.os.Message
import com.example.login_mvc.Model.User

class LoginController (private val callback: LoginCallback) {

    interface LoginCallback{
        fun onSucess(message: String)
        fun onError(message: String)
    }

    fun login(email: String, pass: String)
    {
        val  user = User(email,pass)
        when{
            email.isEmpty() || pass.isEmpty() -> callback.onError("Campos Vacios")
            user.isValid()-> callback.onSucess("!Bienvenido")
            else -> callback.onError("Credenciales Incorrectas")
        }
    }
}
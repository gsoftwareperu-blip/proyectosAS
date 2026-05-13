package com.example.login_mvc.Model

data class User(val email: String, val pass: String )
{
    fun isValid(): Boolean{
        return email== "admin@sistemas.pe" && pass =="123"
    }
}

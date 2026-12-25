package com.lucie.projet_polyhome

import android.os.Bundle
import android.view.View
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class RegisterActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)
    }

    public fun goToLogin(view: View) {
        finish()
    }

    public fun register(view: View)
    {
        val loginField = findViewById<EditText>(R.id.txtLoginRegister)
        val loginValue = loginField.text.toString()
        val passwordField = findViewById<EditText>(R.id.txtPasswordRegister)
        val passwordValue = passwordField.text.toString()
        val user = RegisterData(loginValue, passwordValue)

        Api().post<RegisterData>("https://polyhome.lesmoulinsdudev.com/api/users/register", user, ::registerSuccess)
    }

    private fun registerSuccess(responseCode: Int) {
        if (responseCode == 200) {
            finish()
        }
    }
}
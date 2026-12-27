package com.lucie.projet_polyhome

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)
    }

    public fun goToRegister(view: View)
    {
        val intent = Intent(this, RegisterActivity::class.java);
        startActivity(intent);
    }

    public fun login(view: View)
    {
        val loginField = findViewById<EditText>(R.id.txtLogin)
        val loginValue = loginField.text.toString()
        val passwordField = findViewById<EditText>(R.id.txtPassword)
        val passwordValue = passwordField.text.toString()
        val auth = LoginData(loginValue, passwordValue)

        Api().post<LoginData, LoginResponse>("https://polyhome.lesmoulinsdudev.com/api/users/auth", auth, ::loginSuccess)
    }

    private fun loginSuccess(responseCode: Int, response: LoginResponse?)
    {
        if(responseCode == 200){
            val intent = Intent(this, DevicesActivity::class.java);
            intent.putExtra("token_login",response?.token);
            startActivity(intent);
        }
    }
}
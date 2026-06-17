package com.example.belajarandroid

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class SignUpActivity : AppCompatActivity() {

    private val userDao by lazy {
        DatabaseHelper.getDatabase(this).userDao()
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sign_up)


        val btnBack = findViewById<Button>(R.id.btnBack)
        btnBack.setOnClickListener {
            val intentLogin = Intent(this, MainActivity::class.java)
            startActivity(intentLogin)
            finish()
        }
        val btnSaveSignUp = findViewById<Button>(R.id.btnSaveSignUp)
        btnSaveSignUp.setOnClickListener {

            val inputUsername = findViewById<EditText>(R.id.inputUsername).text.toString()
            val inputFirstname = findViewById<EditText>(R.id.inputFirstname).text.toString()
            val inputLastname = findViewById<EditText>(R.id.inputLastname).text.toString()
            val inputPassword = findViewById<EditText>(R.id.inputPassword).text.toString()

            val user = User(
                username = inputUsername,
                firstname = inputFirstname,
                lastname = inputLastname,
                password = inputPassword
            )
            lifecycleScope.launch {
                try {
                    userDao.signup(user)
                    Toast.makeText(this@SignUpActivity,
                        "Data Berhasil Disimpan", Toast.LENGTH_LONG).show()
                }catch (e: Exception){
                    Toast.makeText(this@SignUpActivity,
                        "Terjadi Kesalahan Pendaftaran", Toast.LENGTH_LONG).show()
                }

        }


        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}
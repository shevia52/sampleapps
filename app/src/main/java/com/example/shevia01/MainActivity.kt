package com.example.shevia01

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var dbHelper: UserDatabaseHelper



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        dbHelper = UserDatabaseHelper(this)
        val etUsername = findViewById<EditText>(R.id.text2)
        val etpassword = findViewById<EditText>(R.id.text3)
        val btnlogin = findViewById<Button>(R.id.tomlogin)

        btnlogin.setOnClickListener {
            val username = etUsername.text.toString()
            val password = etUsername.text.toString()

            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "harap isi semua fileld", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val  isvalid = dbHelper.checkUser(username, password)
            if (isvalid) {
                Toast.makeText(this, "login berhasil", Toast.LENGTH_SHORT).show()
                val intent = Intent(this, halamanutama::class.java)

                intent.putExtra("username", username) // kirim data user
                startActivity(intent)
                // Tutup loginActivity agar tidak balik pakai tombol back
                finish()
            } else {
                Toast.makeText(this, "login gagal: user tidak ditemukan", Toast.LENGTH_SHORT).show()
            }
        }


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}
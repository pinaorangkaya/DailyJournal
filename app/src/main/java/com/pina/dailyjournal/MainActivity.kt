package com.pina.dailyjournal

import android.content.Context
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private val PREFS_NAME = "AppPreferences"
    private val KEY_USER_NAME = "user_name"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val prefs = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val journalManager = JournalManager(this)

        val etTitle = findViewById<EditText>(R.id.etTitle)
        val etContent = findViewById<EditText>(R.id.etContent)
        val btnSave = findViewById<Button>(R.id.btnSave)

        val savedName = prefs.getString(KEY_USER_NAME, "Mahasiswa Universitas Pertamina")
        Toast.makeText(this, "Selamat datang, $savedName!", Toast.LENGTH_LONG).show()

        btnSave.setOnClickListener {
            val title = etTitle.text.toString().trim()
            val content = etContent.text.toString().trim()

            if (title.isNotEmpty() && content.isNotEmpty()) {
                journalManager.saveEntry(title, content)

                Toast.makeText(this, "Jurnal berhasil disimpan!", Toast.LENGTH_SHORT).show()

                etTitle.text.clear()
                etContent.text.clear()
            } else {
                Toast.makeText(this, "Judul dan konten harus diisi ya cantik!", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun updateUserName(newName: String) {
        val prefs = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit().putString(KEY_USER_NAME, newName).apply()
    }
}
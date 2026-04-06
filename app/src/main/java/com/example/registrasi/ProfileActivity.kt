package com.example.registrasi

import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        val tvNama = findViewById<TextView>(R.id.tvNama)
        val tvNim = findViewById<TextView>(R.id.tvNim)
        val tvProdi = findViewById<TextView>(R.id.tvProdi)
        val tvJenisKelamin = findViewById<TextView>(R.id.tvJenisKelamin)
        val tvHobi = findViewById<TextView>(R.id.tvHobi)
        val btnKembali = findViewById<Button>(R.id.btnKembali)

        val dataUser = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getParcelableExtra("DATA_USER", UserProfile::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra("DATA_USER")
        }

        if (dataUser != null) {
            tvNama.text = dataUser.namaLengkap
            tvNim.text = dataUser.nim
            tvProdi.text = dataUser.programStudi
            tvJenisKelamin.text = dataUser.jenisKelamin
            tvHobi.text = dataUser.hobi
        }

        btnKembali.setOnClickListener {
            finish()
        }
    }
}
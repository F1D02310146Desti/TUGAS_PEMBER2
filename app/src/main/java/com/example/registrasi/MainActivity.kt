package com.example.registrasi

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etNama = findViewById<EditText>(R.id.etNama)
        val etNim = findViewById<EditText>(R.id.etNim)
        val spinnerProdi = findViewById<Spinner>(R.id.spinnerProdi)
        val rgJenisKelamin = findViewById<RadioGroup>(R.id.rgJenisKelamin)
        val rbLaki = findViewById<RadioButton>(R.id.rbLaki)
        val rbPerempuan = findViewById<RadioButton>(R.id.rbPerempuan)
        val cbMembaca = findViewById<CheckBox>(R.id.cbMembaca)
        val cbOlahraga = findViewById<CheckBox>(R.id.cbOlahraga)
        val cbMusik = findViewById<CheckBox>(R.id.cbMusik)
        val btnTampilkan = findViewById<Button>(R.id.btnTampilkan)
        val btnReset = findViewById<Button>(R.id.btnReset)

        val daftarProdi = arrayOf(
            "Pilih Program Studi",
            "Teknik Informatika",
            "Sistem Informasi",
            "Teknik Elektro",
            "Teknik Sipil",
            "Ilmu Hukum"
        )

        val adapterSpinner = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            daftarProdi
        )
        adapterSpinner.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerProdi.adapter = adapterSpinner

        btnTampilkan.setOnClickListener {
            val nama = etNama.text.toString().trim()
            val nim = etNim.text.toString().trim()
            val prodi = spinnerProdi.selectedItem.toString()

            if (nama.isEmpty()) {
                etNama.error = "Nama lengkap tidak boleh kosong"
                etNama.requestFocus()
                return@setOnClickListener
            }

            if (nim.isEmpty()) {
                etNim.error = "NIM tidak boleh kosong"
                etNim.requestFocus()
                return@setOnClickListener
            }

            if (prodi == "Pilih Program Studi") {
                Toast.makeText(this, "Silakan pilih program studi", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val jenisKelamin = when (rgJenisKelamin.checkedRadioButtonId) {
                R.id.rbLaki -> rbLaki.text.toString()
                R.id.rbPerempuan -> rbPerempuan.text.toString()
                else -> ""
            }

            if (jenisKelamin.isEmpty()) {
                Toast.makeText(this, "Silakan pilih jenis kelamin", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val daftarHobi = mutableListOf<String>()

            if (cbMembaca.isChecked) daftarHobi.add(cbMembaca.text.toString())
            if (cbOlahraga.isChecked) daftarHobi.add(cbOlahraga.text.toString())
            if (cbMusik.isChecked) daftarHobi.add(cbMusik.text.toString())

            if (daftarHobi.isEmpty()) {
                Toast.makeText(this, "Silakan pilih minimal satu hobi", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val hobiGabungan = daftarHobi.joinToString(", ")

            val dataUser = UserProfile(
                namaLengkap = nama,
                nim = nim,
                programStudi = prodi,
                jenisKelamin = jenisKelamin,
                hobi = hobiGabungan
            )

            val intent = Intent(this, ProfileActivity::class.java)
            intent.putExtra("DATA_USER", dataUser)
            startActivity(intent)
        }

        btnReset.setOnClickListener {
            etNama.text.clear()
            etNim.text.clear()
            spinnerProdi.setSelection(0)
            rgJenisKelamin.clearCheck()
            cbMembaca.isChecked = false
            cbOlahraga.isChecked = false
            cbMusik.isChecked = false

            Toast.makeText(this, "Form berhasil direset", Toast.LENGTH_SHORT).show()
        }
    }
}
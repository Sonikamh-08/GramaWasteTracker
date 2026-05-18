package com.example.gramawastetracker

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class ReportActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_report)

        val etLocation = findViewById<EditText>(R.id.etLocation)
        val spinnerType = findViewById<Spinner>(R.id.spinnerType)
        val btnSubmit = findViewById<Button>(R.id.btnSubmit)

        val wasteTypes = arrayOf("Dry Waste", "Wet Waste", "Plastic Waste")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, wasteTypes)
        spinnerType.adapter = adapter

        btnSubmit.setOnClickListener {
            val location = etLocation.text.toString().trim()
            val type = spinnerType.selectedItem.toString()

            if (location.isEmpty()) {
                etLocation.error = "Enter location"
                return@setOnClickListener
            }

            val intent = Intent(this, ListActivity::class.java)
            intent.putExtra("location", location)
            intent.putExtra("type", type)
            startActivity(intent)
        }
    }
}
package com.example.gramawastetracker

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MapActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_map)

        val etLocation = findViewById<EditText>(R.id.etLocation)
        val spinnerWasteType = findViewById<Spinner>(R.id.spinnerWasteType)
        val btnSubmit = findViewById<Button>(R.id.btnSubmit)

        val wasteTypes = arrayOf(
            "Select Waste Type",
            "Wet Waste",
            "Dry Waste",
            "Plastic Waste",
            "Medical Waste"
        )

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            wasteTypes
        )

        spinnerWasteType.adapter = adapter

        btnSubmit.setOnClickListener {

            val location = etLocation.text.toString().trim()
            val wasteType = spinnerWasteType.selectedItem.toString()

            if (location.isEmpty()) {
                etLocation.error = "Enter location"

            } else if (wasteType == "Select Waste Type") {
                Toast.makeText(
                    this,
                    "Please select waste type",
                    Toast.LENGTH_SHORT
                ).show()

            } else {
                Toast.makeText(
                    this,
                    "Report Submitted Successfully",
                    Toast.LENGTH_SHORT
                ).show()

                val intent = Intent(this, ReportActivity::class.java)
                startActivity(intent)
            }
        }
    }
}
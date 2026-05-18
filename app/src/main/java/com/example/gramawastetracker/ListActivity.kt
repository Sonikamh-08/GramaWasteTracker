package com.example.gramawastetracker

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ListActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_list)

        val tvList = findViewById<TextView>(R.id.tvList)

        tvList.text = """
            Reported Waste List

            1. Temple Area - Dry Waste
            2. Bus Stop - Wet Waste
        """.trimIndent()
    }
}
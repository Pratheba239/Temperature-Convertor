package com.example.temperatureconverter

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val temperature = findViewById<EditText>(R.id.etTemperature)
        val btnCtoF = findViewById<Button>(R.id.btnCtoF)
        val btnFtoC = findViewById<Button>(R.id.btnFtoC)
        val result = findViewById<TextView>(R.id.tvResult)

        btnCtoF.setOnClickListener {
            if (temperature.text.isNotEmpty()) {
                val celsius = temperature.text.toString().toDouble()
                val fahrenheit = (celsius * 9/5) + 32
                result.text = "Fahrenheit: %.2f °F".format(fahrenheit)
            } else {
                result.text = "Please enter temperature"
            }
        }

        btnFtoC.setOnClickListener {
            if (temperature.text.isNotEmpty()) {
                val fahrenheit = temperature.text.toString().toDouble()
                val celsius = (fahrenheit - 32) * 5/9
                result.text = "Celsius: %.2f °C".format(celsius)
            } else {
                result.text = "Please enter temperature"
            }
        }
    }
}
package com.example.cleanarch.presentation.ui

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import com.example.cleanarch.R

class WeatherActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_weather)

        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Погода (Москва)"

        findViewById<TextView>(R.id.tvWeatherInfo).text = "Сегодня солнечно, +23°C"
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}

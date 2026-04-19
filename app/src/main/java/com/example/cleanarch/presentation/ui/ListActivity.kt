package com.example.cleanarch.presentation.ui

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.cleanarch.R
import com.example.cleanarch.presentation.adapters.CarAdapter
import com.example.cleanarch.data.model.Car

class ListActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_list)

        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Список автомобилей"

        val recyclerView = findViewById<RecyclerView>(R.id.rvCars)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val cars = listOf(
            Car("Toyota", "Camry", 2022, "Надёжный седан", 2_500_000, 0),
            Car("BMW", "X5", 2021, "Премиум внедорожник", 5_800_000, 0),
            Car("Lada", "Vesta", 2023, "Бюджетный вариант", 1_200_000, 0)
        )
        recyclerView.adapter = CarAdapter(cars)
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}

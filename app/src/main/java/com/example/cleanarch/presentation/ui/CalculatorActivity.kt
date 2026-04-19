package com.example.cleanarch.presentation.ui

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.lifecycle.ViewModelProvider
import com.example.cleanarch.R
import com.example.cleanarch.data.repository.CalculatorRepositoryImpl
import com.example.cleanarch.domain.usecase.EvaluateExpressionUseCase
import com.example.cleanarch.presentation.viewmodel.CalculatorViewModel

class CalculatorActivity : AppCompatActivity() {

    private lateinit var viewModel: CalculatorViewModel
    private lateinit var etExpression: EditText
    private lateinit var tvResult: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_calculator)

        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Калькулятор"

        etExpression = findViewById(R.id.etExpression)
        tvResult = findViewById(R.id.tvResult)

        val repository = CalculatorRepositoryImpl()
        val useCase = EvaluateExpressionUseCase(repository)
        viewModel = ViewModelProvider(this, object : ViewModelProvider.Factory {
            override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                @Suppress("UNCHECKED_CAST")
                return CalculatorViewModel(useCase) as T
            }
        })[CalculatorViewModel::class.java]

        viewModel.result.observe(this) { result ->
            tvResult.text = "Результат: $result"
        }
        viewModel.error.observe(this) { error ->
            tvResult.text = error ?: ""
        }

        findViewById<Button>(R.id.btnEvaluate).setOnClickListener {
            val expr = etExpression.text.toString()
            if (expr.isNotBlank()) {
                viewModel.evaluateExpression(expr)
            } else {
                tvResult.text = "Введите выражение"
            }
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}

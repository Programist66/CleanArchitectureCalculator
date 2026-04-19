package com.example.cleanarch.domain.repository

interface CalculatorRepository {
    fun evaluate(expression: String): Double
}

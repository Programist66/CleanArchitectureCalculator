package com.example.cleanarch.domain.usecase

import com.example.cleanarch.domain.repository.CalculatorRepository

class EvaluateExpressionUseCase(private val repository: CalculatorRepository) {
    operator fun invoke(expression: String): Double {
        return repository.evaluate(expression)
    }
}

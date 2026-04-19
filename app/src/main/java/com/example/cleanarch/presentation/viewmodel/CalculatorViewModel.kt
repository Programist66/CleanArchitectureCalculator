package com.example.cleanarch.presentation.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cleanarch.domain.usecase.EvaluateExpressionUseCase
import kotlinx.coroutines.launch

class CalculatorViewModel(private val evaluateUseCase: EvaluateExpressionUseCase) : ViewModel() {

    private val _result = MutableLiveData<String>()
    val result: LiveData<String> = _result

    private val _error = MutableLiveData<String>()
    val error: LiveData<String> = _error

    fun evaluateExpression(expression: String) {
        viewModelScope.launch {
            try {
                val res = evaluateUseCase(expression)
                _result.value = res.toString()
                _error.value = null
            } catch (e: IllegalArgumentException) {
                _error.value = e.message
                _result.value = null
            } catch (e: Exception) {
                _error.value = "Ошибка вычисления"
                _result.value = null
            }
        }
    }
}

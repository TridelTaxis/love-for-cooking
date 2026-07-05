package com.example.lab2_g10_mad.domain.util

sealed class OperationResult<out T>() {
    data class Success<out T>(val data: T): OperationResult<T>()
    data class Error(val message: String): OperationResult<Nothing>()
}
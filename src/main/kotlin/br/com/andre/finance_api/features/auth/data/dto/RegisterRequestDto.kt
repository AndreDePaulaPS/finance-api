package br.com.andre.finance_api.features.auth.data.dto

data class RegisterRequestDto(
    val name: String,
    val email: String,
    val password: String,
    val confirmPassword: String
)

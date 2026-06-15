package br.com.andre.finance_api.features.auth.data.dto

data class LoginRequestDto(
    val email: String,
    val password: String
)

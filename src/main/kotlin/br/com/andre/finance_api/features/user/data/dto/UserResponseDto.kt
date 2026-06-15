package br.com.andre.finance_api.features.user.data.dto

import java.util.UUID

data class UserResponseDto(
    val id: UUID?,
    val name: String,
    val email: String,
    val premium: Boolean,
)

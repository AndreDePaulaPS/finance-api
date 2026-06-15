package br.com.andre.finance_api.features.auth.data.dto

import br.com.andre.finance_api.features.user.data.dto.UserResponseDto

data class AuthResponseDto(
    val accessToken: String,
    val refreshToken: String,
    val expiresIn: Long,
    val user: UserResponseDto
)

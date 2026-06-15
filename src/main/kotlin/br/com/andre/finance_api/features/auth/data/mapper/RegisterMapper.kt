package br.com.andre.finance_api.features.auth.data.mapper

import br.com.andre.finance_api.features.auth.data.dto.RegisterRequestDto
import br.com.andre.finance_api.features.user.domain.entity.UserEntity

fun RegisterRequestDto.toEntity(): UserEntity {
    return UserEntity(
        name = name,
        email = email,
        password = password,
        premium = false
    )
}
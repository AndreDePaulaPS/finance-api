package br.com.andre.finance_api.features.user.data.mapper

import br.com.andre.finance_api.features.user.data.dto.UserResponseDto
import br.com.andre.finance_api.features.user.domain.entity.UserEntity

fun UserEntity.toResponse(): UserResponseDto {
    return UserResponseDto(
        id = id,
        name =  name,
        email = email,
        premium = premium,
    )
}


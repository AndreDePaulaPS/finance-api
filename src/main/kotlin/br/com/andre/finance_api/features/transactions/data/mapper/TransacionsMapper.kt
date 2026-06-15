package br.com.andre.finance_api.features.transactions.data.mapper

import br.com.andre.finance_api.features.transactions.data.dto.TransactionRequestDto
import br.com.andre.finance_api.features.transactions.data.dto.TransactionResponseDto
import br.com.andre.finance_api.features.transactions.domain.entity.TransactionEntity
import br.com.andre.finance_api.features.user.domain.entity.UserEntity

fun TransactionEntity.toResponse(): TransactionResponseDto {
    return TransactionResponseDto(
        id = id!!,
        title = title,
        amount = amount,
        category = category,
        date = date,
    )
}

fun TransactionRequestDto.toEntity(userEntity: UserEntity): TransactionEntity {
    return TransactionEntity(
        title = description,
        amount = amount,
        category = category,
        date = date,
        user = userEntity
    )
}
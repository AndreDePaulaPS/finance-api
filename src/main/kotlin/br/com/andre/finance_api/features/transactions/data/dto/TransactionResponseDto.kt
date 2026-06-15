package br.com.andre.finance_api.features.transactions.data.dto

import java.math.BigDecimal
import java.time.LocalDateTime
import java.util.UUID

data class TransactionResponseDto(
    val id: UUID,
    val title: String,
    val amount: BigDecimal,
    val category: String,
    val date: LocalDateTime
)

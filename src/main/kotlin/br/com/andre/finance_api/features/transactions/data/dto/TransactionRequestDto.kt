package br.com.andre.finance_api.features.transactions.data.dto

import java.math.BigDecimal
import java.time.LocalDateTime

data class TransactionRequestDto(
    val amount: BigDecimal,
    val description: String,
    val category: String,
    val date : LocalDateTime
)

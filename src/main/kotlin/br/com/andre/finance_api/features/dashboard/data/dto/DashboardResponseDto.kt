package br.com.andre.finance_api.features.dashboard.data.dto

import br.com.andre.finance_api.features.transactions.data.dto.TransactionResponseDto
import java.math.BigDecimal

data class DashboardResponseDto(
    val balance: BigDecimal,
    val expenses: BigDecimal,
    val income: BigDecimal,
    val recentTransactions: List<TransactionResponseDto>
)

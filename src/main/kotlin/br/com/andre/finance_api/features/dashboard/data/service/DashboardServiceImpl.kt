package br.com.andre.finance_api.features.dashboard.data.service

import br.com.andre.finance_api.features.dashboard.data.dto.DashboardResponseDto
import br.com.andre.finance_api.features.dashboard.domain.contract.IDashboardService
import br.com.andre.finance_api.features.transactions.data.mapper.toResponse
import br.com.andre.finance_api.features.transactions.domain.repository.ITransactionRepository
import org.springframework.stereotype.Service
import java.math.BigDecimal
import java.util.UUID

@Service
class DashboardServiceImpl(
    private val transactionsRepository: ITransactionRepository
): IDashboardService {
    override fun getDashboard(userId: UUID): DashboardResponseDto {
        val transactions = transactionsRepository.findByUserId(userId)

        val income = transactions.filter { it.amount > BigDecimal.ZERO }.sumOf { it.amount.abs() }

        val expense = transactions.filter { it.amount < BigDecimal.ZERO }.sumOf { it.amount.abs() }

        val balance = income - expense

        val recentTransactions = transactionsRepository.findTop5ByUserIdOrderByDateDesc(userId)
            .map { it.toResponse()}

        return  DashboardResponseDto(
            balance = balance,
            income = income,
            expenses = expense,
            recentTransactions = recentTransactions
        )
    }
}
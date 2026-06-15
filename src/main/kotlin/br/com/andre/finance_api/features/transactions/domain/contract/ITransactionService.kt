package br.com.andre.finance_api.features.transactions.domain.contract

import br.com.andre.finance_api.features.transactions.data.dto.TransactionRequestDto
import br.com.andre.finance_api.features.transactions.data.dto.TransactionResponseDto
import br.com.andre.finance_api.features.transactions.domain.entity.TransactionEntity
import java.util.UUID

interface ITransactionService {

    fun findbyUser(userId: UUID): List<TransactionResponseDto>

    fun createTransaction(transactionRequestDto: TransactionRequestDto, userId: UUID): UUID

}
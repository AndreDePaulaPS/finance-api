package br.com.andre.finance_api.features.transactions.data.service

import br.com.andre.finance_api.features.transactions.data.dto.TransactionRequestDto
import br.com.andre.finance_api.features.transactions.data.dto.TransactionResponseDto
import br.com.andre.finance_api.features.transactions.data.mapper.toEntity
import br.com.andre.finance_api.features.transactions.data.mapper.toResponse
import br.com.andre.finance_api.features.transactions.domain.repository.ITransactionRepository
import br.com.andre.finance_api.features.transactions.domain.contract.ITransactionService
import br.com.andre.finance_api.features.transactions.domain.entity.TransactionEntity
import br.com.andre.finance_api.features.user.domain.repository.UserRepository
import jakarta.persistence.EntityNotFoundException
import org.springframework.stereotype.Service
import java.util.UUID

@Service
class TransactionServiceImpl(
    val transactionRepository: ITransactionRepository,
    val userRepository: UserRepository
): ITransactionService {
    override fun findbyUser(userId: UUID ): List<TransactionResponseDto> {
        val transactions = transactionRepository.findByUserId(userId)
        return transactions.map { it.toResponse() }
    }

    override fun createTransaction(
        transactionRequestDto: TransactionRequestDto,
        userId: UUID
    ): UUID {
        val userEntity = userRepository.findById(userId).orElseThrow { EntityNotFoundException("User not found with id $userId") }

        val transactionEntity = transactionRequestDto.toEntity(userEntity = userEntity)

        return transactionRepository.save<TransactionEntity>(transactionEntity).toResponse().id

    }


}
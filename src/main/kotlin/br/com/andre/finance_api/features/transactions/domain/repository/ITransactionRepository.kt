package br.com.andre.finance_api.features.transactions.domain.repository

import br.com.andre.finance_api.features.transactions.domain.entity.TransactionEntity
import br.com.andre.finance_api.features.user.domain.entity.UserEntity
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface ITransactionRepository: JpaRepository<TransactionEntity, UUID> {

    fun findByUserId(userID: UUID): List<TransactionEntity>

    fun findTop5ByUserIdOrderByDateDesc(userID: UUID): List<TransactionEntity>

}
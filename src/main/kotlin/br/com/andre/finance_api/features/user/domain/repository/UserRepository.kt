package br.com.andre.finance_api.features.user.domain.repository

import br.com.andre.finance_api.features.user.domain.entity.UserEntity
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface UserRepository: JpaRepository<UserEntity, UUID> {

    fun existsByEmail(email: String): Boolean
    fun findByEmail(email: String): UserEntity?

}
package br.com.andre.finance_api.features.user.domain.service

import br.com.andre.finance_api.features.user.data.dto.UserResponseDto
import br.com.andre.finance_api.features.user.data.mapper.toResponse
import br.com.andre.finance_api.features.user.domain.contract.IUserService
import br.com.andre.finance_api.features.user.data.repository.UserRepository
import jakarta.persistence.EntityNotFoundException
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Service
import java.util.UUID

@Service
class UserServiceImpl(
    val userRepository: UserRepository,
): IUserService {

    override fun findById(id: UUID): UserResponseDto? {
        return userRepository.findByIdOrNull(id)?.toResponse() ?: throw EntityNotFoundException("User not found with id: $id")

    }

    override fun getUsers(): List<UserResponseDto> {
        return userRepository.findAll().map {
            it.toResponse()
        }
    }

}
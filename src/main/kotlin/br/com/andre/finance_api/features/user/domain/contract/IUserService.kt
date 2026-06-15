package br.com.andre.finance_api.features.user.domain.contract

import br.com.andre.finance_api.features.user.data.dto.UserResponseDto
import java.util.UUID

interface IUserService {
    fun findById(id: UUID): UserResponseDto?
    fun getUsers(): List<UserResponseDto>

}
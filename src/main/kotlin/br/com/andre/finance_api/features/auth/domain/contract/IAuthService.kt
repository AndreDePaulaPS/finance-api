package br.com.andre.finance_api.features.auth.domain.contract

import br.com.andre.finance_api.features.auth.data.dto.AuthResponseDto
import br.com.andre.finance_api.features.auth.data.dto.LoginRequestDto
import br.com.andre.finance_api.features.auth.data.dto.RegisterRequestDto
import br.com.andre.finance_api.features.user.data.dto.UserResponseDto

interface IAuthService {

    fun registerUser(user: RegisterRequestDto): UserResponseDto
    fun login(request: LoginRequestDto): AuthResponseDto
}
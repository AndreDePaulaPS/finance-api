package br.com.andre.finance_api.features.auth.presentation.controller

import br.com.andre.finance_api.features.auth.data.dto.AuthResponseDto
import br.com.andre.finance_api.features.auth.data.dto.LoginRequestDto
import br.com.andre.finance_api.features.auth.data.dto.RegisterRequestDto
import br.com.andre.finance_api.features.auth.domain.contract.IAuthService
import br.com.andre.finance_api.features.user.data.dto.UserResponseDto
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/auth")
class AuthController(
    val authService: IAuthService
) {

    @PostMapping("/register")
    fun register(@RequestBody user: RegisterRequestDto): UserResponseDto {
        return authService.registerUser(user)
    }

    @PostMapping("/login")
    fun login(@RequestBody user: LoginRequestDto): AuthResponseDto {
        return authService.login(user)
    }
}
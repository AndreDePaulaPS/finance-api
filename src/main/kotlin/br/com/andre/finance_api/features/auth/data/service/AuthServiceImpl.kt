package br.com.andre.finance_api.features.auth.data.service

import br.com.andre.finance_api.features.auth.data.dto.AuthResponseDto
import br.com.andre.finance_api.features.auth.data.dto.LoginRequestDto
import br.com.andre.finance_api.features.auth.data.dto.RegisterRequestDto
import br.com.andre.finance_api.features.auth.data.mapper.toEntity
import br.com.andre.finance_api.features.auth.domain.contract.IAuthService
import br.com.andre.finance_api.features.user.data.dto.UserResponseDto
import br.com.andre.finance_api.features.user.data.mapper.toResponse
import br.com.andre.finance_api.features.user.domain.repository.UserRepository
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Service

@Service
class AuthServiceImpl(
    val userRepository: UserRepository,
): IAuthService {

    override fun registerUser(user: RegisterRequestDto): UserResponseDto {

            if (user.password != user.confirmPassword) {
                throw MatchException("Passwords do not match", null)
            }
            if (userRepository.existsByEmail(user.email)){
                throw MatchException("Email already registered", null)
            }

            val newEntity = user.toEntity()

            val savedUser = userRepository.save(newEntity)

            return savedUser.toResponse()
        }

    override fun login(request: LoginRequestDto): AuthResponseDto {
        val userEntity = userRepository.findByEmail(request.email)?: throw MatchException("Invalid email or password", null)

        if (request.password != userEntity.password) {
            throw MatchException("Email or passwords do not match", null)
        }

        return AuthResponseDto(
            accessToken = userEntity.id.toString(),
            refreshToken = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiIxMjM0NTY3ODkwIiwibmFtZSI6IkpvaG4gRG9lIiwiYWRtaW4iOnRydWUsImlhdCI6MTUxNjIzOTAyMn0.KMUFsIDTnFmyG3nMiGM6H9FNFUROf3wh7SmqJp-QV30",
            expiresIn = 3600,
            user = userEntity.toResponse()


        )

    }

}
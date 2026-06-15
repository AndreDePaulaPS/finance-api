package br.com.andre.finance_api.features.user.presentation.controller

import br.com.andre.finance_api.features.user.data.dto.UserResponseDto
import br.com.andre.finance_api.features.user.domain.contract.IUserService
import jakarta.persistence.EntityNotFoundException
import org.osgi.annotation.bundle.Header
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestHeader
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import java.util.UUID

@RestController
@RequestMapping("/users")
class UserController(
    val userService: IUserService
) {

    @GetMapping()
    fun getAllUsers(): List<UserResponseDto> {
        return userService.getUsers()
    }

    @GetMapping("/me")
    fun getCurrentUser(
        @RequestHeader("Authorization") authHeader: String,
    ): UserResponseDto {
        val id: UUID = UUID.fromString(authHeader)
        val currentUser = userService.findById(id)
        return currentUser?: throw EntityNotFoundException("User not found with id: $id")
    }


}
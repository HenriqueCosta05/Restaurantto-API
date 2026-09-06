package com.restaurantto.api.auth.adapters.web

import com.restaurantto.api.auth.application.AuthenticateCollaboratorInput
import com.restaurantto.api.auth.application.AuthenticateCollaboratorUseCase
import jakarta.validation.Valid
import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

data class LoginRequestDto(
    @field:Email val email: String,
    @field:NotBlank val password: String,
)

data class LoginResponseDto(val token: String, val id: String)

@RestController
@RequestMapping("/api/auth")
class AuthController(private val authenticateCollaboratorUseCase: AuthenticateCollaboratorUseCase) {

    @PostMapping("/login")
    fun login(@Valid @RequestBody request: LoginRequestDto): LoginResponseDto {
        val output = authenticateCollaboratorUseCase.execute(
            AuthenticateCollaboratorInput(email = request.email, rawPassword = request.password),
        )
        return LoginResponseDto(token = output.token, id = output.collaboratorId)
    }
}

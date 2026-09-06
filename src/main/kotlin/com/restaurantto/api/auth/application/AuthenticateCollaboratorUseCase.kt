package com.restaurantto.api.auth.application

import com.restaurantto.api.collaborator.application.CollaboratorRepository
import com.restaurantto.api.shared.application.PasswordHasher
import com.restaurantto.api.shared.application.TokenProvider
import com.restaurantto.api.shared.domain.AuthenticationFailedException
import com.restaurantto.api.shared.domain.Email
import org.springframework.stereotype.Service

data class AuthenticateCollaboratorInput(val email: String, val rawPassword: String)

data class AuthenticateCollaboratorOutput(val token: String, val collaboratorId: String)

@Service
class AuthenticateCollaboratorUseCase(
    private val collaboratorRepository: CollaboratorRepository,
    private val passwordHasher: PasswordHasher,
    private val tokenProvider: TokenProvider,
) {
    fun execute(input: AuthenticateCollaboratorInput): AuthenticateCollaboratorOutput {
        val collaborator = collaboratorRepository.findByEmail(Email(input.email))
            ?: throw AuthenticationFailedException()

        if (!passwordHasher.matches(input.rawPassword, collaborator.passwordHash)) {
            throw AuthenticationFailedException()
        }

        val token = tokenProvider.issue(collaborator.id.value, collaborator.role)
        return AuthenticateCollaboratorOutput(token = token, collaboratorId = collaborator.id.value)
    }
}

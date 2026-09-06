package com.restaurantto.api.collaborator.application

import com.restaurantto.api.shared.domain.Role
import java.time.Instant

data class CreateCollaboratorInput(
    val email: String,
    val fullName: String,
    val phone: String,
    val cpf: String,
    val cep: String,
    val address: String,
    val addressNumber: String,
    val neighborhood: String,
    val city: String,
    val state: String,
    val cnpj: String?,
    val enterprise: String?,
    val rawPassword: String,
    val role: String,
    val isProspecting: Boolean,
    val isEmployee: Boolean,
)

data class UpdateCollaboratorInput(
    val id: String,
    val fullName: String,
    val phone: String,
    val cep: String,
    val address: String,
    val addressNumber: String,
    val neighborhood: String,
    val city: String,
    val state: String,
    val cnpj: String?,
    val enterprise: String?,
    val role: String,
    val isEmployee: Boolean,
)

data class CollaboratorOutput(
    val id: String,
    val email: String,
    val fullName: String,
    val phone: String,
    val cpf: String,
    val cep: String,
    val address: String,
    val addressNumber: String,
    val neighborhood: String,
    val city: String,
    val state: String,
    val cnpj: String?,
    val enterprise: String?,
    val role: Role,
    val isProspecting: Boolean,
    val isEmployee: Boolean,
    val createdAt: Instant,
)

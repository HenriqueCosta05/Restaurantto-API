package com.restaurantto.api.collaborator.adapters.web

import com.restaurantto.api.collaborator.application.CollaboratorOutput
import com.restaurantto.api.collaborator.application.CreateCollaboratorInput
import com.restaurantto.api.collaborator.application.UpdateCollaboratorInput
import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank
import java.time.Instant

data class CreateCollaboratorRequestDto(
    @field:Email val email: String,
    @field:NotBlank val fullName: String,
    @field:NotBlank val phone: String,
    @field:NotBlank val cpf: String,
    @field:NotBlank val cep: String,
    @field:NotBlank val address: String,
    @field:NotBlank val addressNumber: String,
    @field:NotBlank val neighborhood: String,
    @field:NotBlank val city: String,
    @field:NotBlank val state: String,
    val cnpj: String? = null,
    val enterprise: String? = null,
    @field:NotBlank val password: String,
    @field:NotBlank val roles: String,
    val isProspecting: Boolean = false,
    val isEmployee: Boolean = false,
) {
    fun toInput() = CreateCollaboratorInput(
        email = email,
        fullName = fullName,
        phone = phone,
        cpf = cpf,
        cep = cep,
        address = address,
        addressNumber = addressNumber,
        neighborhood = neighborhood,
        city = city,
        state = state,
        cnpj = cnpj,
        enterprise = enterprise,
        rawPassword = password,
        role = roles,
        isProspecting = isProspecting,
        isEmployee = isEmployee,
    )
}

data class UpdateCollaboratorRequestDto(
    @field:NotBlank val fullName: String,
    @field:NotBlank val phone: String,
    @field:NotBlank val cep: String,
    @field:NotBlank val address: String,
    @field:NotBlank val addressNumber: String,
    @field:NotBlank val neighborhood: String,
    @field:NotBlank val city: String,
    @field:NotBlank val state: String,
    val cnpj: String? = null,
    val enterprise: String? = null,
    @field:NotBlank val roles: String,
    val isEmployee: Boolean = false,
) {
    fun toInput(id: String) = UpdateCollaboratorInput(
        id = id,
        fullName = fullName,
        phone = phone,
        cep = cep,
        address = address,
        addressNumber = addressNumber,
        neighborhood = neighborhood,
        city = city,
        state = state,
        cnpj = cnpj,
        enterprise = enterprise,
        role = roles,
        isEmployee = isEmployee,
    )
}

data class CollaboratorResponseDto(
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
    val roles: String,
    val isProspecting: Boolean,
    val isEmployee: Boolean,
    val createdAt: Instant,
)

fun CollaboratorOutput.toResponse() = CollaboratorResponseDto(
    id = id,
    email = email,
    fullName = fullName,
    phone = phone,
    cpf = cpf,
    cep = cep,
    address = address,
    addressNumber = addressNumber,
    neighborhood = neighborhood,
    city = city,
    state = state,
    cnpj = cnpj,
    enterprise = enterprise,
    roles = role.name,
    isProspecting = isProspecting,
    isEmployee = isEmployee,
    createdAt = createdAt,
)

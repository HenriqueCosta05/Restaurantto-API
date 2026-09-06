package com.restaurantto.api.prospection.adapters.web

import com.restaurantto.api.prospection.application.CreateProspectionInput
import com.restaurantto.api.prospection.application.ProspectionOutput
import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank
import java.time.Instant

data class CreateProspectionRequestDto(
    @field:NotBlank val fullName: String,
    @field:Email val email: String,
    @field:NotBlank val phone: String,
    val enterprise: String? = null,
    val message: String? = null,
) {
    fun toInput() = CreateProspectionInput(fullName, email, phone, enterprise, message)
}

data class ProspectionResponseDto(
    val id: String,
    val fullName: String,
    val email: String,
    val phone: String,
    val enterprise: String?,
    val message: String?,
    val createdAt: Instant,
)

fun ProspectionOutput.toResponse() = ProspectionResponseDto(id, fullName, email, phone, enterprise, message, createdAt)

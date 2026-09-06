package com.restaurantto.api.collaborator.domain

import com.restaurantto.api.shared.domain.Email
import com.restaurantto.api.shared.domain.EntityId
import com.restaurantto.api.shared.domain.PostalAddress
import com.restaurantto.api.shared.domain.Role
import java.time.Instant

/** A person who can sign in to Restaurantto: an admin, chef, employee, or a prospecting lead. */
data class Collaborator(
    val id: EntityId,
    val email: Email,
    val fullName: String,
    val phone: String,
    val cpf: String,
    val address: PostalAddress,
    val cnpj: String?,
    val enterprise: String?,
    val passwordHash: String,
    val role: Role,
    val isProspecting: Boolean,
    val isEmployee: Boolean,
    val createdAt: Instant,
) {
    init {
        require(fullName.isNotBlank()) { "fullName must not be blank" }
        require(cpf.isNotBlank()) { "cpf must not be blank" }
        require(passwordHash.isNotBlank()) { "passwordHash must not be blank" }
    }

    fun withUpdatedProfile(
        fullName: String,
        phone: String,
        address: PostalAddress,
        cnpj: String?,
        enterprise: String?,
        role: Role,
        isEmployee: Boolean,
    ): Collaborator = copy(
        fullName = fullName,
        phone = phone,
        address = address,
        cnpj = cnpj,
        enterprise = enterprise,
        role = role,
        isEmployee = isEmployee,
    )
}

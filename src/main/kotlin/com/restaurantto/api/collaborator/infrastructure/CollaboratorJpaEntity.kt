package com.restaurantto.api.collaborator.infrastructure

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.time.Instant

@Entity
@Table(name = "collaborators")
class CollaboratorJpaEntity(
    @Id
    val id: String,
    @Column(nullable = false, unique = true)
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
    val passwordHash: String,
    val role: String,
    val isProspecting: Boolean,
    val isEmployee: Boolean,
    val createdAt: Instant,
)

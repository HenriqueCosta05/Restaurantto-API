package com.restaurantto.api.collaborator.infrastructure

import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.data.jpa.repository.JpaRepository

interface SpringDataCollaboratorRepository : JpaRepository<CollaboratorJpaEntity, String> {
    fun findByEmail(email: String): CollaboratorJpaEntity?
    fun existsByEmail(email: String): Boolean
    override fun findAll(pageable: Pageable): Page<CollaboratorJpaEntity>
}

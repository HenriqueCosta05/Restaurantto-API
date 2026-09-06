package com.restaurantto.api.collaborator.application

import com.restaurantto.api.collaborator.domain.Collaborator
import com.restaurantto.api.shared.application.PageRequest
import com.restaurantto.api.shared.application.PagedResult
import com.restaurantto.api.shared.domain.Email
import com.restaurantto.api.shared.domain.EntityId

/** Boundary owned by the application layer; the persistence adapter lives in infrastructure. */
interface CollaboratorRepository {
    fun save(collaborator: Collaborator): Collaborator
    fun findById(id: EntityId): Collaborator?
    fun findByEmail(email: Email): Collaborator?
    fun existsByEmail(email: Email): Boolean
    fun findAll(pageRequest: PageRequest): PagedResult<Collaborator>
    fun deleteById(id: EntityId)
}

package com.restaurantto.api.collaborator.infrastructure

import com.restaurantto.api.collaborator.application.CollaboratorRepository
import com.restaurantto.api.collaborator.domain.Collaborator
import com.restaurantto.api.shared.application.PageRequest
import com.restaurantto.api.shared.application.PagedResult
import com.restaurantto.api.shared.domain.Email
import com.restaurantto.api.shared.domain.EntityId
import com.restaurantto.api.shared.domain.PostalAddress
import com.restaurantto.api.shared.domain.Role
import org.springframework.data.domain.PageRequest as SpringPageRequest
import org.springframework.stereotype.Component

/** Implements the application-owned CollaboratorRepository port on top of Spring Data JPA. */
@Component
class CollaboratorRepositoryAdapter(
    private val springDataRepository: SpringDataCollaboratorRepository,
) : CollaboratorRepository {

    override fun save(collaborator: Collaborator): Collaborator =
        springDataRepository.save(collaborator.toJpaEntity()).toDomain()

    override fun findById(id: EntityId): Collaborator? =
        springDataRepository.findById(id.value).orElse(null)?.toDomain()

    override fun findByEmail(email: Email): Collaborator? =
        springDataRepository.findByEmail(email.value)?.toDomain()

    override fun existsByEmail(email: Email): Boolean =
        springDataRepository.existsByEmail(email.value)

    override fun findAll(pageRequest: PageRequest): PagedResult<Collaborator> {
        val page = springDataRepository.findAll(SpringPageRequest.of(pageRequest.page, pageRequest.size))
        return PagedResult(
            content = page.content.map { it.toDomain() },
            page = page.number,
            size = page.size,
            totalElements = page.totalElements,
        )
    }

    override fun deleteById(id: EntityId) = springDataRepository.deleteById(id.value)

    private fun Collaborator.toJpaEntity() = CollaboratorJpaEntity(
        id = id.value,
        email = email.value,
        fullName = fullName,
        phone = phone,
        cpf = cpf,
        cep = address.cep,
        address = address.street,
        addressNumber = address.number,
        neighborhood = address.neighborhood,
        city = address.city,
        state = address.state,
        cnpj = cnpj,
        enterprise = enterprise,
        passwordHash = passwordHash,
        role = role.name,
        isProspecting = isProspecting,
        isEmployee = isEmployee,
        createdAt = createdAt,
    )

    private fun CollaboratorJpaEntity.toDomain() = Collaborator(
        id = EntityId(id),
        email = Email(email),
        fullName = fullName,
        phone = phone,
        cpf = cpf,
        address = PostalAddress(
            cep = cep,
            street = address,
            number = addressNumber,
            neighborhood = neighborhood,
            city = city,
            state = state,
        ),
        cnpj = cnpj,
        enterprise = enterprise,
        passwordHash = passwordHash,
        role = Role.fromWire(role),
        isProspecting = isProspecting,
        isEmployee = isEmployee,
        createdAt = createdAt,
    )
}

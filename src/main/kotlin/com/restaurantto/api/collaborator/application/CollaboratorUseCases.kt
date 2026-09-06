package com.restaurantto.api.collaborator.application

import com.restaurantto.api.collaborator.domain.Collaborator
import com.restaurantto.api.shared.application.Clock
import com.restaurantto.api.shared.application.IdGenerator
import com.restaurantto.api.shared.application.PageRequest
import com.restaurantto.api.shared.application.PagedResult
import com.restaurantto.api.shared.application.PasswordHasher
import com.restaurantto.api.shared.domain.DuplicateEntityException
import com.restaurantto.api.shared.domain.Email
import com.restaurantto.api.shared.domain.EntityId
import com.restaurantto.api.shared.domain.EntityNotFoundException
import com.restaurantto.api.shared.domain.PostalAddress
import com.restaurantto.api.shared.domain.Role
import org.springframework.stereotype.Service

private fun Collaborator.toOutput() = CollaboratorOutput(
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
    role = role,
    isProspecting = isProspecting,
    isEmployee = isEmployee,
    createdAt = createdAt,
)

@Service
class CreateCollaboratorUseCase(
    private val repository: CollaboratorRepository,
    private val passwordHasher: PasswordHasher,
    private val idGenerator: IdGenerator,
    private val clock: Clock,
) {
    fun execute(input: CreateCollaboratorInput): CollaboratorOutput {
        val email = Email(input.email)
        if (repository.existsByEmail(email)) {
            throw DuplicateEntityException("A collaborator with email '${input.email}' already exists")
        }
        val collaborator = Collaborator(
            id = EntityId(idGenerator.next()),
            email = email,
            fullName = input.fullName,
            phone = input.phone,
            cpf = input.cpf,
            address = PostalAddress(
                cep = input.cep,
                street = input.address,
                number = input.addressNumber,
                neighborhood = input.neighborhood,
                city = input.city,
                state = input.state,
            ),
            cnpj = input.cnpj,
            enterprise = input.enterprise,
            passwordHash = passwordHasher.hash(input.rawPassword),
            role = Role.fromWire(input.role),
            isProspecting = input.isProspecting,
            isEmployee = input.isEmployee,
            createdAt = clock.now(),
        )
        return repository.save(collaborator).toOutput()
    }
}

@Service
class GetCollaboratorUseCase(private val repository: CollaboratorRepository) {
    fun execute(id: String): CollaboratorOutput =
        (repository.findById(EntityId(id)) ?: throw EntityNotFoundException("Collaborator", id)).toOutput()
}

@Service
class ListCollaboratorsUseCase(private val repository: CollaboratorRepository) {
    fun execute(pageRequest: PageRequest): PagedResult<CollaboratorOutput> {
        val result = repository.findAll(pageRequest)
        return PagedResult(
            content = result.content.map { it.toOutput() },
            page = result.page,
            size = result.size,
            totalElements = result.totalElements,
        )
    }
}

@Service
class UpdateCollaboratorUseCase(private val repository: CollaboratorRepository) {
    fun execute(input: UpdateCollaboratorInput): CollaboratorOutput {
        val existing = repository.findById(EntityId(input.id))
            ?: throw EntityNotFoundException("Collaborator", input.id)
        val updated = existing.withUpdatedProfile(
            fullName = input.fullName,
            phone = input.phone,
            address = PostalAddress(
                cep = input.cep,
                street = input.address,
                number = input.addressNumber,
                neighborhood = input.neighborhood,
                city = input.city,
                state = input.state,
            ),
            cnpj = input.cnpj,
            enterprise = input.enterprise,
            role = Role.fromWire(input.role),
            isEmployee = input.isEmployee,
        )
        return repository.save(updated).toOutput()
    }
}

@Service
class DeleteCollaboratorUseCase(private val repository: CollaboratorRepository) {
    fun execute(id: String) {
        repository.findById(EntityId(id)) ?: throw EntityNotFoundException("Collaborator", id)
        repository.deleteById(EntityId(id))
    }
}

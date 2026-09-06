package com.restaurantto.api.prospection.application

import com.restaurantto.api.prospection.domain.Prospection
import com.restaurantto.api.shared.application.Clock
import com.restaurantto.api.shared.application.IdGenerator
import com.restaurantto.api.shared.application.PageRequest
import com.restaurantto.api.shared.application.PagedResult
import com.restaurantto.api.shared.domain.Email
import com.restaurantto.api.shared.domain.EntityId
import java.time.Instant
import org.springframework.stereotype.Service

data class CreateProspectionInput(
    val fullName: String,
    val email: String,
    val phone: String,
    val enterprise: String?,
    val message: String?,
)

data class ProspectionOutput(
    val id: String,
    val fullName: String,
    val email: String,
    val phone: String,
    val enterprise: String?,
    val message: String?,
    val createdAt: Instant,
)

private fun Prospection.toOutput() = ProspectionOutput(
    id = id.value,
    fullName = fullName,
    email = email.value,
    phone = phone,
    enterprise = enterprise,
    message = message,
    createdAt = createdAt,
)

@Service
class CreateProspectionUseCase(
    private val repository: ProspectionRepository,
    private val idGenerator: IdGenerator,
    private val clock: Clock,
) {
    fun execute(input: CreateProspectionInput): ProspectionOutput {
        val prospection = Prospection(
            id = EntityId(idGenerator.next()),
            fullName = input.fullName,
            email = Email(input.email),
            phone = input.phone,
            enterprise = input.enterprise,
            message = input.message,
            createdAt = clock.now(),
        )
        return repository.save(prospection).toOutput()
    }
}

@Service
class ListProspectionsUseCase(private val repository: ProspectionRepository) {
    fun execute(pageRequest: PageRequest): PagedResult<ProspectionOutput> {
        val result = repository.findAll(pageRequest)
        return PagedResult(result.content.map { it.toOutput() }, result.page, result.size, result.totalElements)
    }
}

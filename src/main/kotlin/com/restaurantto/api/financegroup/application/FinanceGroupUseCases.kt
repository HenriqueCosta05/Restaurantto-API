package com.restaurantto.api.financegroup.application

import com.restaurantto.api.financegroup.domain.FinanceGroup
import com.restaurantto.api.shared.application.Clock
import com.restaurantto.api.shared.application.IdGenerator
import com.restaurantto.api.shared.application.PageRequest
import com.restaurantto.api.shared.application.PagedResult
import com.restaurantto.api.shared.domain.EntityId
import com.restaurantto.api.shared.domain.EntityNotFoundException
import java.time.Instant
import org.springframework.stereotype.Service

data class CreateFinanceGroupInput(val name: String, val revenueIds: List<String>, val expenseIds: List<String>)
data class UpdateFinanceGroupInput(
    val id: String,
    val name: String,
    val revenueIds: List<String>,
    val expenseIds: List<String>,
)

data class FinanceGroupOutput(
    val id: String,
    val name: String,
    val revenueIds: List<String>,
    val expenseIds: List<String>,
    val createdAt: Instant,
)

private fun FinanceGroup.toOutput() = FinanceGroupOutput(
    id = id.value,
    name = name,
    revenueIds = revenueIds,
    expenseIds = expenseIds,
    createdAt = createdAt,
)

@Service
class CreateFinanceGroupUseCase(
    private val repository: FinanceGroupRepository,
    private val idGenerator: IdGenerator,
    private val clock: Clock,
) {
    fun execute(input: CreateFinanceGroupInput): FinanceGroupOutput {
        val group = FinanceGroup(
            id = EntityId(idGenerator.next()),
            name = input.name,
            revenueIds = input.revenueIds,
            expenseIds = input.expenseIds,
            createdAt = clock.now(),
        )
        return repository.save(group).toOutput()
    }
}

@Service
class GetFinanceGroupUseCase(private val repository: FinanceGroupRepository) {
    fun execute(id: String): FinanceGroupOutput =
        (repository.findById(EntityId(id)) ?: throw EntityNotFoundException("FinanceGroup", id)).toOutput()
}

@Service
class ListFinanceGroupsUseCase(private val repository: FinanceGroupRepository) {
    fun execute(pageRequest: PageRequest): PagedResult<FinanceGroupOutput> {
        val result = repository.findAll(pageRequest)
        return PagedResult(result.content.map { it.toOutput() }, result.page, result.size, result.totalElements)
    }
}

@Service
class UpdateFinanceGroupUseCase(private val repository: FinanceGroupRepository) {
    fun execute(input: UpdateFinanceGroupInput): FinanceGroupOutput {
        val existing = repository.findById(EntityId(input.id))
            ?: throw EntityNotFoundException("FinanceGroup", input.id)
        val updated = FinanceGroup(
            id = EntityId(input.id),
            name = input.name,
            revenueIds = input.revenueIds,
            expenseIds = input.expenseIds,
            createdAt = existing.createdAt,
        )
        return repository.save(updated).toOutput()
    }
}

@Service
class DeleteFinanceGroupUseCase(private val repository: FinanceGroupRepository) {
    fun execute(id: String) {
        repository.findById(EntityId(id)) ?: throw EntityNotFoundException("FinanceGroup", id)
        repository.deleteById(EntityId(id))
    }
}

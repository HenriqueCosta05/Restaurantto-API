package com.restaurantto.api.datasheet.application

import com.restaurantto.api.datasheet.domain.DataSheet
import com.restaurantto.api.shared.application.Clock
import com.restaurantto.api.shared.application.IdGenerator
import com.restaurantto.api.shared.application.PageRequest
import com.restaurantto.api.shared.application.PagedResult
import com.restaurantto.api.shared.domain.EntityId
import com.restaurantto.api.shared.domain.EntityNotFoundException
import java.math.BigDecimal
import java.time.Instant
import org.springframework.stereotype.Service

data class CreateDataSheetInput(
    val name: String,
    val ingredientIds: List<String>,
    val time: String,
    val yieldPerPortion: String,
    val finalCost: BigDecimal,
    val totalYields: String,
)

data class UpdateDataSheetInput(
    val id: String,
    val name: String,
    val ingredientIds: List<String>,
    val time: String,
    val yieldPerPortion: String,
    val finalCost: BigDecimal,
    val totalYields: String,
)

data class DataSheetOutput(
    val id: String,
    val name: String,
    val ingredientIds: List<String>,
    val time: String,
    val yieldPerPortion: String,
    val finalCost: BigDecimal,
    val totalYields: String,
    val createdAt: Instant,
)

private fun DataSheet.toOutput() = DataSheetOutput(
    id = id.value,
    name = name,
    ingredientIds = ingredientIds,
    time = time,
    yieldPerPortion = yieldPerPortion,
    finalCost = finalCost,
    totalYields = totalYields,
    createdAt = createdAt,
)

@Service
class CreateDataSheetUseCase(
    private val repository: DataSheetRepository,
    private val idGenerator: IdGenerator,
    private val clock: Clock,
) {
    fun execute(input: CreateDataSheetInput): DataSheetOutput {
        val dataSheet = DataSheet(
            id = EntityId(idGenerator.next()),
            name = input.name,
            ingredientIds = input.ingredientIds,
            time = input.time,
            yieldPerPortion = input.yieldPerPortion,
            finalCost = input.finalCost,
            totalYields = input.totalYields,
            createdAt = clock.now(),
        )
        return repository.save(dataSheet).toOutput()
    }
}

@Service
class GetDataSheetUseCase(private val repository: DataSheetRepository) {
    fun execute(id: String): DataSheetOutput =
        (repository.findById(EntityId(id)) ?: throw EntityNotFoundException("DataSheet", id)).toOutput()
}

@Service
class ListDataSheetsUseCase(private val repository: DataSheetRepository) {
    fun execute(pageRequest: PageRequest): PagedResult<DataSheetOutput> {
        val result = repository.findAll(pageRequest)
        return PagedResult(result.content.map { it.toOutput() }, result.page, result.size, result.totalElements)
    }
}

@Service
class UpdateDataSheetUseCase(private val repository: DataSheetRepository) {
    fun execute(input: UpdateDataSheetInput): DataSheetOutput {
        val existing = repository.findById(EntityId(input.id)) ?: throw EntityNotFoundException("DataSheet", input.id)
        val updated = DataSheet(
            id = EntityId(input.id),
            name = input.name,
            ingredientIds = input.ingredientIds,
            time = input.time,
            yieldPerPortion = input.yieldPerPortion,
            finalCost = input.finalCost,
            totalYields = input.totalYields,
            createdAt = existing.createdAt,
        )
        return repository.save(updated).toOutput()
    }
}

@Service
class DeleteDataSheetUseCase(private val repository: DataSheetRepository) {
    fun execute(id: String) {
        repository.findById(EntityId(id)) ?: throw EntityNotFoundException("DataSheet", id)
        repository.deleteById(EntityId(id))
    }
}

package com.restaurantto.api.datasheetgroup.application

import com.restaurantto.api.datasheetgroup.domain.DataSheetGroup
import com.restaurantto.api.shared.application.IdGenerator
import com.restaurantto.api.shared.application.PageRequest
import com.restaurantto.api.shared.application.PagedResult
import com.restaurantto.api.shared.domain.EntityId
import com.restaurantto.api.shared.domain.EntityNotFoundException
import org.springframework.stereotype.Service

data class CreateDataSheetGroupInput(val name: String, val datasheetIds: List<String>)
data class UpdateDataSheetGroupInput(val id: String, val name: String, val datasheetIds: List<String>)
data class DataSheetGroupOutput(val id: String, val name: String, val datasheetIds: List<String>)

private fun DataSheetGroup.toOutput() = DataSheetGroupOutput(id = id.value, name = name, datasheetIds = datasheetIds)

@Service
class CreateDataSheetGroupUseCase(
    private val repository: DataSheetGroupRepository,
    private val idGenerator: IdGenerator,
) {
    fun execute(input: CreateDataSheetGroupInput): DataSheetGroupOutput {
        val group = DataSheetGroup(
            id = EntityId(idGenerator.next()),
            name = input.name,
            datasheetIds = input.datasheetIds,
        )
        return repository.save(group).toOutput()
    }
}

@Service
class GetDataSheetGroupUseCase(private val repository: DataSheetGroupRepository) {
    fun execute(id: String): DataSheetGroupOutput =
        (repository.findById(EntityId(id)) ?: throw EntityNotFoundException("DataSheetGroup", id)).toOutput()
}

@Service
class ListDataSheetGroupsUseCase(private val repository: DataSheetGroupRepository) {
    fun execute(pageRequest: PageRequest): PagedResult<DataSheetGroupOutput> {
        val result = repository.findAll(pageRequest)
        return PagedResult(result.content.map { it.toOutput() }, result.page, result.size, result.totalElements)
    }
}

@Service
class UpdateDataSheetGroupUseCase(private val repository: DataSheetGroupRepository) {
    fun execute(input: UpdateDataSheetGroupInput): DataSheetGroupOutput {
        repository.findById(EntityId(input.id)) ?: throw EntityNotFoundException("DataSheetGroup", input.id)
        val updated = DataSheetGroup(EntityId(input.id), input.name, input.datasheetIds)
        return repository.save(updated).toOutput()
    }
}

@Service
class DeleteDataSheetGroupUseCase(private val repository: DataSheetGroupRepository) {
    fun execute(id: String) {
        repository.findById(EntityId(id)) ?: throw EntityNotFoundException("DataSheetGroup", id)
        repository.deleteById(EntityId(id))
    }
}

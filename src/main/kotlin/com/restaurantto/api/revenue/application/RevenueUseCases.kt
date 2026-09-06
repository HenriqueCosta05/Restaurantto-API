package com.restaurantto.api.revenue.application

import com.restaurantto.api.revenue.domain.Revenue
import com.restaurantto.api.shared.application.IdGenerator
import com.restaurantto.api.shared.application.PageRequest
import com.restaurantto.api.shared.application.PagedResult
import com.restaurantto.api.shared.domain.EntityId
import com.restaurantto.api.shared.domain.EntityNotFoundException
import java.math.BigDecimal
import java.time.LocalDate
import org.springframework.stereotype.Service

data class CreateRevenueInput(val amount: BigDecimal, val paymentDate: LocalDate)
data class UpdateRevenueInput(val id: String, val amount: BigDecimal, val paymentDate: LocalDate)
data class RevenueOutput(val id: String, val amount: BigDecimal, val paymentDate: LocalDate)

private fun Revenue.toOutput() = RevenueOutput(id = id.value, amount = amount, paymentDate = paymentDate)

@Service
class CreateRevenueUseCase(private val repository: RevenueRepository, private val idGenerator: IdGenerator) {
    fun execute(input: CreateRevenueInput): RevenueOutput {
        val revenue = Revenue(id = EntityId(idGenerator.next()), amount = input.amount, paymentDate = input.paymentDate)
        return repository.save(revenue).toOutput()
    }
}

@Service
class GetRevenueUseCase(private val repository: RevenueRepository) {
    fun execute(id: String): RevenueOutput =
        (repository.findById(EntityId(id)) ?: throw EntityNotFoundException("Revenue", id)).toOutput()
}

@Service
class ListRevenuesUseCase(private val repository: RevenueRepository) {
    fun execute(pageRequest: PageRequest): PagedResult<RevenueOutput> {
        val result = repository.findAll(pageRequest)
        return PagedResult(result.content.map { it.toOutput() }, result.page, result.size, result.totalElements)
    }
}

@Service
class UpdateRevenueUseCase(private val repository: RevenueRepository) {
    fun execute(input: UpdateRevenueInput): RevenueOutput {
        repository.findById(EntityId(input.id)) ?: throw EntityNotFoundException("Revenue", input.id)
        val updated = Revenue(EntityId(input.id), input.amount, input.paymentDate)
        return repository.save(updated).toOutput()
    }
}

@Service
class DeleteRevenueUseCase(private val repository: RevenueRepository) {
    fun execute(id: String) {
        repository.findById(EntityId(id)) ?: throw EntityNotFoundException("Revenue", id)
        repository.deleteById(EntityId(id))
    }
}

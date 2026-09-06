package com.restaurantto.api.expense.application

import com.restaurantto.api.expense.domain.Expense
import com.restaurantto.api.shared.application.IdGenerator
import com.restaurantto.api.shared.application.PageRequest
import com.restaurantto.api.shared.application.PagedResult
import com.restaurantto.api.shared.domain.EntityId
import com.restaurantto.api.shared.domain.EntityNotFoundException
import java.math.BigDecimal
import java.time.LocalDate
import org.springframework.stereotype.Service

data class CreateExpenseInput(
    val amount: BigDecimal,
    val paymentDate: LocalDate,
    val category: String,
    val description: String,
)

data class UpdateExpenseInput(
    val id: String,
    val amount: BigDecimal,
    val paymentDate: LocalDate,
    val category: String,
    val description: String,
)

data class ExpenseOutput(
    val id: String,
    val amount: BigDecimal,
    val paymentDate: LocalDate,
    val category: String,
    val description: String,
)

private fun Expense.toOutput() = ExpenseOutput(
    id = id.value,
    amount = amount,
    paymentDate = paymentDate,
    category = category,
    description = description,
)

@Service
class CreateExpenseUseCase(private val repository: ExpenseRepository, private val idGenerator: IdGenerator) {
    fun execute(input: CreateExpenseInput): ExpenseOutput {
        val expense = Expense(
            id = EntityId(idGenerator.next()),
            amount = input.amount,
            paymentDate = input.paymentDate,
            category = input.category,
            description = input.description,
        )
        return repository.save(expense).toOutput()
    }
}

@Service
class GetExpenseUseCase(private val repository: ExpenseRepository) {
    fun execute(id: String): ExpenseOutput =
        (repository.findById(EntityId(id)) ?: throw EntityNotFoundException("Expense", id)).toOutput()
}

@Service
class ListExpensesUseCase(private val repository: ExpenseRepository) {
    fun execute(pageRequest: PageRequest): PagedResult<ExpenseOutput> {
        val result = repository.findAll(pageRequest)
        return PagedResult(result.content.map { it.toOutput() }, result.page, result.size, result.totalElements)
    }
}

@Service
class UpdateExpenseUseCase(private val repository: ExpenseRepository) {
    fun execute(input: UpdateExpenseInput): ExpenseOutput {
        repository.findById(EntityId(input.id)) ?: throw EntityNotFoundException("Expense", input.id)
        val updated = Expense(
            id = EntityId(input.id),
            amount = input.amount,
            paymentDate = input.paymentDate,
            category = input.category,
            description = input.description,
        )
        return repository.save(updated).toOutput()
    }
}

@Service
class DeleteExpenseUseCase(private val repository: ExpenseRepository) {
    fun execute(id: String) {
        repository.findById(EntityId(id)) ?: throw EntityNotFoundException("Expense", id)
        repository.deleteById(EntityId(id))
    }
}

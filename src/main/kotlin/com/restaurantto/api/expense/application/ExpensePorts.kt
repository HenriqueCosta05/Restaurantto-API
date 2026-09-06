package com.restaurantto.api.expense.application

import com.restaurantto.api.expense.domain.Expense
import com.restaurantto.api.shared.application.PageRequest
import com.restaurantto.api.shared.application.PagedResult
import com.restaurantto.api.shared.domain.EntityId
import java.time.LocalDate

interface ExpenseRepository {
    fun save(expense: Expense): Expense
    fun findById(id: EntityId): Expense?
    fun findAllByIds(ids: List<EntityId>): List<Expense>
    fun findAll(pageRequest: PageRequest): PagedResult<Expense>
    fun findAllByPaymentDateBetween(start: LocalDate, end: LocalDate): List<Expense>
    fun deleteById(id: EntityId)
}

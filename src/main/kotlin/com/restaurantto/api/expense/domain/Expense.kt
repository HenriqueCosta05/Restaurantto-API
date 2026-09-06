package com.restaurantto.api.expense.domain

import com.restaurantto.api.shared.domain.EntityId
import java.math.BigDecimal
import java.time.LocalDate

data class Expense(
    val id: EntityId,
    val amount: BigDecimal,
    val paymentDate: LocalDate,
    val category: String,
    val description: String,
) {
    init {
        require(amount >= BigDecimal.ZERO) { "amount must not be negative" }
        require(category.isNotBlank()) { "category must not be blank" }
    }
}

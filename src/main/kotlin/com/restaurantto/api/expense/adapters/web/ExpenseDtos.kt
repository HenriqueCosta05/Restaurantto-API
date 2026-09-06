package com.restaurantto.api.expense.adapters.web

import com.restaurantto.api.expense.application.CreateExpenseInput
import com.restaurantto.api.expense.application.ExpenseOutput
import com.restaurantto.api.expense.application.UpdateExpenseInput
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.PositiveOrZero
import java.math.BigDecimal
import java.time.LocalDate

data class CreateExpenseRequestDto(
    @field:PositiveOrZero val amount: BigDecimal,
    @field:NotNull val paymentDate: LocalDate,
    @field:NotBlank val category: String,
    val description: String = "",
) {
    fun toInput() = CreateExpenseInput(amount, paymentDate, category, description)
}

data class UpdateExpenseRequestDto(
    @field:PositiveOrZero val amount: BigDecimal,
    @field:NotNull val paymentDate: LocalDate,
    @field:NotBlank val category: String,
    val description: String = "",
) {
    fun toInput(id: String) = UpdateExpenseInput(id, amount, paymentDate, category, description)
}

data class ExpenseResponseDto(
    val id: String,
    val amount: BigDecimal,
    val paymentDate: LocalDate,
    val category: String,
    val description: String,
)

fun ExpenseOutput.toResponse() = ExpenseResponseDto(id, amount, paymentDate, category, description)

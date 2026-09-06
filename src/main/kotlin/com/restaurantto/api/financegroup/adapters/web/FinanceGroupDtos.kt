package com.restaurantto.api.financegroup.adapters.web

import com.restaurantto.api.financegroup.application.CreateFinanceGroupInput
import com.restaurantto.api.financegroup.application.FinanceGroupOutput
import com.restaurantto.api.financegroup.application.UpdateFinanceGroupInput
import jakarta.validation.constraints.NotBlank
import java.time.Instant

data class CreateFinanceGroupRequestDto(
    @field:NotBlank val name: String,
    val revenueIds: List<String> = emptyList(),
    val expenseIds: List<String> = emptyList(),
) {
    fun toInput() = CreateFinanceGroupInput(name, revenueIds, expenseIds)
}

data class UpdateFinanceGroupRequestDto(
    @field:NotBlank val name: String,
    val revenueIds: List<String> = emptyList(),
    val expenseIds: List<String> = emptyList(),
) {
    fun toInput(id: String) = UpdateFinanceGroupInput(id, name, revenueIds, expenseIds)
}

data class FinanceGroupResponseDto(
    val id: String,
    val name: String,
    val revenueIds: List<String>,
    val expenseIds: List<String>,
    val createdAt: Instant,
)

fun FinanceGroupOutput.toResponse() = FinanceGroupResponseDto(id, name, revenueIds, expenseIds, createdAt)

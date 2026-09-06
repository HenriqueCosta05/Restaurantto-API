package com.restaurantto.api.revenue.adapters.web

import com.restaurantto.api.revenue.application.CreateRevenueInput
import com.restaurantto.api.revenue.application.RevenueOutput
import com.restaurantto.api.revenue.application.UpdateRevenueInput
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.PositiveOrZero
import java.math.BigDecimal
import java.time.LocalDate

data class CreateRevenueRequestDto(
    @field:PositiveOrZero val amount: BigDecimal,
    @field:NotNull val paymentDate: LocalDate,
) {
    fun toInput() = CreateRevenueInput(amount, paymentDate)
}

data class UpdateRevenueRequestDto(
    @field:PositiveOrZero val amount: BigDecimal,
    @field:NotNull val paymentDate: LocalDate,
) {
    fun toInput(id: String) = UpdateRevenueInput(id, amount, paymentDate)
}

data class RevenueResponseDto(val id: String, val amount: BigDecimal, val paymentDate: LocalDate)

fun RevenueOutput.toResponse() = RevenueResponseDto(id, amount, paymentDate)

package com.restaurantto.api.financereport.adapters.web

import com.restaurantto.api.financereport.application.CashFlowOutput
import java.math.BigDecimal
import java.time.LocalDate

data class CashFlowResponseDto(
    val startDate: LocalDate,
    val endDate: LocalDate,
    val totalRevenue: BigDecimal,
    val totalExpenses: BigDecimal,
    val finalBalance: BigDecimal,
)

fun CashFlowOutput.toResponse() = CashFlowResponseDto(startDate, endDate, totalRevenue, totalExpenses, finalBalance)

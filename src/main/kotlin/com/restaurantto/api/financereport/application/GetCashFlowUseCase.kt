package com.restaurantto.api.financereport.application

import com.restaurantto.api.expense.application.ExpenseRepository
import com.restaurantto.api.revenue.application.RevenueRepository
import com.restaurantto.api.shared.domain.DomainValidationException
import java.math.BigDecimal
import java.time.LocalDate
import org.springframework.stereotype.Service

data class CashFlowInput(val startDate: LocalDate, val endDate: LocalDate)

data class CashFlowOutput(
    val startDate: LocalDate,
    val endDate: LocalDate,
    val totalRevenue: BigDecimal,
    val totalExpenses: BigDecimal,
    val finalBalance: BigDecimal,
)

@Service
class GetCashFlowUseCase(
    private val revenueRepository: RevenueRepository,
    private val expenseRepository: ExpenseRepository,
) {
    fun execute(input: CashFlowInput): CashFlowOutput {
        if (input.endDate.isBefore(input.startDate)) {
            throw DomainValidationException("endDate must not be before startDate")
        }

        val totalRevenue = revenueRepository
            .findAllByPaymentDateBetween(input.startDate, input.endDate)
            .sumOf { it.amount }
        val totalExpenses = expenseRepository
            .findAllByPaymentDateBetween(input.startDate, input.endDate)
            .sumOf { it.amount }

        return CashFlowOutput(
            startDate = input.startDate,
            endDate = input.endDate,
            totalRevenue = totalRevenue,
            totalExpenses = totalExpenses,
            finalBalance = totalRevenue - totalExpenses,
        )
    }
}

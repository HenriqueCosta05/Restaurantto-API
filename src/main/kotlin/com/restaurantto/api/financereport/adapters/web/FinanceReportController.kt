package com.restaurantto.api.financereport.adapters.web

import com.restaurantto.api.financereport.application.CashFlowInput
import com.restaurantto.api.financereport.application.GetCashFlowUseCase
import java.time.LocalDate
import org.springframework.format.annotation.DateTimeFormat
import org.springframework.format.annotation.DateTimeFormat.ISO.DATE
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/finance")
class FinanceReportController(private val getCashFlowUseCase: GetCashFlowUseCase) {

    @GetMapping("/cash-flow")
    fun cashFlow(
        @RequestParam @DateTimeFormat(iso = DATE) startDate: LocalDate,
        @RequestParam @DateTimeFormat(iso = DATE) endDate: LocalDate,
    ) = getCashFlowUseCase.execute(CashFlowInput(startDate, endDate)).toResponse()
}

package com.restaurantto.api.expense.adapters.web

import com.restaurantto.api.expense.application.CreateExpenseUseCase
import com.restaurantto.api.expense.application.DeleteExpenseUseCase
import com.restaurantto.api.expense.application.GetExpenseUseCase
import com.restaurantto.api.expense.application.ListExpensesUseCase
import com.restaurantto.api.expense.application.UpdateExpenseUseCase
import com.restaurantto.api.shared.adapters.web.PageResponseDto
import com.restaurantto.api.shared.adapters.web.toPageResponse
import com.restaurantto.api.shared.application.PageRequest
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/expenses")
class ExpenseController(
    private val createExpenseUseCase: CreateExpenseUseCase,
    private val getExpenseUseCase: GetExpenseUseCase,
    private val listExpensesUseCase: ListExpensesUseCase,
    private val updateExpenseUseCase: UpdateExpenseUseCase,
    private val deleteExpenseUseCase: DeleteExpenseUseCase,
) {
    @PostMapping
    fun create(@Valid @RequestBody request: CreateExpenseRequestDto): ResponseEntity<ExpenseResponseDto> =
        ResponseEntity.status(HttpStatus.CREATED).body(createExpenseUseCase.execute(request.toInput()).toResponse())

    @GetMapping("/{id}")
    fun getById(@PathVariable id: String): ExpenseResponseDto = getExpenseUseCase.execute(id).toResponse()

    @GetMapping
    fun list(
        @RequestParam(defaultValue = "0") page: Int,
        @RequestParam(defaultValue = "20") size: Int,
    ): PageResponseDto<ExpenseResponseDto> =
        listExpensesUseCase.execute(PageRequest(page, size)).toPageResponse { it.toResponse() }

    @PutMapping("/{id}")
    fun update(@PathVariable id: String, @Valid @RequestBody request: UpdateExpenseRequestDto): ExpenseResponseDto =
        updateExpenseUseCase.execute(request.toInput(id)).toResponse()

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: String): ResponseEntity<Void> {
        deleteExpenseUseCase.execute(id)
        return ResponseEntity.noContent().build()
    }
}

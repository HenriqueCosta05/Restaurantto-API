package com.restaurantto.api.financegroup.adapters.web

import com.restaurantto.api.financegroup.application.CreateFinanceGroupUseCase
import com.restaurantto.api.financegroup.application.DeleteFinanceGroupUseCase
import com.restaurantto.api.financegroup.application.GetFinanceGroupUseCase
import com.restaurantto.api.financegroup.application.ListFinanceGroupsUseCase
import com.restaurantto.api.financegroup.application.UpdateFinanceGroupUseCase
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
@RequestMapping("/api/finance-groups")
class FinanceGroupController(
    private val createFinanceGroupUseCase: CreateFinanceGroupUseCase,
    private val getFinanceGroupUseCase: GetFinanceGroupUseCase,
    private val listFinanceGroupsUseCase: ListFinanceGroupsUseCase,
    private val updateFinanceGroupUseCase: UpdateFinanceGroupUseCase,
    private val deleteFinanceGroupUseCase: DeleteFinanceGroupUseCase,
) {
    @PostMapping
    fun create(@Valid @RequestBody request: CreateFinanceGroupRequestDto): ResponseEntity<FinanceGroupResponseDto> =
        ResponseEntity.status(HttpStatus.CREATED).body(createFinanceGroupUseCase.execute(request.toInput()).toResponse())

    @GetMapping("/{id}")
    fun getById(@PathVariable id: String): FinanceGroupResponseDto = getFinanceGroupUseCase.execute(id).toResponse()

    @GetMapping
    fun list(
        @RequestParam(defaultValue = "0") page: Int,
        @RequestParam(defaultValue = "20") size: Int,
    ): PageResponseDto<FinanceGroupResponseDto> =
        listFinanceGroupsUseCase.execute(PageRequest(page, size)).toPageResponse { it.toResponse() }

    @PutMapping("/{id}")
    fun update(
        @PathVariable id: String,
        @Valid @RequestBody request: UpdateFinanceGroupRequestDto,
    ): FinanceGroupResponseDto = updateFinanceGroupUseCase.execute(request.toInput(id)).toResponse()

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: String): ResponseEntity<Void> {
        deleteFinanceGroupUseCase.execute(id)
        return ResponseEntity.noContent().build()
    }
}

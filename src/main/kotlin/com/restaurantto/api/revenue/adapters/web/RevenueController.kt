package com.restaurantto.api.revenue.adapters.web

import com.restaurantto.api.revenue.application.CreateRevenueUseCase
import com.restaurantto.api.revenue.application.DeleteRevenueUseCase
import com.restaurantto.api.revenue.application.GetRevenueUseCase
import com.restaurantto.api.revenue.application.ListRevenuesUseCase
import com.restaurantto.api.revenue.application.UpdateRevenueUseCase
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
@RequestMapping("/api/revenues")
class RevenueController(
    private val createRevenueUseCase: CreateRevenueUseCase,
    private val getRevenueUseCase: GetRevenueUseCase,
    private val listRevenuesUseCase: ListRevenuesUseCase,
    private val updateRevenueUseCase: UpdateRevenueUseCase,
    private val deleteRevenueUseCase: DeleteRevenueUseCase,
) {
    @PostMapping
    fun create(@Valid @RequestBody request: CreateRevenueRequestDto): ResponseEntity<RevenueResponseDto> =
        ResponseEntity.status(HttpStatus.CREATED).body(createRevenueUseCase.execute(request.toInput()).toResponse())

    @GetMapping("/{id}")
    fun getById(@PathVariable id: String): RevenueResponseDto = getRevenueUseCase.execute(id).toResponse()

    @GetMapping
    fun list(
        @RequestParam(defaultValue = "0") page: Int,
        @RequestParam(defaultValue = "20") size: Int,
    ): PageResponseDto<RevenueResponseDto> =
        listRevenuesUseCase.execute(PageRequest(page, size)).toPageResponse { it.toResponse() }

    @PutMapping("/{id}")
    fun update(@PathVariable id: String, @Valid @RequestBody request: UpdateRevenueRequestDto): RevenueResponseDto =
        updateRevenueUseCase.execute(request.toInput(id)).toResponse()

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: String): ResponseEntity<Void> {
        deleteRevenueUseCase.execute(id)
        return ResponseEntity.noContent().build()
    }
}

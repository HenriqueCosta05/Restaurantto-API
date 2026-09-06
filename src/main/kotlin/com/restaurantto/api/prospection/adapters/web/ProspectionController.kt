package com.restaurantto.api.prospection.adapters.web

import com.restaurantto.api.prospection.application.CreateProspectionUseCase
import com.restaurantto.api.prospection.application.ListProspectionsUseCase
import com.restaurantto.api.shared.adapters.web.PageResponseDto
import com.restaurantto.api.shared.adapters.web.toPageResponse
import com.restaurantto.api.shared.application.PageRequest
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

/**
 * Public lead-capture endpoint; every path under /api/prospections is permitAll in SecurityConfig.
 * Note: once role-based authorization exists, GET should likely be restricted to ADMIN
 * (PreAuthorize is intentionally not applied yet).
 */
@RestController
@RequestMapping("/api/prospections")
class ProspectionController(
    private val createProspectionUseCase: CreateProspectionUseCase,
    private val listProspectionsUseCase: ListProspectionsUseCase,
) {
    @PostMapping
    fun create(@Valid @RequestBody request: CreateProspectionRequestDto): ResponseEntity<ProspectionResponseDto> =
        ResponseEntity.status(HttpStatus.CREATED).body(createProspectionUseCase.execute(request.toInput()).toResponse())

    @GetMapping
    fun list(
        @RequestParam(defaultValue = "0") page: Int,
        @RequestParam(defaultValue = "20") size: Int,
    ): PageResponseDto<ProspectionResponseDto> =
        listProspectionsUseCase.execute(PageRequest(page, size)).toPageResponse { it.toResponse() }
}

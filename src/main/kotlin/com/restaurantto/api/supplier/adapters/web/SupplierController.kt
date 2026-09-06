package com.restaurantto.api.supplier.adapters.web

import com.restaurantto.api.shared.adapters.web.PageResponseDto
import com.restaurantto.api.shared.adapters.web.toPageResponse
import com.restaurantto.api.shared.application.PageRequest
import com.restaurantto.api.supplier.application.CreateSupplierUseCase
import com.restaurantto.api.supplier.application.DeleteSupplierUseCase
import com.restaurantto.api.supplier.application.GetSupplierUseCase
import com.restaurantto.api.supplier.application.ListSuppliersUseCase
import com.restaurantto.api.supplier.application.UpdateSupplierUseCase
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
@RequestMapping("/api/suppliers")
class SupplierController(
    private val createSupplierUseCase: CreateSupplierUseCase,
    private val getSupplierUseCase: GetSupplierUseCase,
    private val listSuppliersUseCase: ListSuppliersUseCase,
    private val updateSupplierUseCase: UpdateSupplierUseCase,
    private val deleteSupplierUseCase: DeleteSupplierUseCase,
) {
    @PostMapping
    fun create(@Valid @RequestBody request: CreateSupplierRequestDto): ResponseEntity<SupplierResponseDto> =
        ResponseEntity.status(HttpStatus.CREATED).body(createSupplierUseCase.execute(request.toInput()).toResponse())

    @GetMapping("/{id}")
    fun getById(@PathVariable id: String): SupplierResponseDto = getSupplierUseCase.execute(id).toResponse()

    @GetMapping
    fun list(
        @RequestParam(defaultValue = "0") page: Int,
        @RequestParam(defaultValue = "20") size: Int,
    ): PageResponseDto<SupplierResponseDto> =
        listSuppliersUseCase.execute(PageRequest(page, size)).toPageResponse { it.toResponse() }

    @PutMapping("/{id}")
    fun update(@PathVariable id: String, @Valid @RequestBody request: UpdateSupplierRequestDto): SupplierResponseDto =
        updateSupplierUseCase.execute(request.toInput(id)).toResponse()

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: String): ResponseEntity<Void> {
        deleteSupplierUseCase.execute(id)
        return ResponseEntity.noContent().build()
    }
}

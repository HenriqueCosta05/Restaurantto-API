package com.restaurantto.api.supplier.adapters.web

import com.restaurantto.api.supplier.application.CreateSupplierInput
import com.restaurantto.api.supplier.application.SupplierOutput
import com.restaurantto.api.supplier.application.UpdateSupplierInput
import jakarta.validation.constraints.NotBlank

data class CreateSupplierRequestDto(
    @field:NotBlank val name: String,
    @field:NotBlank val cnpj: String,
    @field:NotBlank val contact: String,
    @field:NotBlank val phone: String,
) {
    fun toInput() = CreateSupplierInput(name, cnpj, contact, phone)
}

data class UpdateSupplierRequestDto(
    @field:NotBlank val name: String,
    @field:NotBlank val cnpj: String,
    @field:NotBlank val contact: String,
    @field:NotBlank val phone: String,
) {
    fun toInput(id: String) = UpdateSupplierInput(id, name, cnpj, contact, phone)
}

data class SupplierResponseDto(val id: String, val name: String, val cnpj: String, val contact: String, val phone: String)

fun SupplierOutput.toResponse() = SupplierResponseDto(id, name, cnpj, contact, phone)

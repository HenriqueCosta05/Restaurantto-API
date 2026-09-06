package com.restaurantto.api.ingredient.adapters.web

import com.restaurantto.api.ingredient.application.CreateIngredientInput
import com.restaurantto.api.ingredient.application.IngredientOutput
import com.restaurantto.api.ingredient.application.UpdateIngredientInput
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.PositiveOrZero
import java.math.BigDecimal

data class CreateIngredientRequestDto(
    @field:NotBlank val name: String,
    val supplierIds: List<String> = emptyList(),
    @field:PositiveOrZero val price: BigDecimal,
    @field:NotBlank val unit: String,
    @field:NotBlank val quantity: String,
    val description: String = "",
    val isAnimalOrigin: Boolean = false,
    val sif: String = "",
) {
    fun toInput() = CreateIngredientInput(name, supplierIds, price, unit, quantity, description, isAnimalOrigin, sif)
}

data class UpdateIngredientRequestDto(
    @field:NotBlank val name: String,
    val supplierIds: List<String> = emptyList(),
    @field:PositiveOrZero val price: BigDecimal,
    @field:NotBlank val unit: String,
    @field:NotBlank val quantity: String,
    val description: String = "",
    val isAnimalOrigin: Boolean = false,
    val sif: String = "",
) {
    fun toInput(id: String) =
        UpdateIngredientInput(id, name, supplierIds, price, unit, quantity, description, isAnimalOrigin, sif)
}

data class IngredientResponseDto(
    val id: String,
    val name: String,
    val supplierIds: List<String>,
    val price: BigDecimal,
    val unit: String,
    val quantity: String,
    val description: String,
    val isAnimalOrigin: Boolean,
    val sif: String,
)

fun IngredientOutput.toResponse() =
    IngredientResponseDto(id, name, supplierIds, price, unit, quantity, description, isAnimalOrigin, sif)

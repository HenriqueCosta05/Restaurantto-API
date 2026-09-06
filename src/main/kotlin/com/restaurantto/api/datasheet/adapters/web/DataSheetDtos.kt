package com.restaurantto.api.datasheet.adapters.web

import com.restaurantto.api.datasheet.application.CreateDataSheetInput
import com.restaurantto.api.datasheet.application.DataSheetOutput
import com.restaurantto.api.datasheet.application.UpdateDataSheetInput
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.PositiveOrZero
import java.math.BigDecimal
import java.time.Instant

data class CreateDataSheetRequestDto(
    @field:NotBlank val name: String,
    val ingredientIds: List<String> = emptyList(),
    @field:NotBlank val time: String,
    @field:NotBlank val yieldPerPortion: String,
    @field:PositiveOrZero val finalCost: BigDecimal,
    @field:NotBlank val totalYields: String,
) {
    fun toInput() = CreateDataSheetInput(name, ingredientIds, time, yieldPerPortion, finalCost, totalYields)
}

data class UpdateDataSheetRequestDto(
    @field:NotBlank val name: String,
    val ingredientIds: List<String> = emptyList(),
    @field:NotBlank val time: String,
    @field:NotBlank val yieldPerPortion: String,
    @field:PositiveOrZero val finalCost: BigDecimal,
    @field:NotBlank val totalYields: String,
) {
    fun toInput(id: String) = UpdateDataSheetInput(id, name, ingredientIds, time, yieldPerPortion, finalCost, totalYields)
}

data class DataSheetResponseDto(
    val id: String,
    val name: String,
    val ingredientIds: List<String>,
    val time: String,
    val yieldPerPortion: String,
    val finalCost: BigDecimal,
    val totalYields: String,
    val createdAt: Instant,
)

fun DataSheetOutput.toResponse() =
    DataSheetResponseDto(id, name, ingredientIds, time, yieldPerPortion, finalCost, totalYields, createdAt)

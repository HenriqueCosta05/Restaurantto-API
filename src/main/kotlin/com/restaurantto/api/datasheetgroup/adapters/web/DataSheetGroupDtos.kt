package com.restaurantto.api.datasheetgroup.adapters.web

import com.restaurantto.api.datasheetgroup.application.CreateDataSheetGroupInput
import com.restaurantto.api.datasheetgroup.application.DataSheetGroupOutput
import com.restaurantto.api.datasheetgroup.application.UpdateDataSheetGroupInput
import jakarta.validation.constraints.NotBlank

data class CreateDataSheetGroupRequestDto(
    @field:NotBlank val name: String,
    val datasheetIds: List<String> = emptyList(),
) {
    fun toInput() = CreateDataSheetGroupInput(name, datasheetIds)
}

data class UpdateDataSheetGroupRequestDto(
    @field:NotBlank val name: String,
    val datasheetIds: List<String> = emptyList(),
) {
    fun toInput(id: String) = UpdateDataSheetGroupInput(id, name, datasheetIds)
}

data class DataSheetGroupResponseDto(val id: String, val name: String, val datasheetIds: List<String>)

fun DataSheetGroupOutput.toResponse() = DataSheetGroupResponseDto(id, name, datasheetIds)

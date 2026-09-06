package com.restaurantto.api.datasheet.adapters.web

import com.restaurantto.api.datasheet.application.CreateDataSheetUseCase
import com.restaurantto.api.datasheet.application.DeleteDataSheetUseCase
import com.restaurantto.api.datasheet.application.GetDataSheetUseCase
import com.restaurantto.api.datasheet.application.ListDataSheetsUseCase
import com.restaurantto.api.datasheet.application.UpdateDataSheetUseCase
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
@RequestMapping("/api/datasheets")
class DataSheetController(
    private val createDataSheetUseCase: CreateDataSheetUseCase,
    private val getDataSheetUseCase: GetDataSheetUseCase,
    private val listDataSheetsUseCase: ListDataSheetsUseCase,
    private val updateDataSheetUseCase: UpdateDataSheetUseCase,
    private val deleteDataSheetUseCase: DeleteDataSheetUseCase,
) {
    @PostMapping
    fun create(@Valid @RequestBody request: CreateDataSheetRequestDto): ResponseEntity<DataSheetResponseDto> =
        ResponseEntity.status(HttpStatus.CREATED).body(createDataSheetUseCase.execute(request.toInput()).toResponse())

    @GetMapping("/{id}")
    fun getById(@PathVariable id: String): DataSheetResponseDto = getDataSheetUseCase.execute(id).toResponse()

    @GetMapping
    fun list(
        @RequestParam(defaultValue = "0") page: Int,
        @RequestParam(defaultValue = "20") size: Int,
    ): PageResponseDto<DataSheetResponseDto> =
        listDataSheetsUseCase.execute(PageRequest(page, size)).toPageResponse { it.toResponse() }

    @PutMapping("/{id}")
    fun update(@PathVariable id: String, @Valid @RequestBody request: UpdateDataSheetRequestDto): DataSheetResponseDto =
        updateDataSheetUseCase.execute(request.toInput(id)).toResponse()

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: String): ResponseEntity<Void> {
        deleteDataSheetUseCase.execute(id)
        return ResponseEntity.noContent().build()
    }
}

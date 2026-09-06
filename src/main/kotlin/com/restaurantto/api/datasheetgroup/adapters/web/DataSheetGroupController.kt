package com.restaurantto.api.datasheetgroup.adapters.web

import com.restaurantto.api.datasheetgroup.application.CreateDataSheetGroupUseCase
import com.restaurantto.api.datasheetgroup.application.DeleteDataSheetGroupUseCase
import com.restaurantto.api.datasheetgroup.application.GetDataSheetGroupUseCase
import com.restaurantto.api.datasheetgroup.application.ListDataSheetGroupsUseCase
import com.restaurantto.api.datasheetgroup.application.UpdateDataSheetGroupUseCase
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
@RequestMapping("/api/datasheet-groups")
class DataSheetGroupController(
    private val createDataSheetGroupUseCase: CreateDataSheetGroupUseCase,
    private val getDataSheetGroupUseCase: GetDataSheetGroupUseCase,
    private val listDataSheetGroupsUseCase: ListDataSheetGroupsUseCase,
    private val updateDataSheetGroupUseCase: UpdateDataSheetGroupUseCase,
    private val deleteDataSheetGroupUseCase: DeleteDataSheetGroupUseCase,
) {
    @PostMapping
    fun create(@Valid @RequestBody request: CreateDataSheetGroupRequestDto): ResponseEntity<DataSheetGroupResponseDto> =
        ResponseEntity.status(HttpStatus.CREATED).body(createDataSheetGroupUseCase.execute(request.toInput()).toResponse())

    @GetMapping("/{id}")
    fun getById(@PathVariable id: String): DataSheetGroupResponseDto = getDataSheetGroupUseCase.execute(id).toResponse()

    @GetMapping
    fun list(
        @RequestParam(defaultValue = "0") page: Int,
        @RequestParam(defaultValue = "20") size: Int,
    ): PageResponseDto<DataSheetGroupResponseDto> =
        listDataSheetGroupsUseCase.execute(PageRequest(page, size)).toPageResponse { it.toResponse() }

    @PutMapping("/{id}")
    fun update(
        @PathVariable id: String,
        @Valid @RequestBody request: UpdateDataSheetGroupRequestDto,
    ): DataSheetGroupResponseDto = updateDataSheetGroupUseCase.execute(request.toInput(id)).toResponse()

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: String): ResponseEntity<Void> {
        deleteDataSheetGroupUseCase.execute(id)
        return ResponseEntity.noContent().build()
    }
}

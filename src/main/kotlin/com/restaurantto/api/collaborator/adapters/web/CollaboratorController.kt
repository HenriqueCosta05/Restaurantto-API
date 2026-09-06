package com.restaurantto.api.collaborator.adapters.web

import com.restaurantto.api.collaborator.application.CreateCollaboratorUseCase
import com.restaurantto.api.collaborator.application.DeleteCollaboratorUseCase
import com.restaurantto.api.collaborator.application.GetCollaboratorUseCase
import com.restaurantto.api.collaborator.application.ListCollaboratorsUseCase
import com.restaurantto.api.collaborator.application.UpdateCollaboratorUseCase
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

/** Thin translation between HTTP and the collaborator use cases; no business rules live here. */
@RestController
@RequestMapping("/api/collaborators")
class CollaboratorController(
    private val createCollaboratorUseCase: CreateCollaboratorUseCase,
    private val getCollaboratorUseCase: GetCollaboratorUseCase,
    private val listCollaboratorsUseCase: ListCollaboratorsUseCase,
    private val updateCollaboratorUseCase: UpdateCollaboratorUseCase,
    private val deleteCollaboratorUseCase: DeleteCollaboratorUseCase,
) {

    @PostMapping
    fun create(@Valid @RequestBody request: CreateCollaboratorRequestDto): ResponseEntity<CollaboratorResponseDto> =
        ResponseEntity.status(HttpStatus.CREATED)
            .body(createCollaboratorUseCase.execute(request.toInput()).toResponse())

    @GetMapping("/{id}")
    fun getById(@PathVariable id: String): CollaboratorResponseDto =
        getCollaboratorUseCase.execute(id).toResponse()

    @GetMapping
    fun list(
        @RequestParam(defaultValue = "0") page: Int,
        @RequestParam(defaultValue = "20") size: Int,
    ): PageResponseDto<CollaboratorResponseDto> =
        listCollaboratorsUseCase.execute(PageRequest(page, size)).toPageResponse { it.toResponse() }

    @PutMapping("/{id}")
    fun update(
        @PathVariable id: String,
        @Valid @RequestBody request: UpdateCollaboratorRequestDto,
    ): CollaboratorResponseDto = updateCollaboratorUseCase.execute(request.toInput(id)).toResponse()

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: String): ResponseEntity<Void> {
        deleteCollaboratorUseCase.execute(id)
        return ResponseEntity.noContent().build()
    }
}

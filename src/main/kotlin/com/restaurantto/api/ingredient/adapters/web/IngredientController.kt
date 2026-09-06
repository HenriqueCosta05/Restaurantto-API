package com.restaurantto.api.ingredient.adapters.web

import com.restaurantto.api.ingredient.application.CreateIngredientUseCase
import com.restaurantto.api.ingredient.application.DeleteIngredientUseCase
import com.restaurantto.api.ingredient.application.GetIngredientUseCase
import com.restaurantto.api.ingredient.application.ListIngredientsUseCase
import com.restaurantto.api.ingredient.application.UpdateIngredientUseCase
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
@RequestMapping("/api/ingredients")
class IngredientController(
    private val createIngredientUseCase: CreateIngredientUseCase,
    private val getIngredientUseCase: GetIngredientUseCase,
    private val listIngredientsUseCase: ListIngredientsUseCase,
    private val updateIngredientUseCase: UpdateIngredientUseCase,
    private val deleteIngredientUseCase: DeleteIngredientUseCase,
) {
    @PostMapping
    fun create(@Valid @RequestBody request: CreateIngredientRequestDto): ResponseEntity<IngredientResponseDto> =
        ResponseEntity.status(HttpStatus.CREATED).body(createIngredientUseCase.execute(request.toInput()).toResponse())

    @GetMapping("/{id}")
    fun getById(@PathVariable id: String): IngredientResponseDto = getIngredientUseCase.execute(id).toResponse()

    @GetMapping
    fun list(
        @RequestParam(defaultValue = "0") page: Int,
        @RequestParam(defaultValue = "20") size: Int,
    ): PageResponseDto<IngredientResponseDto> =
        listIngredientsUseCase.execute(PageRequest(page, size)).toPageResponse { it.toResponse() }

    @PutMapping("/{id}")
    fun update(@PathVariable id: String, @Valid @RequestBody request: UpdateIngredientRequestDto): IngredientResponseDto =
        updateIngredientUseCase.execute(request.toInput(id)).toResponse()

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: String): ResponseEntity<Void> {
        deleteIngredientUseCase.execute(id)
        return ResponseEntity.noContent().build()
    }
}

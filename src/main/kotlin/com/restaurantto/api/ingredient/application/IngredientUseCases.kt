package com.restaurantto.api.ingredient.application

import com.restaurantto.api.ingredient.domain.Ingredient
import com.restaurantto.api.shared.application.IdGenerator
import com.restaurantto.api.shared.application.PageRequest
import com.restaurantto.api.shared.application.PagedResult
import com.restaurantto.api.shared.domain.EntityId
import com.restaurantto.api.shared.domain.EntityNotFoundException
import java.math.BigDecimal
import org.springframework.stereotype.Service

data class CreateIngredientInput(
    val name: String,
    val supplierIds: List<String>,
    val price: BigDecimal,
    val unit: String,
    val quantity: String,
    val description: String,
    val isAnimalOrigin: Boolean,
    val sif: String,
)

data class UpdateIngredientInput(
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

data class IngredientOutput(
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

private fun Ingredient.toOutput() = IngredientOutput(
    id = id.value,
    name = name,
    supplierIds = supplierIds,
    price = price,
    unit = unit,
    quantity = quantity,
    description = description,
    isAnimalOrigin = isAnimalOrigin,
    sif = sif,
)

@Service
class CreateIngredientUseCase(private val repository: IngredientRepository, private val idGenerator: IdGenerator) {
    fun execute(input: CreateIngredientInput): IngredientOutput {
        val ingredient = Ingredient(
            id = EntityId(idGenerator.next()),
            name = input.name,
            supplierIds = input.supplierIds,
            price = input.price,
            unit = input.unit,
            quantity = input.quantity,
            description = input.description,
            isAnimalOrigin = input.isAnimalOrigin,
            sif = input.sif,
        )
        return repository.save(ingredient).toOutput()
    }
}

@Service
class GetIngredientUseCase(private val repository: IngredientRepository) {
    fun execute(id: String): IngredientOutput =
        (repository.findById(EntityId(id)) ?: throw EntityNotFoundException("Ingredient", id)).toOutput()
}

@Service
class ListIngredientsUseCase(private val repository: IngredientRepository) {
    fun execute(pageRequest: PageRequest): PagedResult<IngredientOutput> {
        val result = repository.findAll(pageRequest)
        return PagedResult(result.content.map { it.toOutput() }, result.page, result.size, result.totalElements)
    }
}

@Service
class UpdateIngredientUseCase(private val repository: IngredientRepository) {
    fun execute(input: UpdateIngredientInput): IngredientOutput {
        repository.findById(EntityId(input.id)) ?: throw EntityNotFoundException("Ingredient", input.id)
        val updated = Ingredient(
            id = EntityId(input.id),
            name = input.name,
            supplierIds = input.supplierIds,
            price = input.price,
            unit = input.unit,
            quantity = input.quantity,
            description = input.description,
            isAnimalOrigin = input.isAnimalOrigin,
            sif = input.sif,
        )
        return repository.save(updated).toOutput()
    }
}

@Service
class DeleteIngredientUseCase(private val repository: IngredientRepository) {
    fun execute(id: String) {
        repository.findById(EntityId(id)) ?: throw EntityNotFoundException("Ingredient", id)
        repository.deleteById(EntityId(id))
    }
}

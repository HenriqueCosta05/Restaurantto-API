package com.restaurantto.api.ingredient.application

import com.restaurantto.api.ingredient.domain.Ingredient
import com.restaurantto.api.shared.application.PageRequest
import com.restaurantto.api.shared.application.PagedResult
import com.restaurantto.api.shared.domain.EntityId

interface IngredientRepository {
    fun save(ingredient: Ingredient): Ingredient
    fun findById(id: EntityId): Ingredient?
    fun findAllByIds(ids: List<EntityId>): List<Ingredient>
    fun findAll(pageRequest: PageRequest): PagedResult<Ingredient>
    fun deleteById(id: EntityId)
}

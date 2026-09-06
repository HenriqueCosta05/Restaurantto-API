package com.restaurantto.api.ingredient.domain

import com.restaurantto.api.shared.domain.EntityId
import java.math.BigDecimal

data class Ingredient(
    val id: EntityId,
    val name: String,
    val supplierIds: List<String>,
    val price: BigDecimal,
    val unit: String,
    val quantity: String,
    val description: String,
    val isAnimalOrigin: Boolean,
    val sif: String,
) {
    init {
        require(name.isNotBlank()) { "name must not be blank" }
        require(unit.isNotBlank()) { "unit must not be blank" }
        require(price >= BigDecimal.ZERO) { "price must not be negative" }
    }
}

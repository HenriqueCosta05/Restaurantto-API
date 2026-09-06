package com.restaurantto.api.datasheet.domain

import com.restaurantto.api.shared.domain.EntityId
import java.math.BigDecimal
import java.time.Instant

data class DataSheet(
    val id: EntityId,
    val name: String,
    val ingredientIds: List<String>,
    val time: String,
    val yieldPerPortion: String,
    val finalCost: BigDecimal,
    val totalYields: String,
    val createdAt: Instant,
) {
    init {
        require(name.isNotBlank()) { "name must not be blank" }
        require(finalCost >= BigDecimal.ZERO) { "finalCost must not be negative" }
    }
}

package com.restaurantto.api.financegroup.domain

import com.restaurantto.api.shared.domain.EntityId
import java.time.Instant

data class FinanceGroup(
    val id: EntityId,
    val name: String,
    val revenueIds: List<String>,
    val expenseIds: List<String>,
    val createdAt: Instant,
) {
    init {
        require(name.isNotBlank()) { "name must not be blank" }
    }
}

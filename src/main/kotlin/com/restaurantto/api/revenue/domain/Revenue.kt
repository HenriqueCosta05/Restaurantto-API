package com.restaurantto.api.revenue.domain

import com.restaurantto.api.shared.domain.EntityId
import java.math.BigDecimal
import java.time.LocalDate

data class Revenue(
    val id: EntityId,
    val amount: BigDecimal,
    val paymentDate: LocalDate,
) {
    init {
        require(amount >= BigDecimal.ZERO) { "amount must not be negative" }
    }
}

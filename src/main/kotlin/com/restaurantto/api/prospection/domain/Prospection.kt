package com.restaurantto.api.prospection.domain

import com.restaurantto.api.shared.domain.Email
import com.restaurantto.api.shared.domain.EntityId
import java.time.Instant

/** A public lead-capture submission from the restaurant-management landing page. */
data class Prospection(
    val id: EntityId,
    val fullName: String,
    val email: Email,
    val phone: String,
    val enterprise: String?,
    val message: String?,
    val createdAt: Instant,
) {
    init {
        require(fullName.isNotBlank()) { "fullName must not be blank" }
        require(phone.isNotBlank()) { "phone must not be blank" }
    }
}

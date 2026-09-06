package com.restaurantto.api.supplier.domain

import com.restaurantto.api.shared.domain.EntityId

data class Supplier(
    val id: EntityId,
    val name: String,
    val cnpj: String,
    val contact: String,
    val phone: String,
) {
    init {
        require(name.isNotBlank()) { "name must not be blank" }
        require(cnpj.isNotBlank()) { "cnpj must not be blank" }
    }
}

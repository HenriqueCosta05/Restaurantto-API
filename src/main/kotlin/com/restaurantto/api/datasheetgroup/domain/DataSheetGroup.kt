package com.restaurantto.api.datasheetgroup.domain

import com.restaurantto.api.shared.domain.EntityId

data class DataSheetGroup(
    val id: EntityId,
    val name: String,
    val datasheetIds: List<String>,
) {
    init {
        require(name.isNotBlank()) { "name must not be blank" }
    }
}

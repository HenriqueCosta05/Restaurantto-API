package com.restaurantto.api.shared.domain

@JvmInline
value class EntityId(val value: String) {
    override fun toString(): String = value
}

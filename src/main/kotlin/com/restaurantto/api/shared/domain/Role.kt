package com.restaurantto.api.shared.domain

enum class Role {
    ADMIN,
    CHEF,
    EMPLOYEE,
    USER;

    companion object {
        fun fromWire(raw: String): Role =
            entries.firstOrNull { it.name.equals(raw, ignoreCase = true) }
                ?: throw DomainValidationException("Unknown role: $raw")
    }
}

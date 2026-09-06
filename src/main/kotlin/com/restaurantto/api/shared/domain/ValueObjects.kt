package com.restaurantto.api.shared.domain

private val EMAIL_REGEX = Regex("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")

@JvmInline
value class Email(val value: String) {
    init {
        require(EMAIL_REGEX.matches(value)) { "Invalid email address: $value" }
    }

    override fun toString(): String = value
}

data class PostalAddress(
    val cep: String,
    val street: String,
    val number: String,
    val neighborhood: String,
    val city: String,
    val state: String,
) {
    init {
        require(cep.isNotBlank()) { "cep must not be blank" }
        require(street.isNotBlank()) { "street/address must not be blank" }
        require(city.isNotBlank()) { "city must not be blank" }
        require(state.isNotBlank()) { "state must not be blank" }
    }
}

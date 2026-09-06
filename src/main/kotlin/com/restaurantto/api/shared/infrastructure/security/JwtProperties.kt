package com.restaurantto.api.shared.infrastructure.security

import org.springframework.boot.context.properties.ConfigurationProperties

@ConfigurationProperties(prefix = "restaurantto.jwt")
data class JwtProperties(
    val secret: String,
    val expirationMinutes: Long = 120,
)

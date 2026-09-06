package com.restaurantto.api.shared.infrastructure.security

import com.restaurantto.api.shared.application.TokenProvider
import com.restaurantto.api.shared.domain.Role
import io.jsonwebtoken.Claims
import io.jsonwebtoken.Jwts
import io.jsonwebtoken.security.Keys
import org.springframework.boot.context.properties.EnableConfigurationProperties
import org.springframework.stereotype.Component
import java.time.Duration
import java.time.Instant
import java.util.Date
import javax.crypto.SecretKey

data class DecodedToken(val subjectId: String, val role: Role)

/**
 * Infrastructure adapter implementing the application-owned TokenProvider port with JWT.
 * Also exposes token decoding for the JwtAuthenticationFilter, which is itself an infrastructure detail.
 */
@Component
@EnableConfigurationProperties(JwtProperties::class)
class JwtTokenProviderImpl(private val properties: JwtProperties) : TokenProvider {

    private val signingKey: SecretKey by lazy {
        Keys.hmacShaKeyFor(properties.secret.toByteArray(Charsets.UTF_8))
    }

    override fun issue(subjectId: String, role: Role): String {
        val now = Instant.now()
        val expiry = now.plus(Duration.ofMinutes(properties.expirationMinutes))
        return Jwts.builder()
            .subject(subjectId)
            .claim("role", role.name)
            .issuedAt(Date.from(now))
            .expiration(Date.from(expiry))
            .signWith(signingKey)
            .compact()
    }

    fun decode(token: String): DecodedToken? =
        try {
            val claims: Claims = Jwts.parser()
                .verifyWith(signingKey)
                .build()
                .parseSignedClaims(token)
                .payload
            DecodedToken(
                subjectId = claims.subject,
                role = Role.fromWire(claims.get("role", String::class.java)),
            )
        } catch (ex: Exception) {
            null
        }
}

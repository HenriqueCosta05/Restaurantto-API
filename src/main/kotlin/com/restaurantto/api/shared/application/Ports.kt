package com.restaurantto.api.shared.application

import com.restaurantto.api.shared.domain.Role
import java.time.Instant

/** Clock is a port so use cases stay deterministic and testable without touching the system clock directly. */
fun interface Clock {
    fun now(): Instant
}

/** ID generation is volatile (UUID today, something else tomorrow) so it is a port owned by the application layer. */
fun interface IdGenerator {
    fun next(): String
}

interface PasswordHasher {
    fun hash(rawPassword: String): String
    fun matches(rawPassword: String, hashedPassword: String): Boolean
}

interface TokenProvider {
    fun issue(subjectId: String, role: Role): String
}

data class PageRequest(val page: Int, val size: Int) {
    init {
        require(page >= 0) { "page must be >= 0" }
        require(size in 1..200) { "size must be between 1 and 200" }
    }
}

data class PagedResult<T>(
    val content: List<T>,
    val page: Int,
    val size: Int,
    val totalElements: Long,
)

data class DateRange(val start: java.time.LocalDate, val end: java.time.LocalDate) {
    init {
        require(!end.isBefore(start)) { "endDate must not be before startDate" }
    }
}

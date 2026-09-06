package com.restaurantto.api.shared.infrastructure

import com.restaurantto.api.shared.application.Clock
import com.restaurantto.api.shared.application.IdGenerator
import org.springframework.stereotype.Component
import java.time.Instant
import java.util.UUID

@Component
class SystemClockImpl : Clock {
    override fun now(): Instant = Instant.now()
}

@Component
class UuidGeneratorImpl : IdGenerator {
    override fun next(): String = UUID.randomUUID().toString()
}

package com.restaurantto.api

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.autoconfigure.security.servlet.UserDetailsServiceAutoConfiguration
import org.springframework.boot.runApplication

/** Excludes Spring's default in-memory user auto-config: auth here is stateless JWT, not a UserDetailsService. */
@SpringBootApplication(exclude = [UserDetailsServiceAutoConfiguration::class])
class RestauranttoApiApplication

fun main(args: Array<String>) {
    runApplication<RestauranttoApiApplication>(*args)
}

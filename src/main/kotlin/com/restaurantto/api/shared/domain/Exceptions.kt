package com.restaurantto.api.shared.domain

/** Base type for errors raised by domain and application rules (never by delivery or persistence details). */
sealed class DomainException(message: String) : RuntimeException(message)

class DomainValidationException(message: String) : DomainException(message)

class EntityNotFoundException(entityName: String, id: String) :
    DomainException("$entityName with id '$id' was not found")

class DuplicateEntityException(message: String) : DomainException(message)

class AuthenticationFailedException(message: String = "Invalid credentials") : DomainException(message)

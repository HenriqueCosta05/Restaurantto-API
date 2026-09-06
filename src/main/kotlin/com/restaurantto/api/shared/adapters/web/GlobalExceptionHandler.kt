package com.restaurantto.api.shared.adapters.web

import com.restaurantto.api.shared.domain.AuthenticationFailedException
import com.restaurantto.api.shared.domain.DomainValidationException
import com.restaurantto.api.shared.domain.DuplicateEntityException
import com.restaurantto.api.shared.domain.EntityNotFoundException
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

/** Translates domain/application failures into HTTP responses; core layers never know HTTP exists. */
@RestControllerAdvice
class GlobalExceptionHandler {

    @ExceptionHandler(EntityNotFoundException::class)
    fun handleNotFound(ex: EntityNotFoundException): ResponseEntity<ApiErrorDto> =
        respond(HttpStatus.NOT_FOUND, ex.message ?: "Not found")

    @ExceptionHandler(DomainValidationException::class, MethodArgumentNotValidException::class)
    fun handleValidation(ex: Exception): ResponseEntity<ApiErrorDto> =
        respond(HttpStatus.BAD_REQUEST, ex.message ?: "Invalid request")

    @ExceptionHandler(DuplicateEntityException::class)
    fun handleDuplicate(ex: DuplicateEntityException): ResponseEntity<ApiErrorDto> =
        respond(HttpStatus.CONFLICT, ex.message ?: "Conflict")

    @ExceptionHandler(AuthenticationFailedException::class)
    fun handleAuthFailure(ex: AuthenticationFailedException): ResponseEntity<ApiErrorDto> =
        respond(HttpStatus.UNAUTHORIZED, ex.message ?: "Unauthorized")

    private fun respond(status: HttpStatus, message: String) =
        ResponseEntity.status(status).body(ApiErrorDto(message = message, status = status.value()))
}

package com.restaurantto.api.shared.adapters.web

import com.restaurantto.api.shared.application.PagedResult

data class ApiErrorDto(
    val message: String,
    val status: Int,
)

data class PageResponseDto<T>(
    val content: List<T>,
    val page: Int,
    val size: Int,
    val totalElements: Long,
)

fun <T, R> PagedResult<T>.toPageResponse(mapper: (T) -> R): PageResponseDto<R> =
    PageResponseDto(
        content = content.map(mapper),
        page = page,
        size = size,
        totalElements = totalElements,
    )

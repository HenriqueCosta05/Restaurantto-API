package com.restaurantto.api.revenue.application

import com.restaurantto.api.revenue.domain.Revenue
import com.restaurantto.api.shared.application.PageRequest
import com.restaurantto.api.shared.application.PagedResult
import com.restaurantto.api.shared.domain.EntityId
import java.time.LocalDate

interface RevenueRepository {
    fun save(revenue: Revenue): Revenue
    fun findById(id: EntityId): Revenue?
    fun findAllByIds(ids: List<EntityId>): List<Revenue>
    fun findAll(pageRequest: PageRequest): PagedResult<Revenue>
    fun findAllByPaymentDateBetween(start: LocalDate, end: LocalDate): List<Revenue>
    fun deleteById(id: EntityId)
}

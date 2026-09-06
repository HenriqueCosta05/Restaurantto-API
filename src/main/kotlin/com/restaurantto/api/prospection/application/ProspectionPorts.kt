package com.restaurantto.api.prospection.application

import com.restaurantto.api.prospection.domain.Prospection
import com.restaurantto.api.shared.application.PageRequest
import com.restaurantto.api.shared.application.PagedResult

interface ProspectionRepository {
    fun save(prospection: Prospection): Prospection
    fun findAll(pageRequest: PageRequest): PagedResult<Prospection>
}

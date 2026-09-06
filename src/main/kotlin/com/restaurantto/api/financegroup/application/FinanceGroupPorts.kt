package com.restaurantto.api.financegroup.application

import com.restaurantto.api.financegroup.domain.FinanceGroup
import com.restaurantto.api.shared.application.PageRequest
import com.restaurantto.api.shared.application.PagedResult
import com.restaurantto.api.shared.domain.EntityId

interface FinanceGroupRepository {
    fun save(financeGroup: FinanceGroup): FinanceGroup
    fun findById(id: EntityId): FinanceGroup?
    fun findAllByIds(ids: List<EntityId>): List<FinanceGroup>
    fun findAll(pageRequest: PageRequest): PagedResult<FinanceGroup>
    fun deleteById(id: EntityId)
}
